package com.tencent.mm.wallet_core.ui;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;
import wq4.fl4;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R*\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/wallet_core/ui/WcPayBannerView;", "Landroid/widget/LinearLayout;", "Lwq4/fl4;", "bannerItem", "Loh5/f0;", "setBannerData", "", "value", "bgColor", "I", "getBgColor", "()I", "setBgColor", "(I)V", "textColor", "getTextColor", "setTextColor", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-wxpay_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class WcPayBannerView extends LinearLayout {

    /* renamed from: d */
    public CdnImageView f200743d;

    /* renamed from: e */
    public TextView f200744e;

    /* renamed from: f */
    public WeImageView f200745f;

    /* renamed from: g */
    public LinearLayout f200746g;

    /* renamed from: h */
    public LinearLayout f200747h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WcPayBannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(attributeSet, "attributeSet");
        View viewInflate = View.inflate(context, R.layout.d8x, this);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) viewInflate;
        this.f200746g = linearLayout;
        View viewFindViewById = linearLayout.findViewById(R.id.pgc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f200747h = (LinearLayout) viewFindViewById;
        LinearLayout linearLayout2 = this.f200746g;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById2 = linearLayout2.findViewById(R.id.pg_);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f200743d = (CdnImageView) viewFindViewById2;
        LinearLayout linearLayout3 = this.f200746g;
        if (linearLayout3 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById3 = linearLayout3.findViewById(R.id.pgb);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f200744e = (TextView) viewFindViewById3;
        LinearLayout linearLayout4 = this.f200746g;
        if (linearLayout4 == null) {
            kotlin.jvm.internal.o.o("rootView");
            throw null;
        }
        View viewFindViewById4 = linearLayout4.findViewById(R.id.pg9);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f200745f = (WeImageView) viewFindViewById4;
        CdnImageView cdnImageView = this.f200743d;
        if (cdnImageView == null) {
            kotlin.jvm.internal.o.o("iconIv");
            throw null;
        }
        cdnImageView.setUseSdcardCache(true);
        CdnImageView cdnImageView2 = this.f200743d;
        if (cdnImageView2 != null) {
            cdnImageView2.setImgSavedDir(com.tencent.mm.wallet_core.f.a());
        } else {
            kotlin.jvm.internal.o.o("iconIv");
            throw null;
        }
    }

    public final void a() {
        setBgColor(getResources().getColor(R.color.a7));
        setTextColor(getResources().getColor(R.color.an));
    }

    public final int getBgColor() {
        return 0;
    }

    public final int getTextColor() {
        return 0;
    }

    public final void setBannerData(fl4 fl4Var) {
        boolean z16;
        if (fl4Var == null) {
            setVisibility(8);
            return;
        }
        if (fl4Var.f399148d == 0) {
            setVisibility(8);
            return;
        }
        boolean z17 = false;
        setVisibility(0);
        TextView textView = this.f200744e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView.setLineSpacing(2.0f, 1.0f);
        TextView textView2 = this.f200744e;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView2.setText(fl4Var.f399149e);
        String str = fl4Var.f399150f;
        if (str == null || str.length() == 0) {
            CdnImageView cdnImageView = this.f200743d;
            if (cdnImageView == null) {
                kotlin.jvm.internal.o.o("iconIv");
                throw null;
            }
            cdnImageView.setVisibility(8);
            z16 = false;
        } else {
            CdnImageView cdnImageView2 = this.f200743d;
            if (cdnImageView2 == null) {
                kotlin.jvm.internal.o.o("iconIv");
                throw null;
            }
            cdnImageView2.setUrl(fl4Var.f399150f);
            CdnImageView cdnImageView3 = this.f200743d;
            if (cdnImageView3 == null) {
                kotlin.jvm.internal.o.o("iconIv");
                throw null;
            }
            cdnImageView3.setVisibility(0);
            z16 = true;
        }
        String str2 = fl4Var.f399151g;
        if (str2 == null || str2.length() == 0) {
            WeImageView weImageView = this.f200745f;
            if (weImageView == null) {
                kotlin.jvm.internal.o.o("arrowIv");
                throw null;
            }
            weImageView.setVisibility(8);
        } else {
            setOnClickListener(new g2(this, fl4Var));
            WeImageView weImageView2 = this.f200745f;
            if (weImageView2 == null) {
                kotlin.jvm.internal.o.o("arrowIv");
                throw null;
            }
            weImageView2.setVisibility(0);
            setForeground(getResources().getDrawable(R.drawable.bae));
            z17 = true;
        }
        if (!z16 && !z17) {
            TextView textView3 = this.f200744e;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleTv");
                throw null;
            }
            textView3.setGravity(1);
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(24273, fl4Var.f399152h, 1);
    }

    public final void setBgColor(int i16) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(is4.a.b(getContext(), 8));
        gradientDrawable.setColor(i16);
        LinearLayout linearLayout = this.f200747h;
        if (linearLayout != null) {
            linearLayout.setBackground(gradientDrawable);
        } else {
            kotlin.jvm.internal.o.o("bannerLayout");
            throw null;
        }
    }

    public final void setTextColor(int i16) {
        TextView textView = this.f200744e;
        if (textView == null) {
            kotlin.jvm.internal.o.o("titleTv");
            throw null;
        }
        textView.setTextColor(i16);
        WeImageView weImageView = this.f200745f;
        if (weImageView != null) {
            weImageView.setIconColor(i16);
        } else {
            kotlin.jvm.internal.o.o("arrowIv");
            throw null;
        }
    }
}
