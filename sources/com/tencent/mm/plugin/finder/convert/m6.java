package com.tencent.mm.plugin.finder.convert;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f98317e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.kj f98318f;

    public m6(View view, int i16, com.tencent.mm.ui.kj kjVar) {
        this.f98316d = view;
        this.f98317e = i16;
        this.f98318f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f98316d;
        view.getHitRect(rect);
        rect.left -= this.f98317e;
        this.f98318f.a(new com.tencent.mm.ui.lj(rect, view));
    }
}
