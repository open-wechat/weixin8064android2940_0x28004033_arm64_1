package com.tencent.mm.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public class a3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f197020d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f197021e;

    public a3(n3 n3Var, View view) {
        this.f197021e = n3Var;
        this.f197020d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        n3 n3Var = this.f197021e;
        int i16 = n3Var.f197296y;
        n3Var.getClass();
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewAnimation", "dancy enter Animation not Start!", null);
            this.f197020d.requestLayout();
        }
    }
}
