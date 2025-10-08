package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class u8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98986d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8(od odVar) {
        super(0);
        this.f98986d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f98986d.f98484f.getF115726d().getIntent();
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("is_from_ad", false)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
