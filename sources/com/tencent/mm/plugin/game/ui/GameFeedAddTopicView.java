package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedAddTopicView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public GameFeedTitleDescView f132345d;

    /* renamed from: e */
    public TextView f132346e;

    /* renamed from: f */
    public com.tencent.mm.plugin.game.model.c f132347f;

    public GameFeedAddTopicView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedAddTopicView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132347f;
        if (cVar == null || (y0Var = cVar.f131809d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedAddTopicView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(y0Var.f386900h)) {
            int iV = aw2.f.v(getContext(), this.f132347f.f131809d.f386900h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132347f;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132347f.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedAddTopicView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132345d = (GameFeedTitleDescView) findViewById(R.id.gl7);
        this.f132346e = (TextView) findViewById(R.id.m3);
        setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386908s == null) {
            setVisibility(8);
            return;
        }
        this.f132347f = cVar;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132345d;
        vv2.x xVar = cVar.f131809d.f386908s;
        gameFeedTitleDescView.a(xVar.f386877d, xVar.f386878e, null);
        this.f132346e.setText(cVar.f131809d.f386908s.f386879f);
        if (this.f132347f.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132347f;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132347f.f131809d.f386898f));
        this.f132347f.f131811f = true;
    }
}
