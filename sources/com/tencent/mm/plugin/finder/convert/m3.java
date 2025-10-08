package com.tencent.mm.plugin.finder.convert;

import android.graphics.Rect;
import android.view.View;

/* loaded from: classes2.dex */
public final class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f98309d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f98310e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.kj f98311f;

    public m3(View view, int i16, com.tencent.mm.ui.kj kjVar) {
        this.f98309d = view;
        this.f98310e = i16;
        this.f98311f = kjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rect = new Rect();
        View view = this.f98309d;
        view.getHitRect(rect);
        rect.left -= this.f98310e;
        this.f98311f.a(new com.tencent.mm.ui.lj(rect, view));
    }
}
