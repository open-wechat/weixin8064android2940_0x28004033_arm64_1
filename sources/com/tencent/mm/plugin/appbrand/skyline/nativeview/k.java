package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.view.View;
import android.view.ViewTreeObserver;
import io.flutter.util.ViewUtils;

/* loaded from: classes12.dex */
public class k implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnFocusChangeListener f83705d;

    /* renamed from: e */
    public final /* synthetic */ l f83706e;

    public k(l lVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f83706e = lVar;
        this.f83705d = onFocusChangeListener;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public void onGlobalFocusChanged(View view, View view2) {
        l lVar = this.f83706e;
        this.f83705d.onFocusChange(lVar, ViewUtils.childHasFocus(lVar));
    }
}
