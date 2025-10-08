package com.tencent.mm.plugin.sport.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i9;
import java.util.Calendar;
import nt0.kc;
import rg0.j1;

/* loaded from: classes14.dex */
public class f {

    /* renamed from: a */
    public j f161893a;

    /* renamed from: b */
    public long f161894b;

    /* renamed from: c */
    public long f161895c;

    public f() {
        ((m14.f) com.tencent.mm.sdk.event.q.f181913a.a(m14.f.class)).A3(j1.b().f345549g, "UploadSportStepEventHandle", new e(this));
    }

    public long a() {
        if (this.f161895c == 0) {
            this.f161895c = z.f161938a.a("KEY_LAST_UPLOAD_EXT_API_STEP_COUNT_LONG", 0L);
        }
        return this.f161895c;
    }

    public long b() {
        long jG = c0.g();
        z zVar = z.f161938a;
        long jA = zVar.a("KEY_EXT_API_LAST_STEP_TIME_LONG", 0L);
        long jA2 = zVar.a("KEY_EXT_API_TODAY_STEP_LONG", 0L);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(jA);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        if (jG == calendar.getTimeInMillis()) {
            return jA2;
        }
        return 0L;
    }

    public final boolean c(long j16) {
        if (j16 <= 0) {
            m2.j("MicroMsg.Sport.ExtApiStepManager", "invalid step %d", Long.valueOf(j16));
            return false;
        }
        if (this.f161893a != null) {
            j1.d().d(this.f161893a);
        }
        long jC = kc.c();
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        m2.j("MicroMsg.Sport.ExtApiStepManager", "update Api Step time: %s stepCount: %s", c0.f(jC), Long.valueOf(j16));
        this.f161893a = new j("", "gh_43f2581f6fd6", (int) (calendar.getTimeInMillis() / 1000), (int) (jC / 1000), (int) j16, i9.e0(), 2);
        j1.d().g(this.f161893a);
        this.f161894b = jC;
        z zVar = z.f161938a;
        zVar.d("KEY_LAST_UPLOAD_EXT_API_STEP_TIME_LONG", jC);
        this.f161895c = j16;
        zVar.d("KEY_LAST_UPLOAD_EXT_API_STEP_COUNT_LONG", j16);
        return true;
    }
}
