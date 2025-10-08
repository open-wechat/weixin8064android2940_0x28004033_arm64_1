package com.tencent.wechat.aff.migration;

import ah0.v;
import android.os.Build;
import android.os.StatFs;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import com.tencent.wechat.zidl2.ZidlUtil;
import gf5.a0;
import gf5.f0;
import gf5.h70;
import gf5.r;
import gf5.x;
import gf5.y;
import hh1.q;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import rd5.t0;
import rg1.l;
import sg1.a1;
import sg1.b0;
import sg1.b1;
import sg1.c0;
import sg1.c1;
import sg1.d1;
import sg1.e1;
import sg1.f1;
import sg1.g1;
import sg1.h1;
import sg1.i0;
import sg1.i1;
import sg1.j1;
import sg1.l1;
import sg1.m1;
import sg1.v1;
import sg1.y0;
import sg1.z0;

/* loaded from: classes7.dex */
class ZIDL_adYmVsNpB extends ZidlBaseBridge implements a {

    /* renamed from: a, reason: collision with root package name */
    public b f202943a;

    private native void ZIDL_AX(long j16, long j17, boolean z16, long j18, byte[] bArr);

    private native void ZIDL_BX(long j16, long j17);

    private native void ZIDL_CX(long j16, long j17, long j18, String[] strArr);

    private native void ZIDL_DX(long j16, long j17, int i16);

