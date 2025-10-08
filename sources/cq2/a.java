package cq2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class a implements fq2.a {

    /* renamed from: d */
    public dq2.o f205266d;

    @Override // fq2.a
    public Map D4() {
        return t();
    }

    public boolean a() {
        ((dq2.a) ((dq2.o) rg0.j1.s(dq2.o.class))).getClass();
        return m0.a();
    }

    public boolean b() {
        return ((dq2.a) ((dq2.o) rg0.j1.s(dq2.o.class))).a();
    }

    public void c(dq2.o oVar) {
        m2.j("MicroMsg.BaseFingerprintImp", "setBiometricManager %s", oVar.toString());
        this.f205266d = oVar;
    }

    public void d(boolean z16) {
        m2.j("MicroMsg.BaseFingerprintImp", "set is open faceid: %s", Boolean.valueOf(z16));
        ((dq2.a) ((dq2.o) rg0.j1.s(dq2.o.class))).getClass();
        m2.j("MicroMsg.AbstractBiometricPayManager", "set is open faceid: %s", Boolean.valueOf(z16));
        m0.c(z16);
    }

    public void e(boolean z16) {
        m2.j("MicroMsg.BaseFingerprintImp", "hy: set isOpenFp: %b", Boolean.valueOf(z16));
        ((dq2.a) ((dq2.o) rg0.j1.s(dq2.o.class))).getClass();
        m2.j("MicroMsg.AbstractBiometricPayManager", "hy: set isOpenFp: %b", Boolean.valueOf(z16));
        m0.b(z16);
    }

    public void f(Context context) {
        m2.j("MicroMsg.BaseFingerprintImp", "showFingerPrintEntrance", null);
        if (a() && !r9()) {
            m2.e("MicroMsg.BaseFingerprintImp", "the fingerprint is open ready, but system has none Finger print ids!", null);
            return;
        }
        if (b() && !l0()) {
            m2.e("MicroMsg.BaseFingerprintImp", "the faceid is open ready, but system has none face ids!", null);
        } else if (vn.v1.f384938f.f384979a != 1) {
            m2.e("MicroMsg.BaseFingerprintImp", "hy: device info not support", null);
        }
    }

    @Override // fq2.a
    public boolean u() {
        return false;
    }

    @Override // fq2.a
    public boolean w2() {
        return false;
    }

    @Override // fq2.a
    public String x9() {
        return "";
    }
}
