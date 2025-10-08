package com.tencent.mm.ui.base.preference;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class e0 extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f186208a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, Looper looper) {
        super(looper);
        this.f186208a = h0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        h0 h0Var = this.f186208a;
        h0Var.r();
        h0Var.f186234z = System.currentTimeMillis();
    }
}
