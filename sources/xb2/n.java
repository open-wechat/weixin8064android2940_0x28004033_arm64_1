package xb2;

import com.tencent.mm.plugin.finder.live.view.EasySimpleLivingCardView;
import com.tencent.mm.plugin.finder.live.view.GuideSquareLivingCardView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import v72.o1;
import wq4.o22;
import wq4.p22;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f422191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p22 f422192e;

    public n(p pVar, p22 p22Var) {
        this.f422191d = pVar;
        this.f422192e = p22Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o1 o1Var = this.f422191d.f422200o;
        if (o1Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        GuideSquareLivingCardView liveTwo = o1Var.f379919i;
        kotlin.jvm.internal.o.f(liveTwo, "liveTwo");
        o22 o22Var = (o22) this.f422192e.f407000h.get(1);
        EasySimpleLivingCardView.e(liveTwo, o22Var != null ? (FinderObject) o22Var.getCustom(2) : null, 1, 1.3333f, 0, 8, null);
    }
}
