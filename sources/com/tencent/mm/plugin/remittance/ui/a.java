package com.tencent.mm.plugin.remittance.ui;

import android.view.View;

/* loaded from: classes3.dex */
public class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final View f148303d;

    public a(View view) {
        this.f148303d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f148303d;
        boolean zPerformLongClick = view.performLongClick();
        while (!zPerformLongClick) {
            view = (View) view.getParent();
            if (view == null) {
                return;
            } else {
                zPerformLongClick = view.performLongClick();
            }
        }
    }
}
