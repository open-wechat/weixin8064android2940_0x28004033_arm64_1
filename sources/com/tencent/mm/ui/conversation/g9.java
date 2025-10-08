package com.tencent.mm.ui.conversation;

import android.content.Intent;

/* loaded from: classes7.dex */
public final class g9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceChattingUI f194817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g9(OpenImKefuServiceChattingUI openImKefuServiceChattingUI) {
        super(0);
        this.f194817d = openImKefuServiceChattingUI;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f194817d.getIntent();
        return Boolean.valueOf(intent != null ? intent.getBooleanExtra("key_is_confirm_page_shown", false) : false);
    }
}
