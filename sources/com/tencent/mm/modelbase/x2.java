package com.tencent.mm.modelbase;

import android.os.RemoteException;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class x2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.network.k0 f66735d;

    /* renamed from: e */
    public final /* synthetic */ int f66736e;

    /* renamed from: f */
    public final /* synthetic */ int f66737f;

    /* renamed from: g */
    public final /* synthetic */ y2 f66738g;

    public x2(y2 y2Var, com.tencent.mm.network.k0 k0Var, int i16, int i17) {
        this.f66738g = y2Var;
        this.f66735d = k0Var;
        this.f66736e = i16;
        this.f66737f = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f66735d.Jg(new y2(new m1(), this.f66738g.f66746h, null), this.f66736e, this.f66737f, "");
        } catch (RemoteException e16) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RemoteReqResp", "exception:%s", c4.c(e16));
        }
    }
}
