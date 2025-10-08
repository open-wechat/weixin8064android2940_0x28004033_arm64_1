package jo;

import android.content.Context;
import java.util.Map;
import vn.s1;
import vn.t1;

/* loaded from: classes10.dex */
public final class o implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281548a = 0;

    static {
        so4.b.b(new o(), "//testsocfeatures");
    }

    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) {
        s1 s1Var = t1.f384912a;
        String str2 = (String) s1Var.b().get("Hardware");
        if (str2 == null) {
            str2 = "";
        }
        af0.c.b("MicroMsg.SoCFeaturesTest", "getCPUHardware() => %s", str2);
        af0.c.b("MicroMsg.SoCFeaturesTest", "getCPUInfo() => %s", s1Var.b());
        af0.c.b("MicroMsg.SoCFeaturesTest", "getCPUCoreCount() => %s", Integer.valueOf(s1Var.a()));
        Map mapB = s1Var.b();
        StringBuilder sb6 = new StringBuilder(128);
        sb6.append(": ");
        sb6.append((String) mapB.get("Features"));
        sb6.append(": ");
        sb6.append((String) mapB.get("Processor"));
        sb6.append(": ");
        sb6.append((String) mapB.get("CPU architecture"));
        sb6.append(": ");
        sb6.append((String) mapB.get("Hardware"));
        sb6.append(": ");
        sb6.append((String) mapB.get("Serial"));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        af0.c.b("MicroMsg.SoCFeaturesTest", "getCPUID() => %s", string);
        return true;
    }
}
