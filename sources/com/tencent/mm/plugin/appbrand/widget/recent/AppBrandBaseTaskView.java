package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public class AppBrandBaseTaskView extends FrameLayout {

    /* renamed from: d */
    public e1 f86605d;

    /* renamed from: e */
    public AppBrandTaskContainer f86606e;

    /* renamed from: f */
    public d1 f86607f;

    public AppBrandBaseTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public d1 getAppBrandTaskReport() {
        return this.f86607f;
    }

    public e1 getTaskViewListener() {
        return this.f86605d;
    }

    public void setTaskContainer(AppBrandTaskContainer appBrandTaskContainer) {
        this.f86606e = appBrandTaskContainer;
        this.f86607f = appBrandTaskContainer;
    }

    public void setTaskViewListener(e1 e1Var) {
        this.f86605d = e1Var;
    }

    public AppBrandBaseTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
