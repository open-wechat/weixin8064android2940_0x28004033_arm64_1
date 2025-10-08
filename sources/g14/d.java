package g14;

import com.tencent.mm.sdk.platformtools.m2;
import gd5.s;
import i14.d0;

/* loaded from: classes15.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld5.a f235114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f235115e;

    public d(e eVar, ld5.a aVar) {
        this.f235115e = eVar;
        this.f235114d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = (s) this.f235114d.f297893c;
        e eVar = this.f235115e;
        if (sVar == null) {
            m mVar = eVar.f235116a;
            d0 d0Var = mVar.f235135b;
            d0Var.f266243a = 90007;
            d0Var.f266244b = "signatureResult is null";
            mVar.c();
            return;
        }
        m mVar2 = eVar.f235116a;
        d0 d0Var2 = mVar2.f235135b;
        d0Var2.f266243a = 0;
        d0Var2.f266244b = "OK";
        d0Var2.f266245c = (byte) 1;
        d0Var2.f266246d = sVar.f237640j;
        d0Var2.f266247e = sVar.f237641k;
        if (mVar2.f235137d == null) {
            m2.e("MicroMsg.SoterMpBaseController", "hy: handler not bind", null);
        } else {
            mVar2.b();
            mVar2.f235137d.obtainMessage(0, mVar2.f235135b).sendToTarget();
        }
    }
}
