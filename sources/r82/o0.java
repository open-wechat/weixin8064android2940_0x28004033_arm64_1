package r82;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.List;
import wq4.pz3;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pz3 f343263d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343264e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(pz3 pz3Var, o2 o2Var) {
        super(0);
        this.f343263d = pz3Var;
        this.f343264e = o2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        boolean zY = ah0.v.y(this.f343263d.f407831u, 1);
        if (x8.D0(this.f343264e.W3().f444316p.f411178n, this.f343263d.f407819f)) {
            ka2.w wVar = (ka2.w) this.f343264e.E3(ka2.w.class);
            if (wVar != null) {
                wVar.x1().b(!zY);
            }
        } else {
            List list = this.f343264e.c4().f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            pz3 pz3Var = this.f343263d;
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (x8.D0(((xd2.p) next).f422719a, pz3Var.f407819f)) {
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) next;
            if (pVar != null) {
                pVar.f422732n = zY;
            }
            ka2.w wVar2 = (ka2.w) this.f343264e.E3(ka2.w.class);
            if (wVar2 != null) {
                wVar2.C1();
            }
        }
        return oh5.f0.f319900a;
    }
}
