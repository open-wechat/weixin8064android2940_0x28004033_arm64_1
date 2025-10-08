package jc;

import com.tencent.kinda.framework.app.KindaFingerprintImpl;
import com.tencent.kinda.framework.app.KindaHKFingerprintImpl;
import com.tencent.kinda.gen.BioType;
import kotlin.jvm.internal.o;
import rg0.j1;

/* loaded from: classes10.dex */
public final class h {

    /* renamed from: c, reason: collision with root package name */
    public static final KindaHKFingerprintImpl f279065c = new KindaHKFingerprintImpl();

    /* renamed from: a, reason: collision with root package name */
    public final KindaFingerprintImpl f279066a = new KindaFingerprintImpl();

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.mm.wallet_core.g f279067b;

    public final void a(j walletType) {
        o.g(walletType, "walletType");
        if (j.f279070g == walletType) {
            f279065c.cancelBioAuth();
        } else {
            ((dq2.o) j1.s(dq2.o.class)).cancel();
        }
    }

    public final BioType b(j walletType) {
        o.g(walletType, "walletType");
        return j.f279070g == walletType ? f279065c.supportBioType() : this.f279066a.supportBioType();
    }
}
