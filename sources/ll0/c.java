package ll0;

import com.tencent.mm.sdk.platformtools.z;
import di5.p;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import vi.j;
import yh.i0;
import yh.j0;
import yh.k0;

/* loaded from: classes10.dex */
public final class c extends q implements p {

    /* renamed from: d */
    public static final c f298673d = new c();

    public c() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        long j16;
        String task = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        o.g(task, "task");
        String str2 = z.f182616a;
        if (vs4.c.a()) {
            i0 i0Var = k0.f436737a;
            Pattern patternCompile = Pattern.compile("@[0-9a-z]+");
            o.f(patternCompile, "compile(...)");
            String strReplaceAll = patternCompile.matcher(task).replaceAll("");
            o.f(strReplaceAll, "replaceAll(...)");
            j16 = jLongValue;
            str = task;
            i0Var.a(new j0(100, null, 0, 0, jLongValue, 0L, 0L, 0, strReplaceAll, 0, null, 0, null, 0L, 0L, 0L, null, null, 0, 0, 0, 0, 0, 0L, null, null, null, 0, 0, null, null, 0, 0, -274, 1, null));
        } else {
            str = task;
            j16 = jLongValue;
        }
        j.b("MicroMsg.MatrixLifecycleBoot", "heavy task(cost " + j16 + "ms):" + str, new Object[0]);
        return f0.f319900a;
    }
}
