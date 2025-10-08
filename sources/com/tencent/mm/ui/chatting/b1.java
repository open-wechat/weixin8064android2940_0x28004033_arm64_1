package com.tencent.mm.ui.chatting;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.ui.chatting.component.vk;

/* loaded from: classes7.dex */
public class b1 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w0 f186847a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(w0 w0Var, Looper looper) {
        super(looper);
        this.f186847a = w0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        w0 w0Var = this.f186847a;
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlay", "reset speaker", null);
            boolean z16 = true;
            w0Var.F(true);
            vk vkVar = w0Var.f193248s;
            if (vkVar != null ? vkVar.f188255e : w0Var.M) {
                z16 = false;
            }
            w0Var.f193250u = z16;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AutoPlay", e16, "", new Object[0]);
        }
    }
}
