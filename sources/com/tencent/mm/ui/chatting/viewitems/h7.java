package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.view.NinePatchCropImageView;

/* loaded from: classes7.dex */
public class h7 extends g0 {

    /* renamed from: b */
    public ImageView f191358b;

    /* renamed from: c */
    public TextView f191359c;

    /* renamed from: d */
    public ImageView f191360d;

    /* renamed from: e */
    public TextView f191361e;

    /* renamed from: f */
    public TextView f191362f;

    /* renamed from: g */
    public TextView f191363g;

    /* renamed from: h */
    public ImageView f191364h;

    /* renamed from: i */
    public ImageView f191365i;

    /* renamed from: j */
    public ImageView f191366j;

    /* renamed from: k */
    public ImageIndicatorView f191367k;

    /* renamed from: l */
    public int f191368l;

    /* renamed from: m */
    public View f191369m;

    /* renamed from: n */
    public ImageView f191370n;

    /* renamed from: o */
    public LinearLayout f191371o;

    /* renamed from: p */
    public View f191372p;

    /* renamed from: q */
    public View f191373q;

    /* renamed from: r */
    public View f191374r;

    /* renamed from: s */
    public FrameLayout f191375s;

    /* renamed from: t */
    public View f191376t;

    public h7 a(View view, boolean z16) {
        super.create(view);
        this.f191376t = view.findViewById(R.id.bkg);
        Context context = view.getContext();
        com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(context);
        int iMin = Math.min(pgVarA.f196354a, pgVarA.f196355b);
        boolean z17 = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).sa() == 1;
        boolean z18 = ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).ma() == 1;
        float dimension = z17 ? context.getResources().getDimension(R.dimen.cz) : context.getResources().getDimension(R.dimen.c9);
        this.f191368l = z18 ? is4.a.b(view.getContext(), x61.r.CTRL_INDEX) : (int) ((iMin - dimension) / 2.0f);
        com.tencent.mm.sdk.platformtools.m2.j("ChattingItemAppMsgFinderFeed", "real widthPixels:" + iMin + " ,dp:" + dimension + " , width:" + this.f191368l, null);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f191376t.getLayoutParams();
        layoutParams.width = this.f191368l;
        this.f191376t.setLayoutParams(layoutParams);
        this.f191358b = (ImageView) view.findViewById(R.id.bnf);
        this.f191359c = (TextView) view.findViewById(R.id.bnp);
        this.f191360d = (ImageView) view.findViewById(R.id.bo1);
        this.f191361e = (TextView) view.findViewById(R.id.bni);
        this.f191362f = (TextView) view.findViewById(R.id.bo0);
        this.f191363g = (TextView) view.findViewById(R.id.bo8);
        this.f191364h = (ImageView) view.findViewById(R.id.bnk);
        this.f191365i = (ImageView) view.findViewById(R.id.bno);
        this.f191367k = (ImageIndicatorView) view.findViewById(R.id.bnn);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191369m = view.findViewById(R.id.bjy);
        this.f191370n = (ImageView) view.findViewById(R.id.bne);
        this.f191371o = (LinearLayout) view.findViewById(R.id.cum);
        this.f191372p = view.findViewById(R.id.msr);
        this.f191373q = view.findViewById(R.id.fsk);
        this.f191374r = view.findViewById(R.id.bnq);
        this.f191375s = (FrameLayout) view.findViewById(R.id.ptg);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.ott);
        this.uploadingPB = progressBar;
        if (z16) {
            this.f191366j = (ImageView) view.findViewById(R.id.bqz);
            ImageView imageView = this.f191360d;
            if (imageView instanceof NinePatchCropImageView) {
                ((NinePatchCropImageView) imageView).setNinePatchId(R.drawable.c0j);
            }
        } else {
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            ImageView imageView2 = this.f191360d;
            if (imageView2 instanceof NinePatchCropImageView) {
                ((NinePatchCropImageView) imageView2).setNinePatchId(R.drawable.c08);
            }
        }
        ImageIndicatorView imageIndicatorView = this.f191367k;
        imageIndicatorView.f160789i = R.color.BW_100_Alpha_0_3;
        imageIndicatorView.f160788h = R.color.an;
        ImageView imageView3 = this.f191364h;
        imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(imageView3.getContext(), z17 ? R.raw.icons_filled_channel : R.raw.icons_outlined_finder_icon, is4.a.d(this.f191364h.getContext(), R.color.a7)));
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191369m;
    }
}
