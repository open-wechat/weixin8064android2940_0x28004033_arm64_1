package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016\u00a8\u0006\u0010"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/ka;", "Lcom/tencent/mm/plugin/appbrand/ui/fc;", "Lcom/tencent/mm/plugin/appbrand/ui/tc;", "Landroid/view/View;", "getView", "", "progress", "Loh5/f0;", "setProgress", "", "can", "setCanShowHideAnimation", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class ka extends fc {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ka(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        C(true);
        F(0, !(ue.y.f372556b != null ? r0.isDarkMode() : false), true);
        setBackgroundColor(0);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        return "AppBrandUITransparentLoadingSplash";
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public View getView() {
        return this;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void m(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void n(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setCanShowHideAnimation(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        if (!kotlin.jvm.internal.o.b(Looper.getMainLooper(), Looper.myLooper())) {
            post(new ja(this, aVar));
            return;
        }
        setVisibility(8);
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
        if (aVar != null) {
            aVar.invoke();
        }
    }
}
