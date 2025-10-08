package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedMatchView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public GameFeedTitleDescView f132370d;

    /* renamed from: e */
    public GameRoundImageView f132371e;

    /* renamed from: f */
    public GameFeedSubscriptView f132372f;

    /* renamed from: g */
    public com.tencent.mm.plugin.game.model.c f132373g;

    public GameFeedMatchView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedMatchView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132373g;
        if (cVar == null || (y0Var = cVar.f131809d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedMatchView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(y0Var.f386900h)) {
            int iV = aw2.f.v(getContext(), this.f132373g.f131809d.f386900h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132373g;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132373g.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedMatchView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132370d = (GameFeedTitleDescView) findViewById(R.id.gl7);
        this.f132371e = (GameRoundImageView) findViewById(R.id.ahg);
        this.f132372f = (GameFeedSubscriptView) findViewById(R.id.nrj);
        setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386904o == null) {
            setVisibility(8);
            return;
        }
        this.f132373g = cVar;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132370d;
        vv2.x3 x3Var = y0Var.f386904o;
        gameFeedTitleDescView.a(x3Var.f386885d, x3Var.f386887f, null);
        if (x8.K0(y0Var.f386904o.f386886e)) {
            setVisibility(8);
        } else {
            this.f132371e.setVisibility(0);
            aw2.y.a().f(this.f132371e, y0Var.f386904o.f386886e, getResources().getDimensionPixelSize(R.dimen.gb), getResources().getDimensionPixelSize(R.dimen.ga), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
        }
        this.f132372f.setData(y0Var);
        if (this.f132373g.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132373g;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132373g.f131809d.f386898f));
        this.f132373g.f131811f = true;
    }
}
