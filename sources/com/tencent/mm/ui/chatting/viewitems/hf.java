package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public final class hf extends g0 {

    /* renamed from: b */
    public MMNeat7extView f191398b;

    /* renamed from: c */
    public TextView f191399c;

    /* renamed from: d */
    public TextView f191400d;

    /* renamed from: e */
    public gf f191401e;

    /* renamed from: f */
    public o55.r f191402f;

    /* renamed from: g */
    public r55.t f191403g;

    /* renamed from: h */
    public LinearLayout f191404h;

    /* renamed from: i */
    public TextView f191405i;

    /* renamed from: j */
    public WeImageView f191406j;

    public hf a(View view, boolean z16) {
        super.create(view);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) view.findViewById(R.id.bkl);
        this.f191398b = mMNeat7extView;
        mMNeat7extView.setMaxWidth((int) (mMNeat7extView.getContext().getResources().getDimensionPixelSize(R.dimen.sa) / js4.e.f284028g));
        this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
        this.f191399c = (TextView) view.findViewById(R.id.bjp);
        this.f191400d = (TextView) view.findViewById(R.id.bix);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f191401e = new gf(this.f191398b, new com.tencent.mm.pluginsdk.ui.span.w0(this.f191398b.getContext()));
        this.f191404h = (LinearLayout) this.convertView.findViewById(R.id.sk7);
        this.f191405i = (TextView) this.convertView.findViewById(R.id.sk9);
        this.f191406j = (WeImageView) this.convertView.findViewById(R.id.sk8);
        return this;
    }

    public View.OnTouchListener b(nx4.c cVar) {
        com.tencent.mm.ui.chatting.t5 t5Var = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) cVar.f315255c.a(hx4.w.class))).f186784s1;
        if (t5Var == null) {
            return null;
        }
        gf gfVar = this.f191401e;
        gfVar.f191097m = t5Var;
        return gfVar;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191398b;
    }
}
