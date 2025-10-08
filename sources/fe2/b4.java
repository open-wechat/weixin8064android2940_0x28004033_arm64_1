package fe2;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class b4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228034d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(l5 l5Var) {
        super(0);
        this.f228034d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228034d.f389183c;
        Object obj = null;
        if (cVar != null) {
            aj0.c.e(cVar, aj0.b.f3829w1, null, 2, null);
        }
        List list = ((zd2.d4) this.f228034d.c(zd2.d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
        l5 l5Var = this.f228034d;
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (x8.D0(((xd2.p) next).f422719a, ((zd2.v0) l5Var.c(zd2.v0.class)).k5())) {
                    obj = next;
                    break;
                }
            }
        }
        if (obj != null) {
            zb2.h.f443354a.e();
            l5 l5Var2 = this.f228034d;
            l5Var2.S(1, true, new a4(l5Var2));
        }
        return oh5.f0.f319900a;
    }
}
