package dr4;

import android.content.Context;
import com.tencent.mm.app.MMBugReportContents;
import hr4.w;

/* loaded from: classes11.dex */
public abstract class a {
    public static boolean a(String str) {
        return "java".equals(str) || "native".equals(str) || "kill".equals(str) || MMBugReportContents.f50574c.equals(str) || "random".equals(str);
    }

    public static void b(Context context) {
        w wVar = new w(context, "recovery_exercise");
        wVar.e();
        long j16 = 0;
        wVar.g("exercise_flags", j16);
        wVar.h();
        w wVar2 = new w(context, "recovery_exercise");
        wVar2.e();
        wVar2.d();
        wVar2.f264627c.putString("exercise_base_tinker_id", null);
        wVar2.h();
        w wVar3 = new w(context, "recovery_exercise");
        wVar3.e();
        wVar3.d();
        wVar3.f264627c.putString("exercise_process", null);
        wVar3.h();
        hr4.m.a(context, 0);
        w wVar4 = new w(context, "recovery_exercise");
        wVar4.e();
        wVar4.g("exercise_delay", j16);
        wVar4.h();
        w wVar5 = new w(context, "recovery_exercise");
        wVar5.e();
        wVar5.d();
        wVar5.f264627c.putString("exercise_crash_type", null);
        wVar5.h();
    }
}
