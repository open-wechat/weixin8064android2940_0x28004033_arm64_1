package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* loaded from: classes8.dex */
public abstract class AppBrandTaskView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public z1 f86648d;

    public AppBrandTaskView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public abstract void a();

    public abstract void b();

    public abstract int getRecentCount();

    public z1 getSceneFactory() {
        return this.f86648d;
    }

    public abstract String getTaskSessionId();

    public abstract e1 getTaskViewListener();

    public void setSceneFactory(z1 z1Var) {
        this.f86648d = z1Var;
    }

    public abstract void setTaskViewListener(e1 e1Var);

    public AppBrandTaskView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }
}
