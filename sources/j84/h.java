package j84;

import ah0.v;
import b94.j;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import ho4.i0;
import ho4.j0;
import ho4.k0;
import ho4.x;
import java.util.Objects;
import kotlin.jvm.internal.o;
import pp2.f5;

/* loaded from: classes9.dex */
public final class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f278549d;

    /* renamed from: e */
    public final /* synthetic */ j f278550e;

    /* renamed from: f */
    public final /* synthetic */ byte[] f278551f;

    public h(i iVar, j jVar, byte[] bArr) {
        this.f278549d = iVar;
        this.f278550e = jVar;
        this.f278551f = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0 i0Var;
        i0 i0Var2;
        i iVar = this.f278549d;
        j jVar = this.f278550e;
        byte[] bArr = this.f278551f;
        iVar.getClass();
        if (jVar != j.f13472e) {
            if (jVar == j.f13473f) {
                m2.j("MicroMsg.TingAudioFocusController", "abandonFocus  " + iVar.f278554f.f263800a, null);
                j0 j0Var = iVar.f278555g;
                if (j0Var != null) {
                    boolean zNh = ((k0) n0.c(k0.class)).nh(j0Var);
                    iVar.f278555g = null;
                    if (zNh && (iVar.f278554f instanceof x)) {
                        Objects.toString(h84.h.f259912a);
                        h84.h.f259912a = null;
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        ho4.e eVarUc = ((k0) n0.c(k0.class)).uc();
        if (eVarUc.f263791a) {
            j0 j0Var2 = eVarUc.f263792b;
            if (o.b((j0Var2 == null || (i0Var2 = ((io4.e) j0Var2).f271783b) == null) ? null : i0Var2.getClass(), iVar.f278554f.getClass())) {
                j0 j0Var3 = eVarUc.f263792b;
                if (o.b((j0Var3 == null || (i0Var = ((io4.e) j0Var3).f271783b) == null) ? null : i0Var.f263800a, iVar.f278554f.f263800a)) {
                    m2.j("MicroMsg.TingAudioFocusController", "current focus scene is same as request scene, skip", null);
                    v.V(new a(iVar, 0, bArr));
                    return;
                }
            }
        }
        if (((w6) ((f5) n0.c(f5.class))).Oe()) {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus fail, isAnchorLiving", null);
            iVar.g0(null, true);
            v.V(new a(iVar, -1, bArr));
            return;
        }
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(iVar.f278554f, iVar);
        io4.e eVar = (io4.e) j0VarIg;
        if (eVar.f271784c) {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus success, " + iVar.f278554f.f263800a + ", currentLockFocusScene: " + eVar.f271785d, null);
            v.V(new a(iVar, 0, bArr));
        } else {
            m2.j("MicroMsg.TingAudioFocusController", "requestFocus fail", null);
            iVar.g0(j0VarIg, false);
            v.V(new a(iVar, -1, bArr));
        }
        iVar.f278555g = j0VarIg;
    }
}
