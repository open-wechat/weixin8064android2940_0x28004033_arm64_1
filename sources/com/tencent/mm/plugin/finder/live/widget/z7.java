package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes.dex */
public abstract class z7 extends FrameLayout {

    /* renamed from: d */
    public final float f113773d;

    /* renamed from: e */
    public final float f113774e;

    /* renamed from: f */
    public com.tencent.mm.plugin.finder.live.plugin.i f113775f;

    /* renamed from: g */
    public kotlinx.coroutines.x0 f113776g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f113773d = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
        this.f113774e = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x;
        this.f113776g = kotlinx.coroutines.h2.f293122d;
        setOnClickListener(y7.f113682d);
    }

    public void a(com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f113775f = basePlugin;
        this.f113776g = basePlugin.R0().getViewScope();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i getBasePlugin() {
        return this.f113775f;
    }

    public final float getHEIGHT() {
        return this.f113773d;
    }

    public final kotlinx.coroutines.x0 getScope() {
        return this.f113776g;
    }

    public final float getWIDTH() {
        return this.f113774e;
    }

    public final void setBasePlugin(com.tencent.mm.plugin.finder.live.plugin.i iVar) {
        this.f113775f = iVar;
    }

    public final void setScope(kotlinx.coroutines.x0 x0Var) {
        kotlin.jvm.internal.o.g(x0Var, "<set-?>");
        this.f113776g = x0Var;
    }

    public final void setTextBold(TextView tv5) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        com.tencent.mm.ui.oj.o0(tv5.getPaint(), 0.8f);
    }
}
