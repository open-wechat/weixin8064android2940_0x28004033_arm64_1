package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedMoreGameEntranceView extends RelativeLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public TextView f132375d;

    /* renamed from: e */
    public com.tencent.mm.plugin.game.model.c f132376e;

    public GameFeedMoreGameEntranceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedMoreGameEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132376e;
        if (cVar == null || (y0Var = cVar.f131809d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedMoreGameEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(y0Var.f386900h)) {
            int iV = aw2.f.v(getContext(), this.f132376e.f131809d.f386900h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132376e;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132376e.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedMoreGameEntranceView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132375d = (TextView) findViewById(R.id.jr5);
        setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386909t == null) {
            setVisibility(8);
            return;
        }
        this.f132376e = cVar;
        setVisibility(0);
        this.f132375d.setText(cVar.f131809d.f386909t.f386369d);
        if (this.f132376e.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132376e;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132376e.f131809d.f386898f));
        this.f132376e.f131811f = true;
    }
}
