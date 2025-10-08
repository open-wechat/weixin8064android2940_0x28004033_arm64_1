package com.tencent.mm.plugin.appbrand.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class c7 extends fc {
    public static final /* synthetic */ int A = 0;

    /* renamed from: x */
    public final Bitmap f84392x;

    /* renamed from: y */
    public final TextView f84393y;

    /* renamed from: z */
    public final View f84394z;

    public c7(Context context, Bitmap bitmap, String str) {
        super(context);
        this.f84392x = bitmap;
        C(true);
        setBackground(new BitmapDrawable(getResources(), bitmap));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.h2, (ViewGroup) this, false);
        this.f84394z = viewInflate;
        addView(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.obc);
        this.f84393y = textView;
        textView.setText(k91.b.f287806m.h().equals(str) ? R.string.ggc : R.string.n_);
        View viewFindViewById = viewInflate.findViewById(R.id.hlr);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash", "<init>", "(Landroid/content/Context;Landroid/graphics/Bitmap;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.hc
    public String G() {
        return "AppBrandRuntimeRestartLoadingSplash";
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

    @Override // com.tencent.mm.plugin.appbrand.ui.hc, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f84392x.recycle();
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setAppServiceType(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public /* bridge */ /* synthetic */ void setCanShowHideAnimation(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.fc, com.tencent.mm.plugin.appbrand.ui.hc, com.tencent.mm.plugin.appbrand.ui.tc
    public void setProgress(int i16) {
    }

    public void setPromptText(String str) {
        this.f84393y.setText(str);
    }

    public void setPromptVisible(boolean z16) {
        View view = this.f84394z;
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash", "setPromptVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/AppBrandRuntimeRestartLoadingSplash", "setPromptVisible", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.tc
    public void y(di5.a aVar) {
        post(new b7(this, aVar));
    }
}
