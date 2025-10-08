package com.tencent.mm.plugin.finder.view;

import android.graphics.Rect;
import android.os.Build;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public final class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f124294d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f124295e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f124296f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f124297g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f124298h;

    public h3(View view, int i16, int i17, int i18, int i19) {
        this.f124294d = view;
        this.f124295e = i16;
        this.f124296f = i17;
        this.f124297g = i18;
        this.f124298h = i19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f124294d;
        view.getHitRect(rect);
        int i16 = Build.VERSION.SDK_INT;
        int i17 = this.f124296f;
        int i18 = this.f124295e;
        if (i16 >= 31) {
            rect.inset(-i18, -i17, -this.f124297g, this.f124298h);
        } else {
            rect.inset(-i18, -i17);
        }
        Object parent = view.getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setTouchDelegate(new TouchDelegate(rect, view));
    }
}
