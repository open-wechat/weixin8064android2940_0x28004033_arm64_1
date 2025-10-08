package com.tencent.mm.plugin.appbrand.page.capsulebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cb1.d0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.ui.oj;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import di5.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.b0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u00a2\u0006\u0004\b\u001a\u0010\u001bB#\b\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\b\u001a\u0010\u001eJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0003H\u0014J\u0012\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u000f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\u0010\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u001a\u0010\u0015\u001a\u00020\b8\u0014X\u0094D\u00a2\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar;", "Lcom/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar;", "", "Landroid/view/View;", "getViewsNeedResponseAlphaAnimation", "Landroid/widget/ImageView;", "getWxaIcon", "getCloseButton", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "Loh5/f0;", "setTitle", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setCloseBtnListener", "setTitleClickListener", "setShareBtnListener", "f", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class AppBrandeEmbedSingleCloseCapsuleBar extends BaseAppBrandSingleCloseCapsuleBar {

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: g, reason: collision with root package name */
    public final View f81447g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f81448h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f81449i;

    /* renamed from: m, reason: collision with root package name */
    public final View f81450m;

    /* renamed from: n, reason: collision with root package name */
    public final View f81451n;

    /* renamed from: o, reason: collision with root package name */
    public final View f81452o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f81453p;

    /* renamed from: q, reason: collision with root package name */
    public final View f81454q;

    /* renamed from: r, reason: collision with root package name */
    public WeAppHalfScreenHeaderTipsListener f81455r;

    /* renamed from: s, reason: collision with root package name */
    public a f81456s;

    /* renamed from: t, reason: collision with root package name */
    public final List f81457t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandeEmbedSingleCloseCapsuleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44231i5, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81447g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.k3f);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f81448h = textView;
        View viewFindViewById3 = findViewById(R.id.h5n);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f81449i = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.qtq);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f81450m = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ocu);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f81451n = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qtt);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f81452o = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.qtu);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81453p = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.qts);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f81454q = viewFindViewById8;
        this.f81457t = b0.c(viewFindViewById4);
        oj.p0(textView.getPaint());
        oj.p0(((TextView) findViewById(R.id.f43106mn5)).getPaint());
    }

    @Override // cb1.d2
    public void a(boolean z16) {
    }

    @Override // cb1.d2
    public boolean b() {
        List list = this.f81457t;
        return (list.isEmpty() ^ true) && ((View) list.get(0)).getAlpha() == 0.0f;
    }

    @Override // cb1.d2
    public float c() {
        List list = this.f81457t;
        if (!list.isEmpty()) {
            return ((View) list.get(0)).getAlpha();
        }
        return 255.0f;
    }

    @Override // cb1.d2
    public void d(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void f(String str, WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener, a onCloseClick) {
        o.g(onCloseClick, "onCloseClick");
        if (str == null || str.length() == 0) {
            View view = this.f81452o;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar", "setHeaderTips", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar", "setHeaderTips", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = this.f81452o;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar", "setHeaderTips", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/page/capsulebar/AppBrandeEmbedSingleCloseCapsuleBar", "setHeaderTips", "(Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenHeaderTipsListener;Lkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f81453p.setText(str);
        if (weAppHalfScreenHeaderTipsListener != null) {
            weAppHalfScreenHeaderTipsListener.b();
        }
        this.f81455r = weAppHalfScreenHeaderTipsListener;
        this.f81456s = onCloseClick;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public View getCloseButton() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public List<View> getViewsNeedResponseAlphaAnimation() {
        return this.f81457t;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    /* renamed from: getWxaIcon, reason: from getter */
    public ImageView getF81449i() {
        return this.f81449i;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public int h(int i16) {
        return i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setCloseBtnListener(View.OnClickListener onClickListener) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setShareBtnListener(View.OnClickListener onClickListener) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setTitle(String str) {
        if (str == null) {
            str = "";
        }
        this.f81448h.setText(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.capsulebar.BaseAppBrandSingleCloseCapsuleBar
    public void setTitleClickListener(View.OnClickListener onClickListener) {
        super.setTitleClickListener(onClickListener);
        this.f81451n.setOnClickListener(onClickListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandeEmbedSingleCloseCapsuleBar(Context context, boolean z16) {
        super(context);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44231i5, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81447g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.k3f);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f81448h = textView;
        View viewFindViewById3 = findViewById(R.id.h5n);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f81449i = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.qtq);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f81450m = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ocu);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f81451n = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qtt);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f81452o = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.qtu);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81453p = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.qts);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f81454q = viewFindViewById8;
        this.f81457t = b0.c(viewFindViewById4);
        oj.p0(textView.getPaint());
        oj.p0(((TextView) findViewById(R.id.f43106mn5)).getPaint());
        viewFindViewById8.setOnClickListener(new d0(this));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppBrandeEmbedSingleCloseCapsuleBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        o.g(context, "context");
        this.TAG = "MicroMsg.AppBrandSingleCloseCapsuleBar";
        View viewFindViewById = LayoutInflater.from(getContext()).inflate(R.layout.f44231i5, this).findViewById(R.id.m7j);
        o.f(viewFindViewById, "findViewById(...)");
        this.f81447g = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.k3f);
        o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f81448h = textView;
        View viewFindViewById3 = findViewById(R.id.h5n);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f81449i = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.qtq);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f81450m = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ocu);
        o.f(viewFindViewById5, "findViewById(...)");
        this.f81451n = viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.qtt);
        o.f(viewFindViewById6, "findViewById(...)");
        this.f81452o = viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.qtu);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f81453p = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.qts);
        o.f(viewFindViewById8, "findViewById(...)");
        this.f81454q = viewFindViewById8;
        this.f81457t = b0.c(viewFindViewById4);
        oj.p0(textView.getPaint());
        oj.p0(((TextView) findViewById(R.id.f43106mn5)).getPaint());
    }
}
