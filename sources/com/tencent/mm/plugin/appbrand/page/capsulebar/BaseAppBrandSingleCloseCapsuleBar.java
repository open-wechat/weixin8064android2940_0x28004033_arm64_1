package com.tencent.mm.plugin.appbrand.page.capsulebar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import cb1.d2;
import cb1.q0;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenHeaderTipsListener;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.d;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import u3.e;
import u3.j;
import wt0.b;
import wt0.d0;
import wt0.n0;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u001b\b\u0016\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u00a2\u0006\u0004\b%\u0010&B#\b\u0016\u0012\u0006\u0010\"\u001a\u00020!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\u0006\u0010'\u001a\u00020\u0013\u00a2\u0006\u0004\b%\u0010(J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016J\u0006\u0010\r\u001a\u00020\fJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005H\u0016J\u0012\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0012\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0018\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0019H$J\n\u0010\u001b\u001a\u0004\u0018\u00010\fH$R\u001a\u0010 \u001a\u00020\u00058\u0014X\u0094D\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006)"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar;", "Landroid/widget/FrameLayout;", "Lcb1/q0;", "Lcb1/d2;", "", "", "url", "Loh5/f0;", "setWxaIconUrl", "", "percent", "setHeaderAlpha", "Landroid/view/View;", "getView", "desc", "setDesc", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setTitleClickListener", "", "color", "setStyleColor", "onClickListener", "setOptionButtonOnClickListener", "setHomeButtonOnClickListener", "Landroid/widget/ImageView;", "getWxaIcon", "getCloseButton", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class BaseAppBrandSingleCloseCapsuleBar extends FrameLayout implements q0, d2 {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: collision with root package name */
    public boolean f81459e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppBrandSingleCloseCapsuleBar(Context context) {
        super(d.a(context));
        o.g(context, "context");
        this.TAG = "MicroMsg.BaseAppBrandSingleCloseCapsuleBar";
    }

    public void e(float f16) {
        for (View view : getViewsNeedResponseAlphaAnimation()) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Float.valueOf(f16));
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar", "animateHeaderAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            a.f(view, "com/tencent/mm/plugin/appbrand/page/capsulebar/BaseAppBrandSingleCloseCapsuleBar", "animateHeaderAlpha", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            if (f16 == 0.0f) {
                view.setClickable(false);
            } else if (!view.isClickable()) {
                view.setClickable(true);
            }
        }
    }

    public void f(String str, WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener, di5.a onCloseClick) {
        o.g(onCloseClick, "onCloseClick");
    }

    public void g(boolean z16) {
    }

    public abstract View getCloseButton();

    public String getTAG() {
        return this.TAG;
    }

    public final View getView() {
        return this;
    }

    public abstract /* synthetic */ List getViewsNeedResponseAlphaAnimation();

    public abstract ImageView getWxaIcon();

    public int h(int i16) {
        throw new RuntimeException("must override this method");
    }

    public abstract /* synthetic */ void setCloseBtnListener(View.OnClickListener onClickListener);

    public void setDesc(String desc) {
        o.g(desc, "desc");
    }

    public void setHeaderAlpha(float f16) {
        m2.j(getTAG(), "setHeaderAlpha percent[" + f16 + ']', null);
        e(((f16 * 255.0f) / ((float) 100)) / 255.0f);
    }

    public void setHomeButtonOnClickListener(View.OnClickListener onClickListener) {
    }

    public void setOptionButtonOnClickListener(View.OnClickListener onClickListener) {
    }

    public abstract /* synthetic */ void setShareBtnListener(View.OnClickListener onClickListener);

    public void setStyleColor(int i16) {
    }

    public abstract /* synthetic */ void setTitle(String str);

    public void setTitleClickListener(View.OnClickListener onClickListener) {
    }

    public void setWxaIconUrl(String str) {
        if (getWxaIcon() == null) {
            return;
        }
        if (!(str == null || str.length() == 0)) {
            b bVar = d0.f417016a;
            ImageView wxaIcon = getWxaIcon();
            o.d(wxaIcon);
            bVar.a(wxaIcon, str, R.drawable.cbh, new n0());
            return;
        }
        ImageView wxaIcon2 = getWxaIcon();
        if (wxaIcon2 != null) {
            Context context = a3.f181960a;
            Object obj = j.f369215a;
            wxaIcon2.setImageDrawable(e.b(context, R.drawable.cbh));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppBrandSingleCloseCapsuleBar(Context context, AttributeSet attributeSet) {
        super(d.a(context), attributeSet);
        o.g(context, "context");
        this.TAG = "MicroMsg.BaseAppBrandSingleCloseCapsuleBar";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppBrandSingleCloseCapsuleBar(Context context, AttributeSet attributeSet, int i16) {
        super(d.a(context), attributeSet, i16, 0);
        o.g(context, "context");
        this.TAG = "MicroMsg.BaseAppBrandSingleCloseCapsuleBar";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAppBrandSingleCloseCapsuleBar(Context context, AttributeSet attributeSet, int i16, int i17) {
        super(d.a(context), attributeSet, i16, i17);
        o.g(context, "context");
        this.TAG = "MicroMsg.BaseAppBrandSingleCloseCapsuleBar";
    }
}
