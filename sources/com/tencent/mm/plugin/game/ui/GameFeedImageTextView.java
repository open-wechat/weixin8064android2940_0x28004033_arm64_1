package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedImageTextView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public GameFeedTitleDescView f132359d;

    /* renamed from: e */
    public GameRoundImageView f132360e;

    /* renamed from: f */
    public LinearLayout f132361f;

    /* renamed from: g */
    public GameRoundImageView f132362g;

    /* renamed from: h */
    public GameRoundImageView f132363h;

    /* renamed from: i */
    public GameRoundImageView f132364i;

    /* renamed from: m */
    public TextView f132365m;

    /* renamed from: n */
    public GameFeedSubscriptView f132366n;

    /* renamed from: o */
    public int f132367o;

    /* renamed from: p */
    public int f132368p;

    /* renamed from: q */
    public com.tencent.mm.plugin.game.model.c f132369q;

    public GameFeedImageTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f132367o = 0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.y0 y0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedImageTextView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.c cVar = this.f132369q;
        if (cVar == null || (y0Var = cVar.f131809d) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedImageTextView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (!x8.K0(y0Var.f386900h)) {
            int iV = aw2.f.v(getContext(), this.f132369q.f131809d.f386900h, null, null);
            Context context = getContext();
            com.tencent.mm.plugin.game.model.c cVar2 = this.f132369q;
            com.tencent.mm.game.report.l.f(context, 10, 1024, cVar2.f131807b, iV, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.a(this.f132369q.f131809d.f386898f, "clickType", "card"));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedImageTextView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132359d = (GameFeedTitleDescView) findViewById(R.id.gl7);
        this.f132360e = (GameRoundImageView) findViewById(R.id.ahg);
        this.f132361f = (LinearLayout) findViewById(R.id.n0i);
        this.f132362g = (GameRoundImageView) findViewById(R.id.g6r);
        this.f132363h = (GameRoundImageView) findViewById(R.id.mg0);
        this.f132364i = (GameRoundImageView) findViewById(R.id.o65);
        this.f132365m = (TextView) findViewById(R.id.jr7);
        this.f132366n = (GameFeedSubscriptView) findViewById(R.id.nrj);
        setOnClickListener(this);
        this.f132367o = (((aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight()) - (is4.a.b(getContext(), 10) * 2)) / 3;
        int iB = is4.a.b(getContext(), 105);
        this.f132368p = iB;
        int i16 = this.f132367o;
        if (i16 < iB) {
            this.f132368p = i16;
        }
        ViewGroup.LayoutParams layoutParams = this.f132362g.getLayoutParams();
        int i17 = this.f132368p;
        layoutParams.width = i17;
        layoutParams.height = i17;
        this.f132362g.setLayoutParams(layoutParams);
        this.f132363h.setLayoutParams(layoutParams);
        this.f132364i.setLayoutParams(layoutParams);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386901i == null) {
            setVisibility(8);
            return;
        }
        this.f132369q = cVar;
        setVisibility(0);
        GameFeedTitleDescView gameFeedTitleDescView = this.f132359d;
        vv2.m3 m3Var = y0Var.f386901i;
        gameFeedTitleDescView.a(m3Var.f386615d, m3Var.f386616e, null);
        if (x8.L0(y0Var.f386901i.f386617f)) {
            this.f132360e.setVisibility(8);
            this.f132361f.setVisibility(8);
        } else {
            int size = y0Var.f386901i.f386617f.size();
            if (size == 1) {
                this.f132361f.setVisibility(8);
                this.f132360e.setVisibility(0);
                aw2.y.a().f(this.f132360e, (String) y0Var.f386901i.f386617f.get(0), getResources().getDimensionPixelSize(R.dimen.g1), getResources().getDimensionPixelSize(R.dimen.g0), (aw2.f.h(getContext()) - getPaddingLeft()) - getPaddingRight());
            } else {
                this.f132360e.setVisibility(8);
                this.f132361f.setVisibility(0);
                this.f132365m.setVisibility(8);
                aw2.v vVar = new aw2.v();
                vVar.f10145d = true;
                aw2.w wVarA = vVar.a();
                aw2.y.a().e(this.f132362g, (String) y0Var.f386901i.f386617f.get(0), wVarA, null);
                aw2.y.a().e(this.f132363h, (String) y0Var.f386901i.f386617f.get(1), wVarA, null);
                if (size > 2) {
                    aw2.y.a().e(this.f132364i, (String) y0Var.f386901i.f386617f.get(2), wVarA, null);
                    this.f132364i.setVisibility(0);
                    if (size > 3) {
                        this.f132365m.setVisibility(0);
                        this.f132365m.setText(String.format("\u5171%d\u5f20", Integer.valueOf(size)));
                    }
                } else {
                    this.f132364i.setVisibility(4);
                }
            }
        }
        this.f132366n.setData(y0Var);
        if (this.f132369q.f131811f) {
            return;
        }
        Context context = getContext();
        com.tencent.mm.plugin.game.model.c cVar2 = this.f132369q;
        wv2.a.b(context, 10, 1024, cVar2.f131807b, 1, cVar2.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(this.f132369q.f131809d.f386898f));
        this.f132369q.f131811f = true;
    }
}
