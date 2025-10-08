package com.tencent.mm.ui;

import android.view.View;
import android.view.WindowInsets;

/* loaded from: classes11.dex */
public class qj extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f196399h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj(long j16, WindowInsets windowInsets, View view) {
        super(j16, windowInsets);
        this.f196399h = view;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return this.f196399h.getRootWindowInsets();
    }
}
