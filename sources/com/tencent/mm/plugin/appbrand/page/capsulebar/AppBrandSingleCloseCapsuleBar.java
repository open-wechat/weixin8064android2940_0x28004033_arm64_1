package com.tencent.mm.plugin.appbrand.page.capsulebar;

import android.animation.LayoutTransition;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cb1.s1;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;
import s65.x;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u00a2\u0006\u0004\b$\u0010%B#\b\u0016\u0012\u0006\u0010!\u001a\u00020 \u0012\b\u0010#\u001a\u0004\u0018\u00010\"\u0012\u0006\u0010'\u001a\u00020&\u00a2\u0006\u0004\b$\u0010(J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\bH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0011\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016R\u001a\u0010\u0016\u001a\u00020\b8\u0014X\u0094D\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R*\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandSingleCloseCapsuleBar;", "Lcom/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar;", "", "Landroid/view/View;", "getViewsNeedResponseAlphaAnimation", "Landroid/widget/ImageView;", "getWxaIcon", "getCloseButton", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Loh5/f0;", "setTitle", "desc", "setDesc", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCloseBtnListener", "setShareBtnListener", "f", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Lcb1/s1;", "value", "s", "Lcb1/s1;", "getCloseBtnType", "()Lcb1/s1;", "setCloseBtnType", "(Lcb1/s1;)V", "closeBtnType", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AppBrandSingleCloseCapsuleBar extends BaseAppBrandSingleCloseCapsuleBar {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: g, reason: collision with root package name */
    public final View f81435g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f81436h;

    /* renamed from: i, reason: collision with root package name */
    public final WeImageView f81437i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f81438m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f81439n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f81440o;

    /* renamed from: p, reason: collision with root package name */
    public final LinearLayout f81441p;

    /* renamed from: q, reason: collision with root package name */
    public final LinearLayout f81442q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f81443r;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public s1 closeBtnType;

    /* renamed from: t, reason: collision with root package name */
    public final List f81445t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandSingleCloseCapsuleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44233i7, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81435g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bys);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f81436h = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mse);
        o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        this.f81437i = weImageView;
        View viewFindViewById4 = findViewById(R.id.k3f);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f81438m = textView;
        View viewFindViewById5 = findViewById(R.id.h5n);
        o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f81439n = imageView;
        View viewFindViewById6 = findViewById(R.id.f40666cu2);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f81440o = textView2;
        View viewFindViewById7 = findViewById(R.id.oca);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81441p = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.b3v);
        o.f(viewFindViewById8, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById8;
        this.f81442q = linearLayout;
        this.closeBtnType = s1.f21666d;
        this.f81445t = c0.i(weImageView, textView, imageView, textView2);
        linearLayout.setLayoutTransition(new LayoutTransition());
    }

    @Override // cb1.d2
    public void a(boolean z16) {
        int i16 = z16 ? 0 : 8;
        WeImageView weImageView = this.f81436h;
        if (i16 != weImageView.getVisibility()) {
            weImageView.setVisibility(z16 ? 0 : 8);
            this.f81442q.requestLayout();
        }
    }

    @Override // cb1.d2
    public boolean b() {
        List list = this.f81445t;
        return (list.isEmpty() ^ true) && ((View) list.get(0)).getAlpha() == 0.0f;
    }

    @Override // cb1.d2
    public float c() {
        return this.f81439n.getAlpha();
    }

    @Override // cb1.d2
    public void d(boolean z16) {
        int i16 = z16 ? 0 : 8;
        WeImageView weImageView = this.f81437i;
        if (i16 != weImageView.getVisibility()) {
            weImageView.setVisibility(z16 ? 0 : 8);
            this.f81442q.requestLayout();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void g(boolean z16) {
        int i16 = z16 ? 0 : 8;
        LinearLayout linearLayout = this.f81441p;
        if (i16 != linearLayout.getVisibility()) {
            linearLayout.setVisibility(z16 ? 0 : 8);
        }
    }

    public final s1 getCloseBtnType() {
        return this.closeBtnType;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public View getCloseButton() {
        return this.f81436h;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public List<View> getViewsNeedResponseAlphaAnimation() {
        return this.f81445t;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    /* renamed from: getWxaIcon, reason: from getter */
    public ImageView getF81439n() {
        return this.f81439n;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public int h(int i16) {
        return this.f81443r ? i16 == R.color.f35552f5 ? R.color.BW_0 : i16 == R.color.aaw ? R.color.f35393an : i16 : i16;
    }

    public final void i() {
        boolean z16 = this.f81443r;
        int i16 = R.raw.app_brand_half_screen_capsule_bar_close_light;
        int i17 = R.drawable.bdb;
        WeImageView weImageView = this.f81436h;
        if (z16) {
            if (this.closeBtnType == s1.f21667e) {
                weImageView.setImageResource(R.raw.app_brand_half_screen_capsule_bar_close_light);
                weImageView.setIconColor(0);
                j(x.a(getContext(), 32.0f), x.a(getContext(), 32.0f));
                return;
            } else {
                j(getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz), getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz));
                weImageView.setIconColor(getContext().getResources().getColor(R.color.BW_0));
                weImageView.setImageResource(R.drawable.bdb);
                return;
            }
        }
        if (this.closeBtnType == s1.f21667e) {
            if (oj.C()) {
                i16 = R.raw.app_brand_half_screen_capsule_bar_close_dark;
            }
            weImageView.setImageResource(i16);
            weImageView.setIconColor(0);
            j(x.a(getContext(), 32.0f), x.a(getContext(), 32.0f));
            return;
        }
        weImageView.setLayoutParams(new LinearLayout.LayoutParams(getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz), getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz)));
        if (oj.C()) {
            i17 = R.drawable.bda;
        }
        weImageView.setImageResource(i17);
        j(getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz), getContext().getResources().getDimensionPixelOffset(R.dimen.f36518cz));
    }

    public final void j(int i16, int i17) {
        WeImageView weImageView = this.f81436h;
        ViewGroup.LayoutParams layoutParams = weImageView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = i16;
            layoutParams.width = i17;
        }
        weImageView.requestLayout();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
        this.f81436h.setOnClickListener(onClickListener);
    }

    public final void setCloseBtnType(s1 value) {
        o.g(value, "value");
        this.closeBtnType = value;
        i();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setDesc(String desc) {
        o.g(desc, "desc");
        TextView textView = this.f81440o;
        textView.setVisibility(0);
        textView.setText(desc);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setShareBtnListener(View.OnClickListener onClickListener) {
        this.f81437i.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.f81438m.setText(str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandSingleCloseCapsuleBar(Context context, boolean z16) {
        super(context);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44233i7, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81435g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bys);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f81436h = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mse);
        o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        this.f81437i = weImageView;
        View viewFindViewById4 = findViewById(R.id.k3f);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f81438m = textView;
        View viewFindViewById5 = findViewById(R.id.h5n);
        o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f81439n = imageView;
        View viewFindViewById6 = findViewById(R.id.f40666cu2);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f81440o = textView2;
        View viewFindViewById7 = findViewById(R.id.oca);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81441p = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.b3v);
        o.f(viewFindViewById8, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById8;
        this.f81442q = linearLayout;
        this.closeBtnType = s1.f21666d;
        this.f81445t = c0.i(weImageView, textView, imageView, textView2);
        linearLayout.setLayoutTransition(new LayoutTransition());
        this.f81443r = z16;
        viewFindViewById.setBackgroundColor(getContext().getResources().getColor(h(R.color.a9e)));
        textView.setTextColor(getContext().getResources().getColor(h(R.color.f35552f5)));
        i();
        weImageView.setImageResource(R.raw.app_brand_half_screenc_capsule_bar_share);
        if (z16) {
            weImageView.setIconColor(getContext().getResources().getColor(R.color.BW_0));
        } else {
            weImageView.setIconColor(getContext().getResources().getColor(R.color.f35550f3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandSingleCloseCapsuleBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44233i7, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81435g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.bys);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f81436h = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.mse);
        o.f(viewFindViewById3, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById3;
        this.f81437i = weImageView;
        View viewFindViewById4 = findViewById(R.id.k3f);
        o.f(viewFindViewById4, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById4;
        this.f81438m = textView;
        View viewFindViewById5 = findViewById(R.id.h5n);
        o.f(viewFindViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById5;
        this.f81439n = imageView;
        View viewFindViewById6 = findViewById(R.id.f40666cu2);
        o.f(viewFindViewById6, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById6;
        this.f81440o = textView2;
        View viewFindViewById7 = findViewById(R.id.oca);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81441p = (LinearLayout) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.b3v);
        o.f(viewFindViewById8, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById8;
        this.f81442q = linearLayout;
        this.closeBtnType = s1.f21666d;
        this.f81445t = c0.i(weImageView, textView, imageView, textView2);
        linearLayout.setLayoutTransition(new LayoutTransition());
    }
}
