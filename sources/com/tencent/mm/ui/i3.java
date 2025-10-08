package com.tencent.mm.ui;

import android.os.Looper;
import android.os.Message;

/* loaded from: classes10.dex */
public class i3 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public boolean f195731a;

    /* renamed from: b */
    public final /* synthetic */ k3 f195732b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(k3 k3Var, Looper looper) {
        super(looper);
        this.f195732b = k3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (this.f195731a) {
            return;
        }
        synchronized (this.f195732b) {
            k3 k3Var = this.f195732b;
            k3Var.f195856d = k3Var.d();
            k3 k3Var2 = this.f195732b;
            com.tencent.mm.sdk.platformtools.m2.j(k3Var2.f195857e.f195893d, "newcursor updateWorkerRefresh status:%d, what:%s", Integer.valueOf(k3Var2.f195856d), Integer.valueOf(message.what));
        }
        int i16 = message.what;
        if (i16 == 1) {
            this.f195732b.f195857e.q();
        } else if (i16 == 2) {
            this.f195732b.f195857e.r((g3) message.obj, false, true);
        }
    }
}
