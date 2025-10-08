package com.tencent.mm.wallet_core.ui;

import android.graphics.Rect;
import android.view.TouchDelegate;
import android.view.View;

/* loaded from: classes2.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f200842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f200843e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f200844f;

    public k1(View view, int i16, View view2) {
        this.f200842d = view;
        this.f200843e = i16;
        this.f200844f = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Rect rect = new Rect();
        View view = this.f200842d;
        view.getHitRect(rect);
        int i16 = rect.top;
        int i17 = this.f200843e;
        rect.top = i16 - i17;
        rect.bottom += i17;
        rect.left -= i17;
        rect.right += i17;
        this.f200844f.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
