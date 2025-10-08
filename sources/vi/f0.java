package vi;

import java.util.List;
import wk5.n0;

/* loaded from: classes8.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f0 f381925d = new f0();

    public f0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        List listB0 = n0.b0(it, new String[]{":"}, false, 0, 6, null);
        if (listB0.size() == 2) {
            return ph5.z.B(new oh5.l[]{new oh5.l(listB0.get(0), listB0.get(1))});
        }
        j.b("Matrix.MemoryInfoFactory", "ERROR : ".concat(it), new Object[0]);
        return vk5.e.f384110a;
    }
}
