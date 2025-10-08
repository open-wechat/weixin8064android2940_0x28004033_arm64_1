package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class fn implements da2.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gn f111821a;

    public fn(gn gnVar) {
        this.f111821a = gnVar;
    }

    @Override // da2.b
    public com.tencent.mm.plugin.finder.live.plugin.i a() {
        return this.f111821a.f111906f;
    }

    @Override // da2.b
    public void c(qb2.m battleData, di5.l lVar) throws JSONException {
        kotlin.jvm.internal.o.g(battleData, "battleData");
        qa2.s sVar = qa2.s.f334078a;
        if (battleData.f334611a != 2) {
            sVar.a(yc2.h1.f433924g);
        } else if (battleData.f334615e != 3) {
            sVar.a(yc2.h1.f433925h);
        }
        com.tencent.mm.plugin.finder.live.view.a2 a2Var = this.f111821a.f111913p;
        if (a2Var != null) {
            com.tencent.mm.plugin.finder.live.plugin.q7.t1(((com.tencent.mm.plugin.finder.live.plugin.i7) a2Var).f106970a, battleData, lVar);
        }
    }

    @Override // da2.b
    public void onCancel() {
        gn gnVar = this.f111821a;
        gnVar.f111906f.f3734d.setBackground(gnVar.f111905e.getContext().getResources().getDrawable(R.color.f36148w5));
        LiveBottomSheetPanel liveBottomSheetPanel = gnVar.f111906f.f107936t;
        liveBottomSheetPanel.animate().translationY(0.0f);
        liveBottomSheetPanel.f();
    }
}
