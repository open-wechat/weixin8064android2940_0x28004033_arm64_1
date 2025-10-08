package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class w8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(od odVar) {
        super(0);
        this.f99166d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f99166d.f98484f.getF115726d().getIntent();
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("force_show_ad_tip", false)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
