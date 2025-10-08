package com.tencent.wechat.aff.affroam;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes14.dex */
class ZIDL_rRMvYRQ6B extends ZidlBaseBridge implements w0 {

    /* renamed from: a, reason: collision with root package name */
    public x0 f202374a;

    private native void ZIDL_BX(long j16, long j17, int i16);

    private native void ZIDL_CI(long j16, int i16, String str);

    private native void ZIDL_DX(long j16, long j17, int i16);

    private native void ZIDL_EX(long j16, long j17, int i16, byte[] bArr);

    private native void ZIDL_FX(long j16, long j17, int i16, byte[] bArr);

    private native void ZIDL_GX(long j16, long j17, int i16, byte[] bArr);

    private native void ZIDL_HX(long j16, long j17, int i16, long[] jArr);

    private native void ZIDL_IX(long j16, long j17, int i16);

    private native void ZIDL_JX(long j16, long j17, int i16, int[] iArr);

    private native void ZIDL_KX(long j16, long j17, int i16);

    private native void ZIDL_LX(long j16, long j17, int i16);

    private native void ZIDL_MX(long j16, long j17, int i16);

    private native void ZIDL_NI(long j16, long j17, long j18, long j19);

    private native void ZIDL_OX(long j16, long j17, int i16);

    private native void ZIDL_PI(long j16, long j17, long j18, long j19);

    private native void ZIDL_QX(long j16, long j17, int i16);

    private native void ZIDL_RX(long j16, long j17, int i16, String str);

    private native void ZIDL_SX(long j16, long j17, int i16);

    private native void ZIDL_TX(long j16, long j17, int i16);

    private native void ZIDL_UX(long j16, long j17, int i16, String str, byte[] bArr);

    private native void ZIDL_VX(long j16, long j17, int i16, byte[] bArr);

