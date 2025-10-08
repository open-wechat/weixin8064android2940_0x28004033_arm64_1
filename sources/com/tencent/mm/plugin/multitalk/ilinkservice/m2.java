package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;
import wq4.q40;

/* loaded from: classes13.dex */
public class m2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f140919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ byte[] f140920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n2 f140921f;

    public m2(n2 n2Var, int i16, byte[] bArr) {
        this.f140921f = n2Var;
        this.f140919d = i16;
        this.f140920e = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f140919d == 18) {
            byte[] bArr = this.f140920e;
            int i16 = 0;
            if (bArr != null && bArr.length > 0) {
                q40 q40Var = new q40();
                try {
                    q40Var.parseFrom(this.f140920e);
                } catch (IOException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.Multitalk.ILinkService", e16, "ConfFailInfo unable to parse from data", new Object[0]);
                }
                i16 = q40Var.f407992d;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkService", "tim: on switch av fail, retrySeconds: %s", Integer.valueOf(i16));
            c cVar = this.f140921f.f140930a.Y;
            if (cVar != null) {
                Integer numValueOf = Integer.valueOf(i16);
                cVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new l(cVar, -1700, numValueOf));
            }
        }
    }
}
