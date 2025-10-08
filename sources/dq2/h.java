package dq2;

import android.content.Context;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import cq2.l0;
import java.util.Map;
import rg0.j1;
import vn.v1;

/* loaded from: classes10.dex */
public class h extends a {
    @Override // dq2.o
    public boolean E0() {
        m2.j("MicroMsg.DummyBiometricPayManager", "isDeviceEnrolledFaceId", null);
        return false;
    }

    @Override // dq2.a, dq2.o
    public boolean H7() {
        m2.j("MicroMsg.DummyBiometricPayManager", "canUse", null);
        return false;
    }

    @Override // dq2.o
    public fq2.d L0() {
        return null;
    }

    @Override // dq2.o
    public void P0(Object... objArr) {
    }

    @Override // dq2.o
    public void S4(Context context, f fVar, d dVar) {
    }

    @Override // dq2.o
    public boolean T4() {
        m2.j("MicroMsg.DummyBiometricPayManager", "isDeviceHasFingerPrint:false", null);
        return false;
    }

    @Override // dq2.o
    public boolean T7() {
        return false;
    }

    @Override // dq2.o
    public int W7() {
        return 0;
    }

    @Override // dq2.o
    public void cancel() {
    }

    @Override // dq2.o
    public boolean f1() {
        m2.j("MicroMsg.DummyBiometricPayManager", "isFingerprintFreeze", null);
        return false;
    }

    @Override // dq2.o
    public boolean g8(Context context) {
        m2.j("MicroMsg.DummyBiometricPayManager", "isSupportFaceId", null);
        return false;
    }

    @Override // dq2.o
    public void k8(Context context, f fVar, b bVar) {
    }

    @Override // dq2.o
    public void prepare() {
        if (((fq2.a) j1.s(fq2.a.class)) == null) {
            l0 l0Var = new l0();
            l0Var.c(this);
            j1.q(fq2.a.class, l0Var);
        }
        if (v1.f384940h.f384922a && ((u90.m) ((v90.i) n0.c(v90.i.class))).aa()) {
            m2.j("MicroMsg.DummyBiometricPayManager", "maybe soter init fail, reinit", null);
            g0.INSTANCE.y(1104, 42);
            v90.i iVar = (v90.i) n0.c(v90.i.class);
            g gVar = new g(this);
            ((u90.m) iVar).getClass();
            j14.h.a(true, true, gVar);
        }
    }

    @Override // dq2.o
    public boolean q9() {
        m2.j("MicroMsg.DummyBiometricPayManager", "isSupport", null);
        return false;
    }

    @Override // dq2.o
    public Map t() {
        return null;
    }

    @Override // dq2.o
    public boolean u() {
        m2.j("MicroMsg.DummyBiometricPayManager", "isFaceIdFreeze", null);
        return false;
    }

    @Override // dq2.o
    public boolean u8(Context context) {
        m2.j("MicroMsg.DummyBiometricPayManager", "isSupportFingerprint", null);
        return false;
    }

    @Override // dq2.o
    public void w8(boolean z16, boolean z17, boolean z18, Bundle bundle) {
    }

    @Override // dq2.o
    public void z5(Context context, f fVar, b bVar) {
    }
}
