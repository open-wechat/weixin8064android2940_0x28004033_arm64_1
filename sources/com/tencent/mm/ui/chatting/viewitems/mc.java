package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.view.NinePatchCropImageView;

/* loaded from: classes7.dex */
public class mc extends g0 {

    /* renamed from: b */
    public ImageView f191775b;

    /* renamed from: c */
    public TextView f191776c;

    /* renamed from: d */
    public ImageView f191777d;

    /* renamed from: e */
    public TextView f191778e;

    /* renamed from: f */
    public TextView f191779f;

    /* renamed from: g */
    public ImageView f191780g;

    /* renamed from: h */
    public ImageView f191781h;

    /* renamed from: i */
    public ImageView f191782i;

    /* renamed from: j */
    public ImageIndicatorView f191783j;

    /* renamed from: k */
    public int f191784k;

    /* renamed from: l */
    public View f191785l;

    /* renamed from: m */
    public View f191786m;

    public mc a(View view, boolean z16) {
        super.create(view);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.bkg);
        this.f191784k = (int) ((r1.getResources().getDisplayMetrics().widthPixels - view.getContext().getResources().getDimension(R.dimen.c9)) / 2.0f);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
        layoutParams.width = this.f191784k;
        linearLayout.setLayoutParams(layoutParams);
        this.f191775b = (ImageView) view.findViewById(R.id.bnf);
        this.f191776c = (TextView) view.findViewById(R.id.bnp);
        this.f191777d = (ImageView) view.findViewById(R.id.bo1);
        this.f191778e = (TextView) view.findViewById(R.id.bni);
        this.f191779f = (TextView) view.findViewById(R.id.bo0);
        this.f191780g = (ImageView) view.findViewById(R.id.bnk);
        this.f191781h = (ImageView) view.findViewById(R.id.bno);
        this.f191783j = (ImageIndicatorView) view.findViewById(R.id.bnn);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191785l = view.findViewById(R.id.bjy);
        this.f191786m = view.findViewById(R.id.msr);
        if (!(!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg())) {
            this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
            this.maskView = view.findViewById(R.id.bpa);
        }
        if (z16) {
            this.uploadingPB = (ProgressBar) view.findViewById(R.id.ott);
            this.f191782i = (ImageView) view.findViewById(R.id.bqz);
            ImageView imageView = this.f191777d;
            if (imageView instanceof NinePatchCropImageView) {
                ((NinePatchCropImageView) imageView).setNinePatchId(R.drawable.c0j);
            }
        } else {
            ImageView imageView2 = this.f191777d;
            if (imageView2 instanceof NinePatchCropImageView) {
                ((NinePatchCropImageView) imageView2).setNinePatchId(R.drawable.c08);
            }
        }
        ImageView imageView3 = this.f191780g;
        imageView3.setImageDrawable(com.tencent.mm.ui.gk.e(imageView3.getContext(), ((dz0.a7) ((m00.k0) bv4.n0.c(m00.k0.class))).sa() == 1 ? R.raw.icons_filled_channel : R.raw.icons_outlined_finder_icon, is4.a.d(this.f191780g.getContext(), R.color.a7)));
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191785l;
    }
}
