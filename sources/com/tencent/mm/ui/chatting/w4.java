package com.tencent.mm.ui.chatting;

import android.content.Intent;

/* loaded from: classes7.dex */
public class w4 implements oq4.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f193264a;

    public w4(d4 d4Var) {
        this.f193264a = d4Var;
    }

    @Override // oq4.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 227) {
            d4 d4Var = this.f193264a;
            d4Var.G(d4Var.f188446j, i17, intent);
        }
    }
}
