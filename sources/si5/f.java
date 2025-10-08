package si5;

import java.util.ArrayList;
import java.util.List;
import ph5.n0;
import ti5.v0;
import wi5.o0;

/* loaded from: classes14.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f356701d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v0 module = (v0) obj;
        kotlin.jvm.internal.o.g(module, "module");
        o0 o0Var = (o0) module.T(i.f356706f);
        List list = (List) jk5.b0.a(o0Var.f392392h, o0Var, o0.f392389n[0]);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof qi5.d) {
                arrayList.add(obj2);
            }
        }
        return (qi5.d) n0.V(arrayList);
    }
}
