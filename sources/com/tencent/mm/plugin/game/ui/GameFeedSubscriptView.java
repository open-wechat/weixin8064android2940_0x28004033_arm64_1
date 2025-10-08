package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class GameFeedSubscriptView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public TextView f132396d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f132397e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f132398f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f132399g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f132400h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f132401i;

    /* renamed from: m, reason: collision with root package name */
    public TextView f132402m;

    /* renamed from: n, reason: collision with root package name */
    public vv2.y0 f132403n;

    public GameFeedSubscriptView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void a(int i16) {
        String strA = i16 == 1 ? wv2.a.a(this.f132403n.f386898f, "clickType", "leftCorner") : wv2.a.a(this.f132403n.f386898f, "clickType", "rightCorner");
        Context context = getContext();
        vv2.y0 y0Var = this.f132403n;
        com.tencent.mm.game.report.l.f(context, 10, 1024, y0Var.f386897e, 7, y0Var.f386899g, GameIndexListView.getSourceScene(), strA);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        vv2.w wVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedSubscriptView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f132403n == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedSubscriptView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.i0g || view.getId() == R.id.i0h || view.getId() == R.id.a_j) {
            vv2.w wVar2 = this.f132403n.f386911v;
            if (wVar2 != null && !x8.K0(wVar2.f386850g)) {
                aw2.f.u(getContext(), this.f132403n.f386911v.f386850g);
                a(1);
            }
        } else if (view.getId() == R.id.m4f && (wVar = this.f132403n.f386912w) != null && !x8.K0(wVar.f386850g)) {
            aw2.f.u(getContext(), this.f132403n.f386912w.f386850g);
            a(2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedSubscriptView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f45198bg1, (ViewGroup) this, true);
        this.f132396d = (TextView) viewInflate.findViewById(R.id.i0g);
        this.f132397e = (TextView) viewInflate.findViewById(R.id.i0h);
        this.f132398f = (LinearLayout) viewInflate.findViewById(R.id.a_j);
        this.f132399g = (ImageView) viewInflate.findViewById(R.id.a9m);
        this.f132400h = (TextView) viewInflate.findViewById(R.id.kb_);
        this.f132401i = (TextView) viewInflate.findViewById(R.id.ou9);
        this.f132402m = (TextView) viewInflate.findViewById(R.id.m4f);
        this.f132396d.setOnClickListener(this);
        this.f132397e.setOnClickListener(this);
        this.f132398f.setOnClickListener(this);
        this.f132402m.setOnClickListener(this);
    }

    public void setData(vv2.y0 y0Var) {
        if (y0Var == null || (y0Var.f386911v == null && y0Var.f386912w == null)) {
            setVisibility(8);
            return;
        }
        this.f132403n = y0Var;
        setVisibility(0);
        this.f132396d.setVisibility(8);
        this.f132397e.setVisibility(8);
        this.f132398f.setVisibility(8);
        vv2.w wVar = y0Var.f386911v;
        if (wVar != null) {
            int i16 = wVar.f386851h;
            if (i16 == 1) {
                this.f132397e.setVisibility(0);
                this.f132397e.setText(y0Var.f386911v.f386849f);
            } else if (i16 == 2) {
                this.f132396d.setVisibility(0);
                this.f132396d.setText(y0Var.f386911v.f386849f);
            } else if (i16 == 3) {
                this.f132398f.setVisibility(0);
                if (!x8.K0(y0Var.f386911v.f386847d)) {
                    aw2.v vVar = new aw2.v();
                    vVar.f10144c = true;
                    aw2.y.a().e(this.f132399g, y0Var.f386911v.f386847d, vVar.a(), null);
                    this.f132399g.setVisibility(0);
                }
                this.f132400h.setText(y0Var.f386911v.f386848e);
                this.f132401i.setText(y0Var.f386911v.f386849f);
            }
        }
        vv2.w wVar2 = y0Var.f386912w;
        if (wVar2 == null) {
            this.f132402m.setVisibility(8);
        } else {
            this.f132402m.setText(wVar2.f386849f);
            this.f132402m.setVisibility(0);
        }
    }
}
