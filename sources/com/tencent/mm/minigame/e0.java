package com.tencent.mm.minigame;

import android.widget.Toast;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ String f65019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(String str) {
        super(0);
        this.f65019d = str;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            Toast.makeText(a3.f181960a, this.f65019d, 0).show();
        } catch (Exception e16) {
            m2.e("WVA.JsApiOperateWVA", "Toast show failed: " + e16.getMessage(), null);
        }
        return oh5.f0.f319900a;
    }
}
