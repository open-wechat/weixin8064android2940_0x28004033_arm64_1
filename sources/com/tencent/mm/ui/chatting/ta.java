package com.tencent.mm.ui.chatting;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ta extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f190211d;

    /* renamed from: e */
    public final /* synthetic */ va f190212e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ta(AppCompatActivity appCompatActivity, va vaVar) {
        super(0);
        this.f190211d = appCompatActivity;
        this.f190212e = vaVar;
    }

    @Override // di5.a
    public Object invoke() {
        ChattingUIFragment chattingUIFragment;
        com.tencent.mm.ui.y9 controller;
        AppCompatActivity appCompatActivity = this.f190211d;
        ChattingUI chattingUI = appCompatActivity instanceof ChattingUI ? (ChattingUI) appCompatActivity : null;
        if (chattingUI != null && (chattingUIFragment = chattingUI.f186631i) != null && (controller = chattingUIFragment.getController()) != null) {
            controller.s0(this.f190212e.getResources().getDimensionPixelSize(R.dimen.f5), true);
        }
        return null;
    }
}
