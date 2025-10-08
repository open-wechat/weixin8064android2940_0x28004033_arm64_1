package com.tencent.wechat.aff.migration;

import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.repairer.config.migration.RepairerConfigMigrationConvCalcV2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.g0;
import gf5.w;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oh5.j;
import rg1.l;
import sg1.b0;
import sg1.c0;
import sg1.i0;
import sg1.k0;
import sg1.l0;
import sg1.m0;
import sg1.n0;
import sg1.o0;
import sg1.p0;
import sg1.q0;
import sg1.r0;
import sg1.s0;
import sg1.s1;
import sg1.t0;
import sg1.v1;
import sg1.x0;
import tt.v;

/* loaded from: classes7.dex */
class ZIDL_fzUdcSmSB extends ZidlBaseBridge implements g {

    /* renamed from: a, reason: collision with root package name */
    public h f202944a;

    private native void ZIDL_AX(long j16, long j17, int i16, int i17, String str, byte[] bArr);

    private native void ZIDL_BX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_CX(long j16, long j17, byte[][] bArr);

    private native void ZIDL_HX(long j16, long j17, int i16, int i17, int i18, int i19);

    private native void ZIDL_JI(long j16);

    @Override // com.tencent.wechat.aff.migration.g
    public void N(long j16, int i16, int i17, String str, byte[] bArr) {
        ZIDL_AX(this.nativeHandler, j16, i16, i17, str, bArr);
    }

    @Override // com.tencent.wechat.aff.migration.g
    public void S(long j16, ArrayList arrayList) {
        ZIDL_BX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }

    @Override // com.tencent.wechat.aff.migration.g
    public void W(long j16, int i16, int i17, int i18, int i19) {
        ZIDL_HX(this.nativeHandler, j16, i16, i17, i18, i19);
    }

