package b92;

import android.widget.TextView;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes14.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f13375d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(c1 c1Var) {
        super(0);
        this.f13375d = c1Var;
    }

    @Override // di5.a
    public Object invoke() {
        c1 c1Var = this.f13375d;
        c1Var.f13245q = false;
        c1Var.f13244p = 0;
        c1Var.A = 0;
        c1Var.B = false;
        KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) c1Var.f13234f;
        ktvRenderLayoutView.f105799o = 0;
        ktvRenderLayoutView.f105797m = -1L;
        ktvRenderLayoutView.f105798n = -1;
        ktvRenderLayoutView.f105796i = true;
        ktvRenderLayoutView.D = false;
        ktvRenderLayoutView.f105794g.b();
        d92.j jVar = ktvRenderLayoutView.f105795h;
        jVar.f209234l = 0;
        jVar.f209224b.clear();
        ktvRenderLayoutView.f105802r.setVisibility(8);
        ktvRenderLayoutView.f105801q.setVisibility(8);
        c1Var.f13250v = 0;
        MMPAGView mMPAGView = c1Var.f13237i;
        mMPAGView.n();
        mMPAGView.setVisibility(4);
        TextView textView = c1Var.f13238j;
        textView.setText("");
        textView.setVisibility(8);
        return oh5.f0.f319900a;
    }
}
