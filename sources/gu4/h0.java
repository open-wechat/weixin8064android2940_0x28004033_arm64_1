package gu4;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes4.dex */
public abstract class h0 {

    /* renamed from: a */
    public static boolean f256195a = true;

    /* renamed from: b */
    public static final oh5.g f256196b = oh5.h.b(oh5.i.f319903d, g0.f256194d);

    public static final void a(Intent intent) {
        String strValueOf;
        if (intent != null) {
            String stringExtra = intent.getStringExtra("ams_pull_up_proc");
            String stringExtra2 = intent.getStringExtra("ams_pull_up_from");
            int intExtra = intent.getIntExtra("ams_pull_up_id", -1);
            long longExtra = intent.getLongExtra("ams_pull_up_time", -1L);
            if (longExtra <= 0) {
                strValueOf = String.valueOf(longExtra);
            } else {
                Calendar calendar = Calendar.getInstance();
                calendar.add(14, TimeZone.getDefault().getOffset(calendar.getTimeInMillis()));
                strValueOf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault()).format(new Date(longExtra));
            }
            m2.j("MicroMsg.ProcessTracker", "#tagOfProcessIntent: " + stringExtra2 + '@' + intExtra + ", proc=" + stringExtra + ", time=" + strValueOf, null);
        }
    }

    public static final Intent b(String caller, Intent intent) {
        kotlin.jvm.internal.o.g(caller, "caller");
        kotlin.jvm.internal.o.g(intent, "intent");
        if (f256195a) {
            int andIncrement = ((AtomicInteger) f256196b.getValue()).getAndIncrement();
            m2.j("MicroMsg.ProcessTracker", "#taggingProcessIntent: " + caller + '@' + andIncrement, null);
            intent.putExtra("ams_pull_up_proc", com.tencent.mm.app.z.f51272c);
            intent.putExtra("ams_pull_up_from", caller);
            intent.putExtra("ams_pull_up_time", System.currentTimeMillis());
            intent.putExtra("ams_pull_up_id", andIncrement);
        }
        return intent;
    }
}
