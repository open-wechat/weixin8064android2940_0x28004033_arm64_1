package com.tencent.mm.plugin.game.ui;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ProgressBar;

/* loaded from: classes3.dex */
public class n3 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ProgressBar f133220a;

    public n3(p3 p3Var, ProgressBar progressBar) {
        this.f133220a = progressBar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        com.tencent.mm.sdk.platformtools.x3.h(new m3(this));
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}
