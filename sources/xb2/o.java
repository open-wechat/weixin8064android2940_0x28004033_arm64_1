package xb2;

import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import v72.o1;
import wq4.o22;
import wq4.p22;

/* loaded from: classes3.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p22 f422194e;

    public o(p pVar, p22 p22Var) {
        this.f422193d = pVar;
        this.f422194e = p22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o1 o1Var = this.f422193d.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        GuideSquareLivingCardView liveThree = o1Var.f379918h;
        kotlin.jvm.internal.o.f(liveThree, "liveThree");
        o22 o22Var = (o22) this.f422194e.f407000h.get(2);
        EasySimpleLivingCardView.e(liveThree, o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 2, 1.3333f, 0, 8, null);
    }
}
