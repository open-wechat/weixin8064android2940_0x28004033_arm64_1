package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameBestSellingMore extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public TextView f132248d;

    /* renamed from: e */
    public ImageView f132249e;

    /* renamed from: f */
    public com.tencent.mm.plugin.game.model.c f132250f;

    public GameBestSellingMore(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        vv2.m1 m1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameBestSellingMore", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132250f;
        if (cVar == null || (y0Var = cVar.f131809d) == null || (m1Var = y0Var.f386907r) == null || x8.K0(m1Var.f386608g)) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBestSellingMore", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            com.tencent.mm.game.report.l.f(getContext(), 10, TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED, 999, aw2.f.v(getContext(), this.f132250f.f131809d.f386907r.f386608g, null, null), null, GameIndexListView.getSourceScene(), wv2.a.e(this.f132250f.f131809d.f386898f));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameBestSellingMore", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132248d = (TextView) findViewById(R.id.jr5);
        this.f132249e = (ImageView) findViewById(R.id.jr4);
        setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        vv2.m1 m1Var;
        this.f132250f = cVar;
        if (cVar == null || (y0Var = cVar.f131809d) == null || (m1Var = y0Var.f386907r) == null || x8.K0(m1Var.f386607f)) {
            this.f132248d.setVisibility(8);
            this.f132249e.setVisibility(8);
            setPadding(0, 0, 0, 0);
        } else {
            setPadding(getResources().getDimensionPixelSize(R.dimen.g4), 0, getResources().getDimensionPixelSize(R.dimen.g4), getResources().getDimensionPixelSize(R.dimen.g4));
            this.f132248d.setVisibility(0);
            this.f132249e.setVisibility(0);
            this.f132248d.setText(cVar.f131809d.f386907r.f386607f);
        }
    }
}
