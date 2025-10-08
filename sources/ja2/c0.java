package ja2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.i7;
import com.tencent.mm.plugin.finder.live.plugin.q7;
import com.tencent.mm.plugin.finder.live.view.a2;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import org.json.JSONException;
import yc2.h1;

/* loaded from: classes3.dex */
public final class c0 implements da2.b {

    /* renamed from: a */
    public final /* synthetic */ h0 f278827a;

    public c0(h0 h0Var) {
        this.f278827a = h0Var;
    }

    @Override // da2.b
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f278827a.f278841f;
    }

    @Override // da2.b
    public void c(qb2.m battleData, di5.l lVar) throws JSONException {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        qa2.s sVar = qa2.s.f334078a;
        if (battleData.f334611a != 2) {
            sVar.a(h1.f433924g);
        } else if (battleData.f334615e != 3) {
            sVar.a(h1.f433925h);
        }
        a2 a2Var = this.f278827a.f278838J;
        if (a2Var != null) {
            q7.t1(((i7) a2Var).f106970a, battleData, lVar);
        }
    }

    @Override // da2.b
    public void onCancel() {
        h0 h0Var = this.f278827a;
        h0Var.f278841f.f3734d.setBackground(h0Var.f278840e.getContext().getResources().getDrawable(R.color.w5));
        LiveBottomSheetPanel liveBottomSheetPanel = h0Var.f278841f.f107936t;
        liveBottomSheetPanel.animate().translationY(0.0f);
        liveBottomSheetPanel.f();
    }
}