    @Override // com.tencent.wechat.aff.affroam.w0
    public void B(long j16, int i16, ArrayList arrayList) {
        ZIDL_HX(this.nativeHandler, j16, i16, ZidlUtil.longListToArray(arrayList));
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void H(long j16, int i16, byte[] bArr) {
        ZIDL_VX(this.nativeHandler, j16, i16, bArr);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void I(long j16, int i16) {
        ZIDL_TX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void L(long j16, int i16, String str, byte[] bArr) {
        ZIDL_UX(this.nativeHandler, j16, i16, str, bArr);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void M(long j16, long j17, long j18) {
        ZIDL_NI(this.nativeHandler, j16, j17, j18);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void T(long j16, int i16) {
        ZIDL_MX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void U(long j16, int i16) {
        ZIDL_IX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void X(long j16, int i16) {
        ZIDL_LX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void Z(long j16, long j17, long j18) {
        ZIDL_PI(this.nativeHandler, j16, j17, j18);
    }

    public void ZIDL_BV(long j16, byte[] bArr, byte[] bArr2) {
        x0 x0Var = this.f202374a;
        p commonInfo = (p) ZidlUtil.mmpbUnSerialize(p.f202528h, bArr);
        ah1.v vVar = (ah1.v) x0Var;
        vVar.getClass();
        kotlin.jvm.internal.o.g(commonInfo, "commonInfo");
        m2.j(vVar.f3506a, " CustomRoamDiskImpl initializeAsync taskId = " + j16, null);
        kh1.v vVar2 = kh1.v.f289500a;
        String str = commonInfo.f202530e;
        kotlin.jvm.internal.o.f(str, "getDeviceId(...)");
        ih1.d dVarE = vVar2.e(str);
        if (dVarE == null || dVarE.f270022b != ih1.g.f270036h) {
            m2.e(vVar.f3506a, "device type error: rawType=" + commonInfo.f202531f + ", unifyDevice=" + dVarE, null);
            w0 w0Var = vVar.f3513h;
            if (w0Var != null) {
                ((ZIDL_rRMvYRQ6B) w0Var).h0(j16, -1);
                return;
            }
            return;
        }
        ih1.d dVarE2 = vVar2.e(dVarE.f270021a);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        lh1.b bVar = lh1.b.f298093a;
        if (dVarE2 == null) {
            dVarE2 = dVarE;
        }
        kh1.g gVarA = (bVar.h(dVarE2) ? lh1.g.f298105a : mh1.g.f304946a).a();
        if (!gVarA.j(dVarE)) {
            m2.e(vVar.f3506a, "mUDiskChannel initialize failed", null);
            w0 w0Var2 = vVar.f3513h;
            if (w0Var2 != null) {
                ((ZIDL_rRMvYRQ6B) w0Var2).h0(j16, -1);
                return;
            }
            return;
        }
        vVar.f3508c = gVarA;
        vVar.f3509d = dVarE;
        int i16 = gVarA instanceof lh1.c ? 4 : 16;
        ExecutorService executorService = vVar.f3510e;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        vVar.f3510e = Executors.newFixedThreadPool(i16, new ah1.b1(vVar.f3507b));
        vVar.f3514i = true;
        w0 w0Var3 = vVar.f3513h;
        if (w0Var3 != null) {
            ((ZIDL_rRMvYRQ6B) w0Var3).h0(j16, 0);
        }
    }

    public void ZIDL_DV(long j16) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, " CustomRoamDiskImpl uninitAsync", null);
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.r(vVar, j16));
    }

    public void ZIDL_EV(long j16) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, "getRoamDiskInfoAsync taskId=" + j16, null);
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.q(vVar, j16));
    }

    public void ZIDL_FV(long j16, String str, int i16) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, "getFileInfoListAsync, parentPath = " + str + ", recursiveDepth = " + i16, null);
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.p(str, vVar, j16));
    }

    public void ZIDL_GV(long j16, String str) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, "getFileInfoAsync filePath=" + str, null);
        ((rd5.t0) rd5.t0.f344539d).g(new ah1.o(str, vVar, j16));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_HV(long r6, java.lang.String[] r8) {
        /*
            r5 = this;
            com.tencent.wechat.aff.affroam.x0 r0 = r5.f202374a
            java.util.ArrayList r8 = com.tencent.wechat.zidl2.ZidlUtil.stringArrayToList(r8)
            ah1.v r0 = (ah1.v) r0
            if (r8 == 0) goto L16
            r0.getClass()
            boolean r1 = r8.isEmpty()
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = 0
            goto L17
        L16:
            r1 = 1
        L17:
            r2 = 0
            if (r1 == 0) goto L31
            java.lang.String r8 = r0.f3506a
            java.lang.String r1 = "dirPaths is null or empty"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r1, r2)
            com.tencent.wechat.aff.affroam.w0 r8 = r0.f3513h
            if (r8 == 0) goto L54
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = -1
            com.tencent.wechat.aff.affroam.ZIDL_rRMvYRQ6B r8 = (com.tencent.wechat.aff.affroam.ZIDL_rRMvYRQ6B) r8
            r8.B(r6, r1, r0)
            goto L54
        L31:
            java.lang.String r1 = r0.f3506a
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getDirsSizeAsync, dirPaths.size="
            r3.<init>(r4)
            int r4 = r8.size()
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            rd5.u0 r1 = rd5.t0.f344539d
            ah1.n r2 = new ah1.n
            r2.<init>(r0, r8, r6)
            rd5.t0 r1 = (rd5.t0) r1
            r1.g(r2)
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wechat.aff.affroam.ZIDL_rRMvYRQ6B.ZIDL_HV(long, java.lang.String[]):void");
    }

    public void ZIDL_IV(long j16, String str) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, " CustomRoamDiskImpl deleteFileAsync", null);
        ((rd5.t0) rd5.t0.f344539d).p(new ah1.e(str, vVar, j16));
    }

    public void ZIDL_JV(long j16, String[] strArr) {
        x0 x0Var = this.f202374a;
        ZidlUtil.stringArrayToList(strArr);
        ah1.v vVar = (ah1.v) x0Var;
        m2.j(vVar.f3506a, " CustomRoamDiskImpl deleteFileListAsync", null);
        w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            ((ZIDL_rRMvYRQ6B) w0Var).g0(j16, 0, new ArrayList());
        }
    }

    public void ZIDL_KV(long j16, String str) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        m2.j(vVar.f3506a, " CustomRoamDiskImpl createDirAsync taskId = " + j16 + ", dirPath = " + str, null);
        w0 w0Var = vVar.f3513h;
        if (w0Var != null) {
            ((ZIDL_rRMvYRQ6B) w0Var).f0(j16, 0);
        }
    }

    public void ZIDL_LV(long j16, String str) {
        ah1.v vVar = (ah1.v) this.f202374a;
        m2.j(vVar.f3506a, " CustomRoamDiskImpl deleteDirAsync", null);
        ((rd5.t0) rd5.t0.f344539d).p(new ah1.d(str, vVar, j16));
    }

    public void ZIDL_MV(long j16, long j17, String str, String str2) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        m2.j(vVar.f3506a, "uploadFileAsync taskId = " + j16 + ", id = " + j17 + ", localPath = " + str + ", remotePath = " + str2, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null || str2 == null) {
            return;
        }
        vVar.a(new ah1.u(str, vVar, j16, jCurrentTimeMillis, str2, j17));
    }

    public void ZIDL_OV(long j16, long j17, String str, String str2) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        m2.j(vVar.f3506a, "downloadFileAsync, taskId = " + j16 + ", remotePath = " + str + ", localPath = " + str2, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str2 == null || str == null) {
            return;
        }
        vVar.a(new ah1.g(vVar, j16, jCurrentTimeMillis, str, str2, j17));
    }

    public void ZIDL_QV(long j16, String str, byte[] bArr) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(j16);
        objArr[1] = str;
        objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : null;
        m2.j(vVar.f3506a, "fileStreamWriteOnceAsync, taskId = %s, remotePath = %s, buf.size = %s", objArr);
        if (str != null) {
            vVar.a(new ah1.m(vVar, j16, str, bArr));
        }
    }

    public void ZIDL_RV(long j16, String remotePath) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        m2.j(vVar.f3506a, "fileStreamWriteBeginAsync taskId=" + j16 + ", remotePath=" + remotePath, null);
        vVar.a(new ah1.k(vVar, remotePath, j16));
    }

    public void ZIDL_SV(long j16, String context, byte[] buf) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buf, "buf");
        vVar.a(new ah1.j(vVar, context, j16, buf));
    }

    public void ZIDL_TV(long j16, String context, byte[] buf) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buf, "buf");
        m2.j(vVar.f3506a, "fileStreamWriteEndAsync taskId=" + j16 + " context=" + context, null);
        vVar.a(new ah1.l(vVar, context, j16, buf));
    }

    public void ZIDL_UV(long j16, String remotePath, long j17) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        kotlin.jvm.internal.o.g(remotePath, "remotePath");
        m2.j(vVar.f3506a, "fileStreamReadBeginAsync taskId=" + j16 + ", remotePath=" + remotePath + ", readSize = " + j17, null);
        vVar.a(new ah1.i(vVar, j16, remotePath, j17));
    }

    public void ZIDL_VV(long j16, String context, long j17) {
        ah1.v vVar = (ah1.v) this.f202374a;
        vVar.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        m2.j(vVar.f3506a, "fileStreamReadAsync taskId=" + j16 + ", readSize=" + j17 + ", readSize=" + j17, null);
        vVar.a(new ah1.h(vVar, context, j16, j17));
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void a0(long j16, int i16, String str) {
        ZIDL_RX(this.nativeHandler, j16, i16, str);
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        x0 x0Var = (x0) obj;
        this.f202374a = x0Var;
        ah1.v vVar = (ah1.v) x0Var;
        m2.j(vVar.f3506a, " CustomRoamDiskImpl setCallback", null);
        vVar.f3513h = this;
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void e0(long j16, int i16, d0 d0Var) {
        ZIDL_FX(this.nativeHandler, j16, i16, d0Var.toByteArrayOrNull());
    }

    public void f0(long j16, int i16) {
        ZIDL_KX(this.nativeHandler, j16, i16);
    }

    public void g0(long j16, int i16, ArrayList arrayList) {
        ZIDL_JX(this.nativeHandler, j16, i16, ZidlUtil.intListToArray(arrayList));
    }

    public void h0(long j16, int i16) {
        ZIDL_BX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void l(long j16, int i16) {
        ZIDL_DX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void n(long j16, int i16) {
        ZIDL_QX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void o(long j16, int i16, x xVar) {
        ZIDL_EX(this.nativeHandler, j16, i16, xVar.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void w(long j16, int i16) {
        ZIDL_SX(this.nativeHandler, j16, i16);
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void x(long j16, int i16, c0 c0Var) {
        ZIDL_GX(this.nativeHandler, j16, i16, c0Var.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.aff.affroam.w0
    public void z(long j16, int i16) {
        ZIDL_OX(this.nativeHandler, j16, i16);
    }
}
