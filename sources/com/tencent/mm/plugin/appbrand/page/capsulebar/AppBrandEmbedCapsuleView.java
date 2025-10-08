package com.tencent.mm.plugin.appbrand.page.capsulebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u00a2\u0006\u0004\b\u0015\u0010\u0016J\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\b\u0010\u0005\u001a\u00020\u0004H\u0014J\u0012\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000eH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandEmbedCapsuleView;", "Lcom/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar;", "Landroid/widget/ImageView;", "getWxaIcon", "Landroid/view/View;", "getCloseButton", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Loh5/f0;", "setTitle", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCloseBtnListener", "setShareBtnListener", "", "getViewsNeedResponseAlphaAnimation", "setExtendBtnListener", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AppBrandEmbedCapsuleView extends BaseAppBrandSingleCloseCapsuleBar {

    /* renamed from: f, reason: collision with root package name */
    public final View f81430f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f81431g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f81432h;

    /* renamed from: i, reason: collision with root package name */
    public final List f81433i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandEmbedCapsuleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44232i6, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81430f = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40851dk4);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f81431g = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.dk7);
        o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = findViewById(R.id.bys);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f81432h = (WeImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.f40428bz4);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f81433i = c0.i((FrameLayout) viewFindViewById3, (FrameLayout) viewFindViewById5);
    }

    @Override // cb1.d2
    public void a(boolean z16) {
    }

    @Override // cb1.d2
    public boolean b() {
        List list = this.f81433i;
        return (list.isEmpty() ^ true) && ((View) list.get(0)).getAlpha() == 0.0f;
    }

    @Override // cb1.d2
    public float c() {
        return this.f81432h.getAlpha();
    }

    @Override // cb1.d2
    public void d(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public View getCloseButton() {
        return this.f81432h;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public List<View> getViewsNeedResponseAlphaAnimation() {
        return this.f81433i;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    /* renamed from: getWxaIcon */
    public ImageView getF81449i() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
        this.f81432h.setOnClickListener(onClickListener);
    }

    public final void setExtendBtnListener(View.OnClickListener onClickListener) {
        this.f81431g.setOnClickListener(onClickListener);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setShareBtnListener(View.OnClickListener onClickListener) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setTitle(String str) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandEmbedCapsuleView(Context context, boolean z16, boolean z17) {
        super(context);
        o.g(context, "context");
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44232i6, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81430f = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f40851dk4);
        o.f(viewFindViewById2, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        this.f81431g = weImageView;
        View viewFindViewById3 = findViewById(R.id.dk7);
        o.f(viewFindViewById3, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.bys);
        o.f(viewFindViewById4, "findViewById(...)");
        WeImageView weImageView2 = (WeImageView) viewFindViewById4;
        this.f81432h = weImageView2;
        View viewFindViewById5 = findViewById(R.id.f40428bz4);
        o.f(viewFindViewById5, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById5;
        this.f81433i = c0.i(frameLayout, frameLayout2);
        if (!z16 && oj.C()) {
            frameLayout.setBackground(getContext().getDrawable(R.drawable.f37655e4));
            weImageView.setIconColor(-1);
            frameLayout2.setBackground(getContext().getDrawable(R.drawable.f37655e4));
            weImageView2.setIconColor(-1);
        } else {
            frameLayout.setBackground(getContext().getDrawable(R.drawable.f37656e5));
            weImageView.setIconColor(getContext().getColor(R.color.BW_0));
            frameLayout2.setBackground(getContext().getDrawable(R.drawable.f37656e5));
            weImageView2.setIconColor(getContext().getColor(R.color.BW_0));
        }
        if (z17) {
            return;
        }
        weImageView.setIconColor(getContext().getColor(R.color.f35488d7));
    }
}
