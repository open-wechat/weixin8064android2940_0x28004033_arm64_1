package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedNoGamePlayTemplate extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public GameFeedTitleDescView f132377d;

    /* renamed from: e */
    public FrameLayout f132378e;

    /* renamed from: f */
    public GameRoundImageView f132379f;

    /* renamed from: g */
    public ImageView f132380g;

    /* renamed from: h */
    public RelativeLayout f132381h;

    /* renamed from: i */
    public ImageView f132382i;

    /* renamed from: m */
    public GameDownloadView f132383m;

    /* renamed from: n */
    public TextView f132384n;

    /* renamed from: o */
    public com.tencent.mm.plugin.game.model.c f132385o;

    public GameFeedNoGamePlayTemplate(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedNoGamePlayTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132385o;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386906q == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedNoGamePlayTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.h_1 && !x8.K0(this.f132385o.f131809d.f386906q.f386559h)) {
            int iV = aw2.f.v(getContext(), this.f132385o.f131809d.f386906q.f386559h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132385o;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132385o.f131809d.f386898f, "clickType", "middle"));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedNoGamePlayTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(this.f132385o.f131809d.f386900h)) {
            int iV2 = aw2.f.v(getContext(), this.f132385o.f131809d.f386900h, null, null);
            Context context2 = getContext();
            com.tencent.mm.plugin.game.model.c cVar3 = this.f132385o;
            com.tencent.mm.game.report.l.f(context2, 10, 1024, cVar3.f131807b, iV2, cVar3.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132385o.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedNoGamePlayTemplate", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132377d = (GameFeedTitleDescView) findViewById(R.id.gl7);
        this.f132378e = (FrameLayout) findViewById(R.id.h_1);
        this.f132379f = (GameRoundImageView) findViewById(R.id.cl4);
        this.f132380g = (ImageView) findViewById(R.id.ozp);
        this.f132381h = (RelativeLayout) findViewById(R.id.gje);
        this.f132382i = (ImageView) findViewById(R.id.glm);
        this.f132384n = (TextView) findViewById(R.id.gnr);
        this.f132383m = (GameDownloadView) findViewById(R.id.gl0);
        setOnClickListener(this);
        this.f132378e.setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386906q == null) {
            setVisibility(8);
            return;
        }
        this.f132385o = cVar;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132377d;
        vv2.k4 k4Var = y0Var.f386906q;
        gameFeedTitleDescView.a(k4Var.f386555d, k4Var.f386558g, k4Var.f386561m);
        this.f132378e.setVisibility(0);
        if (x8.K0(y0Var.f386906q.f386557f)) {
            this.f132378e.setVisibility(8);
        } else {
            aw2.y.a().f(this.f132379f, y0Var.f386906q.f386557f, getResources().getDimensionPixelSize(R.dimen.gb), getResources().getDimensionPixelSize(R.dimen.ga), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
            if (x8.K0(y0Var.f386906q.f386559h)) {
                this.f132380g.setVisibility(8);
            } else {
                this.f132380g.setVisibility(0);
            }
        }
        if (y0Var.f386906q.f386560i != null) {
            this.f132381h.setVisibility(0);
            aw2.y.a().b(this.f132382i, y0Var.f386906q.f386560i.f386430d, is4.a.g(getContext()));
            this.f132384n.setText(y0Var.f386906q.f386560i.f386432f);
            com.tencent.mm.plugin.game.model.b bVarA = com.tencent.mm.plugin.game.model.t1.a(y0Var.f386906q.f386560i);
            bVarA.f131779h2 = 10;
            bVarA.f131780i2 = 1024;
            bVarA.f131781j2 = this.f132385o.f131807b;
            this.f132383m.setDownloadInfo(new com.tencent.mm.plugin.game.model.c0(bVarA));
        }
        if (this.f132385o.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132385o;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132385o.f131809d.f386898f));
        this.f132385o.f131811f = true;
    }
}
