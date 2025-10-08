package com.tencent.mm.plugin.performance.jectl;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.PostSyncTaskEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import ql3.f;

/* loaded from: classes6.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f144194a = r4.H("diagnostic_storage");

    /* renamed from: b, reason: collision with root package name */
    public static final long f144195b = TimeUnit.DAYS.toMillis(1);

    /* renamed from: c, reason: collision with root package name */
    public static final IListener f144196c;

    static {
        final b0 b0Var = b0.f50648d;
        f144196c = new IListener<PostSyncTaskEvent>(b0Var) { // from class: com.tencent.mm.plugin.performance.jectl.JeVersion$1

            /* renamed from: d, reason: collision with root package name */
            public long f144192d = a.f144194a.p("JV_KEY_LAST_REPORT_TIME_MILLIS_LONG", 0);

            {
                this.__eventId = -790196534;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j16 = jCurrentTimeMillis - this.f144192d;
                m2.j("MicroMsg.JeVersion", "currentMillis - mLastReportTimeMillis = %s", Long.valueOf(j16));
                if (j16 < a.f144195b) {
                    m2.j("MicroMsg.JeVersion", "not report", null);
                } else {
                    this.f144192d = jCurrentTimeMillis;
                    a.f144194a.y("JV_KEY_LAST_REPORT_TIME_MILLIS_LONG", jCurrentTimeMillis);
                    try {
                        a.a();
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.JeVersion", th6, "", new Object[0]);
                    }
                }
                return false;
            }
        };
    }

    public static void a() {
        r4 r4Var = f144194a;
        if (!Build.FINGERPRINT.equalsIgnoreCase(r4Var.t("JV_KEY_LAST_FINGERPRINT_STRING", ""))) {
            m2.j("MicroMsg.JeVersion", "finger print changed", null);
            m2.j("MicroMsg.JeVersion", "reportJeVersionHard", null);
            a3.f181960a.startService(new Intent(a3.f181960a, (Class<?>) JeVersion$JeService.class));
            return;
        }
        String strT = r4Var.t("JV_KEY_LAST_JE_VERSION_STRING", "");
        if (!TextUtils.isEmpty(strT)) {
            b(strT);
            return;
        }
        m2.j("MicroMsg.JeVersion", "lastVersion is empty", null);
        m2.j("MicroMsg.JeVersion", "reportJeVersionHard", null);
        a3.f181960a.startService(new Intent(a3.f181960a, (Class<?>) JeVersion$JeService.class));
    }

    public static void b(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new IDKey(1446, 20, 1));
        int i16 = str.startsWith("5.1.0") ? 21 : str.startsWith("5.0.1") ? 22 : str.startsWith("4.4.0") ? 23 : str.startsWith("4.") ? 24 : str.startsWith("3.") ? 25 : str.startsWith("64-bit") ? 26 : str.startsWith("Error") ? 27 : str.startsWith("Exception") ? 28 : str.startsWith("CrashTooManyTimes") ? 29 : 30;
        m2.j("MicroMsg.JeVersion", "je version = %s", str);
        arrayList.add(new IDKey(1446, i16, 1));
        f.INSTANCE.b(arrayList, false);
        m2.j("MicroMsg.JeVersion", "report done", null);
    }
}
