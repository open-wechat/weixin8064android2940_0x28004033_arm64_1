package vz1;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ byte[] f387412d;

    public o2(s2 s2Var, byte[] bArr) {
        this.f387412d = bArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        rg0.j1.u().d().w(225283, x8.l(this.f387412d));
    }

    public String toString() {
        return super.toString() + "|save";
    }
}
