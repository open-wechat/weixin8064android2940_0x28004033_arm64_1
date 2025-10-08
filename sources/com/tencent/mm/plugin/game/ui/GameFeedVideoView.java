package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedVideoView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public GameFeedTitleDescView f132407d;

    /* renamed from: e */
    public FrameLayout f132408e;

    /* renamed from: f */
    public GameRoundImageView f132409f;

    /* renamed from: g */
    public LinearLayout f132410g;

    /* renamed from: h */
    public ImageView f132411h;

    /* renamed from: i */
    public TextView f132412i;

    /* renamed from: m */
    public GameFeedSubscriptView f132413m;

    /* renamed from: n */
    public com.tencent.mm.plugin.game.model.c f132414n;

    public GameFeedVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedVideoView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132414n;
        if (cVar == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedVideoView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(cVar.f131809d.f386900h)) {
            int iV = aw2.f.v(getContext(), this.f132414n.f131809d.f386900h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132414n;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132414n.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedVideoView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132407d = (GameFeedTitleDescView) findViewById(R.id.gl7);
        this.f132408e = (FrameLayout) findViewById(R.id.oze);
        this.f132409f = (GameRoundImageView) findViewById(R.id.oye);
        this.f132410g = (LinearLayout) findViewById(R.id.oyj);
        this.f132411h = (ImageView) findViewById(R.id.p04);
        this.f132412i = (TextView) findViewById(R.id.oyk);
        this.f132413m = (GameFeedSubscriptView) findViewById(R.id.nrj);
        setOnClickListener(this);
    }

    public void setLiveData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386903n == null) {
            setVisibility(8);
            return;
        }
        this.f132414n = cVar;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132407d;
        vv2.w3 w3Var = y0Var.f386903n;
        gameFeedTitleDescView.a(w3Var.f386869d, w3Var.f386870e, null);
        if (x8.K0(y0Var.f386903n.f386871f)) {
            this.f132408e.setVisibility(8);
        } else {
            this.f132408e.setVisibility(0);
            aw2.y.a().f(this.f132409f, y0Var.f386903n.f386871f, getResources().getDimensionPixelSize(R.dimen.g1), getResources().getDimensionPixelSize(R.dimen.g0), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
        }
        if (x8.K0(y0Var.f386903n.f386872g)) {
            this.f132410g.setVisibility(8);
        } else {
            this.f132410g.setVisibility(0);
            this.f132411h.setVisibility(0);
            this.f132412i.setText(y0Var.f386903n.f386872g);
        }
        this.f132413m.setData(y0Var);
        if (this.f132414n.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132414n;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132414n.f131809d.f386898f));
        this.f132414n.f131811f = true;
    }

    public void setVideoData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        vv2.z5 z5Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || (z5Var = y0Var.f386902m) == null || x8.K0(z5Var.f386953g)) {
            setVisibility(8);
            return;
        }
        this.f132414n = cVar;
        vv2.y0 y0Var2 = cVar.f131809d;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132407d;
        vv2.z5 z5Var2 = y0Var2.f386902m;
        gameFeedTitleDescView.a(z5Var2.f386950d, z5Var2.f386951e, null);
        aw2.y.a().f(this.f132409f, y0Var2.f386902m.f386953g, getResources().getDimensionPixelSize(R.dimen.g1), getResources().getDimensionPixelSize(R.dimen.g0), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
        if (x8.K0(y0Var2.f386902m.f386952f)) {
            this.f132410g.setVisibility(8);
        } else {
            this.f132410g.setVisibility(0);
            this.f132411h.setVisibility(8);
            this.f132412i.setText(y0Var2.f386902m.f386952f);
        }
        this.f132413m.setData(y0Var2);
    }
}
