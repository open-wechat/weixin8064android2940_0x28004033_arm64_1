package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(od odVar) {
        super(0);
        this.f99071d = odVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f99071d.f98484f.getF115726d().getIntent();
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("KEY_FINDER_SELF_FLAG", false)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