    public void ZIDL_AV(long j16, long j17, String convId, long j18, long j19, long j26, int i16, boolean z16) throws IllegalAccessException {
        m1 m1Var = (m1) this.f202943a;
        m1Var.getClass();
        o.g(convId, "convId");
        m2.j(m1Var.f355884a, "[getChatPackageAsync] taskId=" + j16 + ", convId=" + convId + ", from=" + j18 + ", to=" + j19 + ", offset=" + j26 + ", textOnly=" + z16, null);
        a1 a1Var = new a1(j18, j19, m1Var, j16, j26, z16, convId, j17, i16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, a1Var, 2, null), new b1(m1Var, j16, j26));
        } else {
            int i17 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_BV(long j16, long j17, String convId, byte[] bArr) throws IllegalAccessException {
        b bVar = this.f202943a;
        f0 chatPackage = (f0) ZidlUtil.mmpbUnSerialize(f0.f239781f, bArr);
        m1 m1Var = (m1) bVar;
        m1Var.getClass();
        o.g(convId, "convId");
        o.g(chatPackage, "chatPackage");
        m2.j(m1Var.f355884a, "[insertChatPackageAsync] taskId=" + j16 + ", convId=" + convId, null);
        c1 c1Var = new c1(m1Var, j17, convId, chatPackage, j16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, c1Var, 2, null), new d1(m1Var, j16));
        } else {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_CV(long j16, String convId, long[] jArr, String[] strArr, int[] iArr) throws IllegalAccessException {
        b bVar = this.f202943a;
        ArrayList<Long> svrIdList = ZidlUtil.longArrayToList(jArr);
        ArrayList<String> mediaIdList = ZidlUtil.stringArrayToList(strArr);
        ArrayList<Integer> mediaTypeList = ZidlUtil.intArrayToList(iArr);
        m1 m1Var = (m1) bVar;
        m1Var.getClass();
        o.g(convId, "convId");
        o.g(svrIdList, "svrIdList");
        o.g(mediaIdList, "mediaIdList");
        o.g(mediaTypeList, "mediaTypeList");
        m2.j(m1Var.f355884a, "[filterRestoreMediaAsync] taskId=" + j16 + ", convId=" + convId + ", svrId.size=" + svrIdList.size() + ", mediaId.size=" + mediaIdList.size(), null);
        y0 y0Var = new y0(m1Var, convId, j16, svrIdList, mediaIdList, mediaTypeList, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            l.a(kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, y0Var, 2, null), new z0(m1Var, j16));
        } else {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_DV(long j16, String hashUsername) throws IllegalAccessException {
        m1 m1Var = (m1) this.f202943a;
        m1Var.getClass();
        o.g(hashUsername, "hashUsername");
        m2.j(m1Var.f355884a, "[RSEWUA] hashUsername=".concat(hashUsername), null);
        l1 l1Var = new l1(hashUsername, m1Var, j16, null);
        b0 b0Var = c0.f355809b;
        if (b0Var != null) {
            kotlinx.coroutines.l.d(b0Var, b0Var.f355802d, null, l1Var, 2, null);
        } else {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launch] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public byte[] ZIDL_E() {
        m1 m1Var = (m1) this.f202943a;
        m1Var.getClass();
        a0 a0Var = new a0();
        a0Var.f238071d = q.f261632a.b();
        boolean[] zArr = a0Var.f238078n;
        zArr[1] = true;
        a0Var.f238072e = Build.DEVICE;
        zArr[2] = true;
        a0Var.f238073f = Build.MODEL;
        zArr[3] = true;
        a0Var.f238074g = "Android";
        zArr[4] = true;
        a0Var.f238075h = Build.VERSION.RELEASE;
        zArr[5] = true;
        a0Var.f238076i = z.f182623h;
        zArr[6] = true;
        StatFs statFs = new StatFs(i0.f355834a.b());
        m2.j(m1Var.f355884a, "[getDeviceInfo] blockSize=" + statFs.getBlockSizeLong() + ", blockCount=" + statFs.getBlockCountLong() + ", availableBlock=" + statFs.getAvailableBlocksLong(), null);
        a0Var.f238077m = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        zArr[7] = true;
        return a0Var.toByteArrayOrNull();
    }

    public void ZIDL_F(byte[] bArr) {
        b bVar = this.f202943a;
        gf5.z statusModel = (gf5.z) ZidlUtil.mmpbUnSerialize(gf5.z.f246504i, bArr);
        m1 m1Var = (m1) bVar;
        m1Var.getClass();
        o.g(statusModel, "statusModel");
        h70 h70VarB = statusModel.b();
        m2.j(m1Var.f355884a, "[notifyTaskCode] status is " + h70VarB, null);
        if (h70VarB == h70.NOTIFY_CODE_CONV_DONE) {
            String str = m1Var.f355884a;
            StringBuilder sb6 = new StringBuilder("[notifyTaskCode] status is conv_done, skip notify ui. extra=");
            sb6.append(statusModel.f246509h[2] ? statusModel.f246506e : "");
            m2.j(str, sb6.toString(), null);
            ((t0) t0.f344539d).p(new g1(statusModel, m1Var));
            return;
        }
        if (h70VarB == h70.NOTIFY_CODE_FINISH || h70VarB == h70.NOTIFY_CODE_CANCEL) {
            ((t0) t0.f344539d).p(new h1(m1Var));
        }
        v.V(new i1(statusModel));
        if (m1Var.f355885b || !statusModel.f246507f) {
            return;
        }
        o.d(h70VarB);
        if (v1.b(h70VarB)) {
            return;
        }
        ((t0) t0.f344539d).p(new j1(m1Var));
    }

    public void ZIDL_G(byte[] bArr) throws IllegalAccessException {
        b bVar = this.f202943a;
        y sceneModel = (y) ZidlUtil.mmpbUnSerialize(y.f246246h, bArr);
        m1 m1Var = (m1) bVar;
        m1Var.getClass();
        o.g(sceneModel, "sceneModel");
        m1Var.f355885b = sceneModel.f246248e;
        f1 f1Var = new f1(sceneModel, null);
        b0 b0Var = c0.f355809b;
        if (b0Var == null || kotlinx.coroutines.l.d(b0Var, b0Var.f355803e, null, f1Var, 2, null) == null) {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launchUI] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    public void ZIDL_H(byte[] bArr) throws IllegalAccessException {
        b bVar = this.f202943a;
        x progressModel = (x) ZidlUtil.mmpbUnSerialize(x.f245953n, bArr);
        ((m1) bVar).getClass();
        o.g(progressModel, "progressModel");
        e1 e1Var = new e1(progressModel, null);
        b0 b0Var = c0.f355809b;
        if (b0Var == null || kotlinx.coroutines.l.d(b0Var, b0Var.f355803e, null, e1Var, 2, null) == null) {
            int i16 = uk.b.f373543a;
            m2.e("MM.Mig.MigrationCoroutineScope", "[launchUI] Scope must be initialized", null);
            throw new IllegalAccessException();
        }
    }

    @Override // com.tencent.wechat.aff.migration.a
    public void a(long j16, long j17, ArrayList arrayList) {
        ZIDL_CX(this.nativeHandler, j16, j17, ZidlUtil.stringListToArray(arrayList));
    }

    @Override // com.tencent.wechat.zidl2.ZidlBaseBridge
    public void attachStub(Object obj) {
        b bVar = (b) obj;
        this.f202943a = bVar;
        ((m1) bVar).f355887d = this;
    }

    @Override // com.tencent.wechat.aff.migration.a
    public void b(long j16) {
        ZIDL_BX(this.nativeHandler, j16);
    }

    @Override // com.tencent.wechat.aff.migration.a
    public void c(long j16, boolean z16, long j17, f0 f0Var) {
        ZIDL_AX(this.nativeHandler, j16, z16, j17, f0Var.toByteArrayOrNull());
    }

    @Override // com.tencent.wechat.aff.migration.a
    public void g(long j16, r rVar) {
        ZIDL_DX(this.nativeHandler, j16, rVar.f243844d);
    }
}
