package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.widget.GameTagListView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedGameTemplateView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public ImageView f132348d;

    /* renamed from: e */
    public TextView f132349e;

    /* renamed from: f */
    public GameTagListView f132350f;

    /* renamed from: g */
    public TextView f132351g;

    /* renamed from: h */
    public FrameLayout f132352h;

    /* renamed from: i */
    public GameRoundImageView f132353i;

    /* renamed from: m */
    public ImageView f132354m;

    /* renamed from: n */
    public GameFeedSubscriptView f132355n;

    /* renamed from: o */
    public GameDownloadView f132356o;

    /* renamed from: p */
    public com.tencent.mm.plugin.game.model.c f132357p;

    /* renamed from: q */
    public int f132358q;

    public GameFeedGameTemplateView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a(ImageView imageView, String str) throws Resources.NotFoundException {
        aw2.y.a().f(imageView, str, getResources().getDimensionPixelSize(R.dimen.gb), getResources().getDimensionPixelSize(R.dimen.ga), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedGameTemplateView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132357p;
        if (cVar == null || cVar.f131809d == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedGameTemplateView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.oze && !x8.K0(this.f132357p.f131809d.f386905p.f386760i)) {
            int iV = aw2.f.v(getContext(), this.f132357p.f131809d.f386905p.f386760i, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132357p;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132357p.f131809d.f386898f, "clickType", "middle"));
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedGameTemplateView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(this.f132357p.f131809d.f386900h)) {
            int iV2 = aw2.f.v(getContext(), this.f132357p.f131809d.f386900h, null, null);
            Context context2 = getContext();
            com.tencent.mm.plugin.game.model.c cVar3 = this.f132357p;
            com.tencent.mm.game.report.l.f(context2, 10, 1024, cVar3.f131807b, iV2, cVar3.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132357p.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedGameTemplateView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132348d = (ImageView) findViewById(R.id.glm);
        this.f132349e = (TextView) findViewById(R.id.gnr);
        this.f132350f = (GameTagListView) findViewById(R.id.gp2);
        this.f132351g = (TextView) findViewById(R.id.cu2);
        this.f132352h = (FrameLayout) findViewById(R.id.oze);
        this.f132353i = (GameRoundImageView) findViewById(R.id.h88);
        this.f132354m = (ImageView) findViewById(R.id.ozp);
        this.f132355n = (GameFeedSubscriptView) findViewById(R.id.nrj);
        this.f132356o = (GameDownloadView) findViewById(R.id.gl0);
        setOnClickListener(this);
        this.f132358q = aw2.f.h(getContext()) - is4.a.b(getContext(), 175);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) throws Resources.NotFoundException {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386905p == null) {
            setVisibility(8);
            return;
        }
        this.f132357p = cVar;
        setVisibility(0);
        aw2.y.a().b(this.f132348d, y0Var.f386905p.f386763o.f386430d, is4.a.g(getContext()));
        this.f132349e.setText(y0Var.f386905p.f386763o.f386432f);
        this.f132350f.a(y0Var.f386905p.f386763o.C, this.f132358q);
        if (x8.K0(y0Var.f386905p.f386758g)) {
            this.f132351g.setVisibility(8);
        } else {
            this.f132351g.setText(y0Var.f386905p.f386758g);
            this.f132351g.setVisibility(0);
        }
        this.f132352h.setVisibility(0);
        if (!x8.K0(y0Var.f386905p.f386761m)) {
            a(this.f132353i, y0Var.f386905p.f386759h);
            this.f132354m.setVisibility(0);
        } else if (x8.K0(y0Var.f386905p.f386759h)) {
            this.f132352h.setVisibility(8);
        } else {
            a(this.f132353i, y0Var.f386905p.f386759h);
            this.f132354m.setVisibility(8);
        }
        this.f132352h.setOnClickListener(this);
        this.f132355n.setData(y0Var);
        com.tencent.mm.plugin.game.model.b bVarA = com.tencent.mm.plugin.game.model.t1.a(this.f132357p.f131809d.f386905p.f386763o);
        bVarA.f131779h2 = 10;
        bVarA.f131780i2 = 1024;
        bVarA.f131781j2 = this.f132357p.f131807b;
        this.f132356o.setDownloadInfo(new com.tencent.mm.plugin.game.model.c0(bVarA));
        if (this.f132357p.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132357p;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132357p.f131809d.f386898f));
        this.f132357p.f131811f = true;
    }
}
