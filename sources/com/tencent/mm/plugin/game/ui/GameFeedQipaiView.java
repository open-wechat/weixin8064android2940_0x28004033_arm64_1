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
import java.util.Iterator;

/* loaded from: classes9.dex */
public class GameFeedQipaiView extends LinearLayout implements View.OnClickListener, r75.a0 {

    /* renamed from: d */
    public TextView f132386d;

    /* renamed from: e */
    public TextView f132387e;

    /* renamed from: f */
    public ImageView f132388f;

    /* renamed from: g */
    public LinearLayout f132389g;

    /* renamed from: h */
    public vv2.y0 f132390h;

    public GameFeedQipaiView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameFeedQipaiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (this.f132390h == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedQipaiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() == R.id.jr1) {
            if (!x8.K0(this.f132390h.f386910u.f386842g)) {
                com.tencent.mm.game.report.l.f(getContext(), 10, 1023, 999, aw2.f.v(getContext(), this.f132390h.f386910u.f386842g, null, null), null, GameIndexListView.getSourceScene(), wv2.a.e(this.f132390h.f386898f));
            }
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedQipaiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (iIntValue < 0 || iIntValue > this.f132390h.f386910u.f386840e.size() - 1) {
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedQipaiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        vv2.i1 i1Var = (vv2.i1) this.f132390h.f386910u.f386840e.get(iIntValue);
        if (!x8.K0(i1Var.f386492g)) {
            com.tencent.mm.game.report.l.f(getContext(), 10, 1023, iIntValue + 1, aw2.f.v(getContext(), i1Var.f386492g, null, null), i1Var.f386493h, GameIndexListView.getSourceScene(), wv2.a.e(this.f132390h.f386898f));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameFeedQipaiView", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f132386d = (TextView) findViewById(R.id.obc);
        this.f132387e = (TextView) findViewById(R.id.jr1);
        this.f132388f = (ImageView) findViewById(R.id.jqn);
        this.f132389g = (LinearLayout) findViewById(R.id.gme);
        this.f132387e.setOnClickListener(this);
    }

    public void setData(com.tencent.mm.plugin.game.model.c cVar) {
        vv2.y0 y0Var;
        if (cVar == null || (y0Var = cVar.f131809d) == null || y0Var.f386910u == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        this.f132390h = y0Var;
        if (x8.K0(y0Var.f386910u.f386839d)) {
            this.f132386d.setVisibility(8);
        } else {
            this.f132386d.setText(y0Var.f386910u.f386839d);
            this.f132386d.setVisibility(0);
        }
        if (x8.K0(y0Var.f386910u.f386841f)) {
            this.f132387e.setVisibility(8);
            this.f132388f.setVisibility(8);
        } else {
            this.f132388f.setVisibility(0);
            this.f132387e.setVisibility(0);
            this.f132387e.setText(y0Var.f386910u.f386841f);
        }
        this.f132389g.removeAllViews();
        if (!x8.L0(y0Var.f386910u.f386840e)) {
            Iterator it = y0Var.f386910u.f386840e.iterator();
            while (it.hasNext()) {
                vv2.i1 i1Var = (vv2.i1) it.next();
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.bea, (ViewGroup) this, false);
                viewInflate.setOnClickListener(this);
                viewInflate.setTag(Integer.valueOf(y0Var.f386910u.f386840e.indexOf(i1Var)));
                this.f132389g.addView(viewInflate, new LinearLayout.LayoutParams(-1, -2, 1.0f));
                TextView textView = (TextView) viewInflate.findViewById(R.id.lne);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.lnb);
                TextView textView2 = (TextView) viewInflate.findViewById(R.id.lnd);
                TextView textView3 = (TextView) viewInflate.findViewById(R.id.lna);
                textView.setVisibility(8);
                aw2.y.a().e(imageView, i1Var.f386489d, null, null);
                textView2.setText(i1Var.f386490e);
                textView3.setText(i1Var.f386491f);
            }
        }
        if (cVar.f131811f) {
            return;
        }
        wv2.a.b(getContext(), 10, 1023, cVar.f131807b, 1, cVar.f131809d.f386899g, GameIndexListView.getSourceScene(), wv2.a.e(cVar.f131809d.f386898f));
        cVar.f131811f = true;
    }
}
