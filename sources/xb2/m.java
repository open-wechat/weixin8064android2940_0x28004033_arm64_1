package xb2;

import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import v72.o1;
import wq4.o22;
import wq4.p22;

/* loaded from: classes3.dex */
public final class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422189d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p22 f422190e;

    public m(p pVar, p22 p22Var) {
        this.f422189d = pVar;
        this.f422190e = p22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p pVar = this.f422189d;
        o1 o1Var = pVar.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        o1Var.f379917g.setVisibility(0);
        o1 o1Var2 = pVar.f422200o;
        if (o1Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        GuideSquareLivingCardView liveOne = o1Var2.f379917g;
        kotlin.jvm.internal.o.f(liveOne, "liveOne");
        o22 o22Var = (o22) this.f422190e.f407000h.get(0);
        EasySimpleLivingCardView.e(liveOne, o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 0, 1.3333f, 0, 8, null);
    }
}