    public void ZIDL_AV(long j16, int i16, String uri, byte[] reqBuf, byte[] bArr) throws IllegalAccessException {
        x0 x0Var = (x0) this.f202944a;
        x0Var.getClass();
        o.g(uri, "uri");
        o.g(reqBuf, "reqBuf");
        StringBuilder sb6 = new StringBuilder("[doOfflineCgiAsync] taskId=");
        sb6.append(j16);
        sb6.append(", funcId=");
        sb6.append(i16);
        sb6.append(", uri=");
        sb6.append(uri);
        sb6.append(", reqBuf=");
        sb6.append(reqBuf.length);
        sb6.append(", extra=");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        m2.j(x0Var.f355972a, sb6.toString(), null);
        k0 k0Var = new k0(i16, reqBuf, bArr, uri, x0Var, j16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, k0Var, 2, null), new l0(i16, x0Var, j16));
        } else {
            int i17 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_BV(long j16, long j17, long j18, boolean z16) throws IllegalAccessException {
        x0 x0Var = (x0) this.f202944a;
        x0Var.getClass();
        int iC = qy1.d.g().c(new RepairerConfigMigrationConvCalcV2());
        m2.j(x0Var.f355972a, "[getAllConversationAsync] taskId=" + j16 + ", start=" + j17 + ", end=" + j18 + ", excludeMedia=" + z16 + ", exptVal=" + iC, null);
        if (iC != 0) {
            m0 m0Var = new m0(j18, j17, z16, x0Var, j16, null);
            b0 b0Var = c0.f355809b;
            if (b0Var != null) {
                l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, m0Var, 2, null), new n0(x0Var, j16));
                return;
            } else {
                int i16 = uk.b.f373543a;
                m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
                throw new IllegalAccessException();
            }
        }
        o0 o0Var = new o0(j18, z16, j17, x0Var, j16, null);
        b0 b0Var2 = c0.f355809b;
        if (b0Var2 != null) {
            l.a(kotlinx.coroutines.l.d(b0Var2, b0Var2.f355802d, null, o0Var, 2, null), new p0(x0Var, j16));
        } else {
            int i17 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_CV(long j16, long j17, long j18, boolean z16, String[] strArr) throws IllegalAccessException {
        h hVar = this.f202944a;
        ArrayList<String> userName = ZidlUtil.stringArrayToList(strArr);
        x0 x0Var = (x0) hVar;
        x0Var.getClass();
        o.g(userName, "userName");
        m2.j(x0Var.f355972a, "[getAllConversationForUserNameAsync] taskId=" + j16 + ", start=" + j17 + ", end=" + j18 + ", excludeMedia=" + z16 + ", userName = " + userName, null);
        q0 q0Var = new q0(j18, z16, j17, userName, x0Var, j16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, q0Var, 2, null), new r0(x0Var, j16));
        } else {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_D(int i16, byte[] bArr) {
        int i17;
        oh5.l lVar;
        h hVar = this.f202944a;
        w notify = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? i16 != 4 ? null : w.NOTIFY_SINGLE_EXPORT_TO_PC : w.NOTIFY_MIG_PAUSE : w.NOTIFY_MIG_CLOSE : w.NOTIFY_MIG_TO_MOBILE : w.NOTIFY_MIG_TO_PC;
        x0 x0Var = (x0) hVar;
        x0Var.getClass();
        o.g(notify, "notify");
        StringBuilder sb6 = new StringBuilder("[notifyToPc] notify=");
        sb6.append(notify);
        sb6.append(", argBuf.size=");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        String string = sb6.toString();
        String str = x0Var.f355972a;
        m2.j(str, string, null);
        int iOrdinal = notify.ordinal();
        if (iOrdinal == 0) {
            String strA = v1.a();
            h1.N("weixin", 17, "local_ip", strA != null ? strA : "");
            return;
        }
        if (iOrdinal == 1) {
            i17 = 18;
        } else if (iOrdinal == 2) {
            i17 = 19;
        } else {
            if (iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new j();
                }
                String strA2 = v1.a();
                if (bArr == null || bArr.length == 0) {
                    m2.e(str, "argBuf is null or empty", null);
                    lVar = new oh5.l("local_ip", strA2 != null ? strA2 : "");
                } else {
                    lf0.g gVar = new lf0.g();
                    g0 from = new g0().parseFrom(bArr);
                    if (strA2 == null) {
                        strA2 = "";
                    }
                    gVar.h("local_ip", strA2);
                    gVar.h("deviceName", from.f240172h[1] ? from.f240168d : "");
                    boolean[] zArr = from.f240172h;
                    gVar.h("contactName", zArr[2] ? from.f240169e : "");
                    gVar.h("nickName", zArr[3] ? from.f240170f : "");
                    gVar.p("createTime", from.f240171g);
                    gVar.o(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 102);
                    lVar = new oh5.l("startExportToPC", gVar.toString());
                }
                h1.N("weixin", 17, (String) lVar.f319907d, (String) lVar.f319908e);
                return;
            }
            i17 = 20;
        }
        h1.N("weixin", i17, "", "");
    }

    public boolean ZIDL_E() {
        ((x0) this.f202944a).getClass();
        return ((s1) ((v) bv4.n0.c(v.class))).fa();
    }

    public boolean ZIDL_F() {
        x0 x0Var = (x0) this.f202944a;
        x0Var.getClass();
        boolean z16 = i0.f355843j != null;
        m2.j(x0Var.f355972a, "isLogout=" + z16, null);
        return z16;
    }

    public byte[] ZIDL_G(String str, byte[] bArr) {
        ((x0) this.f202944a).getClass();
        return new byte[0];
    }

    public void ZIDL_HV(long j16) throws IllegalAccessException {
        x0 x0Var = (x0) this.f202944a;
        x0Var.getClass();
        s0 s0Var = new s0(x0Var, j16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, s0Var, 2, null), new t0(x0Var, j16));
        } else {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_I(boolean z16) {
        x0 x0Var = (x0) this.f202944a;
        m2.j(x0Var.f355972a, "[toggleFlutterPage] isFlutterDisplay=" + x0Var.f355974c, null);
        x0Var.f355974c = z16;
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        h hVar = (h) obj;
        this.f202944a = hVar;
        x0 x0Var = (x0) hVar;
        x0Var.getClass();
        x0Var.f355973b = this;
    }

    @Override // com.tencent.wechat.aff.migration.g
    public void k() {
        ZIDL_JI(this.nativeHandler);
    }

    @Override // com.tencent.wechat.aff.migration.g
    public void m(long j16, ArrayList arrayList) {
        ZIDL_CX(this.nativeHandler, j16, ZidlUtil.mmpbListSerializeToBasic(arrayList));
    }
}
