package t85;

import bv4.n0;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.sdk.platformtools.m2;
import ho4.j0;
import ho4.k0;
import java.nio.ByteBuffer;
import jt.r0;
import jt.s0;

/* loaded from: classes13.dex */
public class t {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f362411a = oh5.h.a(m.f362407d);

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f362412b = oh5.h.a(n.f362408d);

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f362413c = oh5.h.a(o.f362409d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f362414d = oh5.h.a(l.f362406d);

    /* renamed from: e, reason: collision with root package name */
    public boolean f362415e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f362416f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f362417g;

    public final boolean a(boolean z16, boolean z17) {
        int i16 = d().f362395a;
        if (i16 == -1) {
            if (z16 || !z17) {
                return true;
            }
        } else if (i16 == 1) {
            return true;
        }
        return false;
    }

    public final c b() {
        return (c) ((oh5.n) this.f362411a).getValue();
    }

    public final f c() {
        return (f) ((oh5.n) this.f362412b).getValue();
    }

    public final c0 d() {
        return (c0) ((oh5.n) this.f362413c).getValue();
    }

    public final r0 e() {
        return ((jk.g) ((s0) n0.c(s0.class))).fa();
    }

    public final boolean f() {
        this.f362415e = true;
        k kVar = (k) c();
        kVar.getClass();
        m2.j("MicroMsg.VoIPMPAudioCapturer", "muteMicrophone", null);
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1);
        byteBufferAllocateDirect.put((byte) 0);
        byteBufferAllocateDirect.position(0);
        f0.f167272b.C(412, byteBufferAllocateDirect, 1);
        wk.w wVar = kVar.f362404a;
        if (wVar != null) {
            wVar.n(true);
        }
        return false;
    }

    public final void g(de4.n mainUiScene) {
        kotlin.jvm.internal.o.g(mainUiScene, "mainUiScene");
        int iOrdinal = mainUiScene.ordinal();
        oh5.g gVar = this.f362414d;
        if (iOrdinal == 0) {
            this.f362415e = false;
            this.f362416f = false;
            this.f362417g = false;
            c0 c0VarD = d();
            c0VarD.getClass();
            ((jk.g) ((s0) n0.c(s0.class))).aa(c0VarD.f362396b);
            d().f362397c = false;
            bv4.m mVarC = n0.c(s0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            s0.kg((s0) mVarC, 3, null, 2, null);
            ((v) ((oh5.n) gVar).getValue()).a();
            return;
        }
        if (iOrdinal == 1) {
            d().f362397c = false;
            bv4.m mVarC2 = n0.c(s0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            s0.kg((s0) mVarC2, 3, null, 2, null);
            return;
        }
        if (iOrdinal == 2) {
            v vVar = (v) ((oh5.n) gVar).getValue();
            j0 j0Var = vVar.f362418a;
            if (j0Var != null) {
                ((k0) n0.c(k0.class)).nh(j0Var);
            }
            vVar.f362418a = null;
            d().getClass();
            bv4.m mVarC3 = n0.c(s0.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            s0.kg((s0) mVarC3, 0, null, 2, null);
            return;
        }
        if (iOrdinal != 3) {
            return;
        }
        this.f362415e = false;
        this.f362416f = false;
        this.f362417g = false;
        c0 c0VarD2 = d();
        c0VarD2.getClass();
        ((jk.g) ((s0) n0.c(s0.class))).aa(c0VarD2.f362396b);
        d().f362397c = true;
        bv4.m mVarC4 = n0.c(s0.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        s0.kg((s0) mVarC4, 0, null, 2, null);
        ((v) ((oh5.n) gVar).getValue()).a();
    }
}
