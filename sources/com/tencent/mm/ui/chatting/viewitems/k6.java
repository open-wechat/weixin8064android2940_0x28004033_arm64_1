package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public final class k6 extends g0 {

    /* renamed from: i, reason: collision with root package name */
    public static final Map f191622i = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public RTChattingEmojiView f191623b;

    /* renamed from: c, reason: collision with root package name */
    public ProgressBar f191624c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f191625d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f191626e;

    /* renamed from: f, reason: collision with root package name */
    public LinearLayout f191627f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f191628g;

    /* renamed from: h, reason: collision with root package name */
    public WeImageView f191629h;

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.f191623b = (RTChattingEmojiView) view.findViewById(R.id.bkm);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f191624c = (ProgressBar) view.findViewById(R.id.bku);
        this.f191625d = (ImageView) view.findViewById(R.id.bqy);
        this.f191626e = (TextView) view.findViewById(R.id.bqq);
        if (!z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.stateIV = (ImageView) view.findViewById(R.id.bqx);
        }
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191627f = (LinearLayout) view.findViewById(R.id.sk7);
        this.f191628g = (TextView) view.findViewById(R.id.sk9);
        this.f191629h = (WeImageView) view.findViewById(R.id.sk8);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.sks);
        if (z16) {
            ((t75.l) ((t75.k) bv4.n0.c(t75.k.class))).Ca();
            in.a0 a0Var = new in.a0();
            uy4.b bVar = a0Var.f271127b;
            a0Var.f271127b = null;
            a0Var.c(bVar, null);
            linearLayout.addView(a0Var.a(view.getContext()));
            setQuoteView(a0Var);
        }
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191623b;
    }
}
