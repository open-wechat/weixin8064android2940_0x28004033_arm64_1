package rg0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zq.q f345505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345506e;

    public h2(j2 j2Var, zq.q qVar, int i16) {
        this.f345505d = qVar;
        this.f345506e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i2 i2Var = (i2) this.f345505d.get();
        if (i2Var == null) {
            m2.e("MicroMsg.UpgradeManager", "Fail to get impl class of extendable itf: %s", i2.class.getName());
        } else {
            m2.j("MicroMsg.UpgradeManager", "Invoke extension: %s", i2Var.getClass().getName());
            i2Var.Cf(this.f345506e);
        }
    }
}
