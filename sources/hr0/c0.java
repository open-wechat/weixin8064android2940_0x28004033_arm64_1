package hr0;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautifyPanel;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FaceEffectView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.FilterView;
import com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.MakeupView;
import com.tencent.mm.plugin.recordvideo.ui.drawer.MMCustomDraggableLayout;
import java.lang.ref.WeakReference;
import jr0.z7;

/* loaded from: classes6.dex */
public final class c0 extends xq0.a implements yq0.n {

    /* renamed from: g */
    public final z7 f264416g;

    /* renamed from: h */
    public final oh5.g f264417h;

    /* renamed from: i */
    public final oh5.g f264418i;

    /* renamed from: m */
    public final oh5.g f264419m;

    /* renamed from: n */
    public final oh5.g f264420n;

    /* renamed from: o */
    public final oh5.g f264421o;

    /* renamed from: p */
    public final oh5.g f264422p;

    /* JADX WARN: Illegal instructions before constructor call */
    public c0(ViewGroup rootView, z7 templateCorePlugin, xq0.z controller) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(templateCorePlugin, "templateCorePlugin");
        kotlin.jvm.internal.o.g(controller, "controller");
        View viewFindViewById = rootView.findViewById(R.id.re3);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        super(viewFindViewById);
        this.f264416g = templateCorePlugin;
        this.f264417h = oh5.h.a(b0.f264414d);
        oh5.i iVar = oh5.i.f319905f;
        this.f264418i = oh5.h.b(iVar, new j(rootView));
        this.f264419m = oh5.h.b(iVar, new m(rootView));
        this.f264420n = oh5.h.b(iVar, new l(rootView));
        this.f264421o = oh5.h.b(iVar, new k(rootView));
        oh5.g gVarB = oh5.h.b(iVar, new i(rootView));
        this.f264422p = gVarB;
        BeautifyPanel beautifyPanel = (BeautifyPanel) gVarB.getValue();
        beautifyPanel.getClass();
        beautifyPanel.f65485e = new WeakReference(this);
        ((BeautifyPanel) gVarB.getValue()).setOnDismissListener(new g(controller));
        this.f426200d.setOnClickListener(new h(this, controller));
    }

    public final BeautyView b() {
        return (BeautyView) this.f264418i.getValue();
    }

    public final FaceEffectView c() {
        return (FaceEffectView) this.f264421o.getValue();
    }

    public final FilterView d() {
        return (FilterView) this.f264420n.getValue();
    }

    public final MakeupView e() {
        return (MakeupView) this.f264419m.getValue();
    }

    public final kotlinx.coroutines.x0 f() {
        return (kotlinx.coroutines.x0) ((oh5.n) this.f264417h).getValue();
    }

    @Override // ki3.r2
    public boolean onBackPress() throws Resources.NotFoundException {
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z26;
        FaceEffectView faceEffectViewC = c();
        if (faceEffectViewC.getVisibility() == 0) {
            faceEffectViewC.a();
            z16 = true;
        } else {
            z16 = false;
        }
        if (z16) {
            return true;
        }
        FilterView filterViewD = d();
        if (filterViewD.getVisibility() == 0) {
            filterViewD.b();
            z17 = true;
        } else {
            z17 = false;
        }
        if (z17) {
            return true;
        }
        MakeupView makeupViewE = e();
        if (makeupViewE.getVisibility() == 0) {
            makeupViewE.a();
            z18 = true;
        } else {
            z18 = false;
        }
        if (z18) {
            return true;
        }
        BeautyView beautyViewB = b();
        if (beautyViewB.getVisibility() == 0) {
            beautyViewB.f65502t.invoke(Boolean.valueOf(beautyViewB.f65504v));
            beautyViewB.d();
            z19 = true;
        } else {
            z19 = false;
        }
        if (z19) {
            return true;
        }
        BeautifyPanel beautifyPanel = (BeautifyPanel) this.f264422p.getValue();
        if (beautifyPanel.getVisibility() == 0) {
            beautifyPanel.f65487g = yq0.g.f438509d;
            MMCustomDraggableLayout.a(beautifyPanel.f65486f, false, 1, null);
            z26 = true;
        } else {
            z26 = false;
        }
        return z26;
    }

    @Override // ki3.r2
    public void release() {
        kotlinx.coroutines.y0.d(f(), this + " release.", null, 2, null);
    }
}
