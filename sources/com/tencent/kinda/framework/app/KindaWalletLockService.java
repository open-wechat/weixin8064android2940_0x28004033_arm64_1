package com.tencent.kinda.framework.app;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.core.app.ComponentActivity;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KWalletLockService;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.fingerprint.faceid.auth.WalletFaceIdDialog;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import cq2.d2;
import cq2.e1;
import cq2.j2;
import dd5.a;
import i14.g0;
import iw1.d0;
import iw1.e0;
import j31.e;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import jd5.b;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import qd5.m;
import rg0.j1;
import sg4.g;
import tg4.h;
import tg4.i;
import tg4.j;
import tg4.k;
import v55.c1;
import v55.y;
import wg4.n;
import wk5.c;
import wq4.lb5;
import wq4.mb5;
import wq4.nh5;
import wq4.nn4;
import wq4.on4;
import wq4.wt4;
import wq4.xt4;
import z00.q;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 82\u00020\u0001:\u00018B\u0007\u00a2\u0006\u0004\b6\u00107J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0002H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0012\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\r\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u000e\u001a\u00020\u0002H\u0016J\u0012\u0010\u000f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0010\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J \u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\u0002H\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001eH\u0016J&\u0010$\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016J.\u0010(\u001a\u00020\b2\u0006\u0010%\u001a\u00020\u001e2\b\u0010&\u001a\u0004\u0018\u00010\u00142\b\u0010'\u001a\u0004\u0018\u00010\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016R\u0016\u0010)\u001a\u00020\u00118\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00118\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b+\u0010*R\u0016\u0010,\u001a\u00020\u00118\u0002@\u0002X\u0082.\u00a2\u0006\u0006\n\u0004\b,\u0010*R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b4\u00105\u00a8\u00069"}, d2 = {"Lcom/tencent/kinda/framework/app/KindaWalletLockService;", "Lcom/tencent/kinda/gen/KWalletLockService;", "", "isWalletLockSupportFaceId", "isDeviceSupportUseTouchLock", "isAndroidDeviceUsingFaceID", "isiOSDeviceUsingFaceID", "isDeviceEnrolledBioData", "Loh5/f0;", "setWalletlockClose", "Lcom/tencent/kinda/gen/ITransmitKvData;", "data", "setTouchLockOpen", "setTouchLockClose", "isTouchLockOpenLocal", "setPatternLockOpen", "isPatternLockOpenLocal", "Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;", "callback", "checkIfPatternLockVerifyLocalImpl", "", "pwd", "isOffline", "prepareAndroidTouchLockAuthImpl", "showTouchLockAuthViewImpl", "releaseTouchLockService", "isPatternLockBlock", "setPatternLockBlock", "", "getPatternLockBlockTimeInterval", "", "getPatternLockVerifyErrorCount", "count", "setPatternLockVerifyErrorCount", "hash", "token", "callPatternLockRegisterImpl", "cmd", "nowHash", "newHash", "callPatternLockOpImpl", "patternLocalKindaCallback", "Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;", "prepareKindaCallback", "authenKindaCallback", "Ltg4/h;", "patternLocalResultCallback", "Ltg4/h;", "Ltg4/i;", "prepareResultCallback", "Ltg4/i;", "Ltg4/j;", "touchLockAuthCallback", "Ltg4/j;", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaWalletLockService implements KWalletLockService {
    private static final String TAG = "MicroMsg.KindaWalletLockService";
    private VoidITransmitKvDataCallback authenKindaCallback;
    private VoidITransmitKvDataCallback patternLocalKindaCallback;
    private VoidITransmitKvDataCallback prepareKindaCallback;
    private final h patternLocalResultCallback = new h() { // from class: com.tencent.kinda.framework.app.KindaWalletLockService$patternLocalResultCallback$1
        @Override // tg4.h
        public final void onCheck(int i16, String str) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("verify_local", i16);
            if (!x8.K0(str)) {
                iTransmitKvDataCreate.putString("svr_hash", str);
            }
            VoidITransmitKvDataCallback voidITransmitKvDataCallback = this.this$0.patternLocalKindaCallback;
            if (voidITransmitKvDataCallback != null) {
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            } else {
                o.o("patternLocalKindaCallback");
                throw null;
            }
        }
    };
    private final i prepareResultCallback = new i() { // from class: com.tencent.kinda.framework.app.KindaWalletLockService$prepareResultCallback$1
        @Override // tg4.i
        public final void onPrepare(int i16, String str) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("retCode", i16);
            iTransmitKvDataCreate.putString("errMsg", str);
            VoidITransmitKvDataCallback voidITransmitKvDataCallback = this.this$0.prepareKindaCallback;
            if (voidITransmitKvDataCallback != null) {
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            } else {
                o.o("prepareKindaCallback");
                throw null;
            }
        }
    };
    private final j touchLockAuthCallback = new j() { // from class: com.tencent.kinda.framework.app.KindaWalletLockService$touchLockAuthCallback$1
        @Override // tg4.j
        public final void onAuthResult(int i16, String str, String str2, String str3, String str4) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putInt("retCode", i16);
            iTransmitKvDataCreate.putString("errMsg", str);
            iTransmitKvDataCreate.putString("auth_fid", str2);
            iTransmitKvDataCreate.putString("auth_json", str3);
            iTransmitKvDataCreate.putString("auth_sign", str4);
            VoidITransmitKvDataCallback voidITransmitKvDataCallback = this.this$0.authenKindaCallback;
            if (voidITransmitKvDataCallback != null) {
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            } else {
                o.o("authenKindaCallback");
                throw null;
            }
        }
    };

    private final boolean isWalletLockSupportFaceId() {
        return true;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void callPatternLockOpImpl(final int i16, String str, String str2, final VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        l lVar = new l();
        lVar.f66574a = new nn4();
        lVar.f66575b = new on4();
        lVar.f66577d = 689;
        lVar.f66576c = "/cgi-bin/micromsg-bin/oppatternlock";
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        f fVar = oVarA.f66620a.f66594a;
        o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.OpPatternLockRequest");
        nn4 nn4Var = (nn4) fVar;
        nn4Var.f405830d = i16;
        if (!x8.K0(str)) {
            nh5 nh5Var = new nh5();
            o.d(str);
            byte[] bytes = str.getBytes(c.f393260a);
            o.f(bytes, "getBytes(...)");
            nh5Var.d(bytes);
            nn4Var.f405831e = nh5Var;
        }
        if (!x8.K0(str2)) {
            nh5 nh5Var2 = new nh5();
            o.d(str2);
            byte[] bytes2 = str2.getBytes(c.f393260a);
            o.f(bytes2, "getBytes(...)");
            nh5Var2.d(bytes2);
            nn4Var.f405832f = nh5Var2;
        }
        c3.d(oVarA, new h3() { // from class: com.tencent.kinda.framework.app.KindaWalletLockService.callPatternLockOpImpl.1
            @Override // com.tencent.mm.modelbase.h3
            public final int callback(int i17, int i18, String str3, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
                String str4 = String.format("Scene opPatternLock, errType:%d, errCode:%d, errMsg:%s", Arrays.copyOf(new Object[]{Integer.valueOf(i17), Integer.valueOf(i18), str3}, 3));
                o.f(str4, "format(...)");
                m2.j(KindaWalletLockService.TAG, str4, null);
                if (i17 == 0 && i18 == 0) {
                    f fVar2 = oVar.f66621b.f66604a;
                    o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.OpPatternLockResponse");
                    yg4.i.j(((on4) fVar2).f406688d);
                }
                if (voidITransmitKvDataCallback != null) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("cmd", i16);
                    if (i17 == 0 && i18 == 0) {
                        iTransmitKvDataCreate.putInt("retCode", 0);
                    } else {
                        iTransmitKvDataCreate.putInt("retCode", 1);
                    }
                    iTransmitKvDataCreate.putString("errMsg", str3);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                }
                return 0;
            }
        }, false);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void callPatternLockRegisterImpl(String str, String str2, final VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        l lVar = new l();
        lVar.f66574a = new lb5();
        lVar.f66575b = new mb5();
        lVar.f66577d = e.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/micromsg-bin/registernewpatternlock";
        lVar.f66588o = 2;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        f fVar = oVarA.f66620a.f66594a;
        o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.RegisterNewPatternLockRequest");
        lb5 lb5Var = (lb5) fVar;
        nh5 nh5Var = new nh5();
        o.d(str2);
        Charset charset = c.f393260a;
        byte[] bytes = str2.getBytes(charset);
        o.f(bytes, "getBytes(...)");
        nh5Var.d(bytes);
        lb5Var.f403931d = nh5Var;
        nh5 nh5Var2 = new nh5();
        o.d(str);
        byte[] bytes2 = str.getBytes(charset);
        o.f(bytes2, "getBytes(...)");
        nh5Var2.d(bytes2);
        lb5Var.f403932e = nh5Var2;
        c3.d(oVarA, new h3() { // from class: com.tencent.kinda.framework.app.KindaWalletLockService.callPatternLockRegisterImpl.1
            @Override // com.tencent.mm.modelbase.h3
            public final int callback(int i16, int i17, String str3, com.tencent.mm.modelbase.o oVar, n1 n1Var) {
                String str4 = String.format("Scene RegisterPatternLock, errType:%d, errCode:%d, errMsg:%s", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17), str3}, 3));
                o.f(str4, "format(...)");
                m2.j(KindaWalletLockService.TAG, str4, null);
                if (i16 == 0 && i17 == 0) {
                    f fVar2 = oVar.f66621b.f66604a;
                    o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.RegisterNewPatternLockResponse");
                    yg4.i.j(((mb5) fVar2).f404827d);
                }
                if (voidITransmitKvDataCallback != null) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    if (i16 == 0 && i17 == 0) {
                        iTransmitKvDataCreate.putInt("retCode", 0);
                    } else {
                        iTransmitKvDataCreate.putInt("retCode", 1);
                    }
                    iTransmitKvDataCreate.putString("errMsg", str3);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                }
                return 0;
            }
        }, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.kinda.gen.KWalletLockService
    public void checkIfPatternLockVerifyLocalImpl(VoidITransmitKvDataCallback callback) {
        nh5 nh5Var;
        o.g(callback, "callback");
        this.patternLocalKindaCallback = callback;
        k kVar = (k) n0.c(k.class);
        h hVar = this.patternLocalResultCallback;
        ((sg4.i) kVar).getClass();
        xt4 xt4VarC = yg4.i.c();
        wt4 wt4VarB = yg4.i.b();
        boolean zJ = yg4.j.j(xt4VarC);
        boolean zI = yg4.j.i(wt4VarB);
        boolean z16 = (!zI || (zJ && wt4VarB.f413717e < xt4VarC.f414633d)) ? 1 : 0;
        int i16 = !z16;
        m2.j("MicroMsg.PluginWalletLock", "isinfoValid :%s, isBuffValid :%s, verifyByServer :%s", Boolean.valueOf(zJ), Boolean.valueOf(zI), Boolean.valueOf(z16));
        if (wt4VarB == null || (nh5Var = wt4VarB.f413718f) == null) {
            hVar.onCheck(i16, "");
        } else {
            hVar.onCheck(i16, new String(nh5Var.f405660f.f181696a, StandardCharsets.UTF_8));
        }
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public long getPatternLockBlockTimeInterval() throws IOException {
        yg4.l lVarA = yg4.i.a();
        if (lVarA.f436641a <= 0) {
            return 0L;
        }
        yg4.j.b(lVarA);
        return lVarA.f436642b / 1000;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public int getPatternLockVerifyErrorCount() {
        int iD;
        if (!yg4.j.e() || (iD = yg4.i.d()) == -1) {
            return 0;
        }
        return iD;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isAndroidDeviceUsingFaceID() {
        if ((g0.c() && a.n(a3.f181960a)) && a.p(a3.f181960a)) {
            m2.j(TAG, "user has finger print", null);
            return false;
        }
        if (isWalletLockSupportFaceId()) {
            return a.m(a3.f181960a, 2);
        }
        m2.j(TAG, "faceid return false", null);
        return false;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isDeviceEnrolledBioData() {
        boolean zP = a.p(a3.f181960a);
        return (zP || !isAndroidDeviceUsingFaceID()) ? zP : a.o(a3.f181960a, 2);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isDeviceSupportUseTouchLock() {
        boolean z16 = g0.c() && a.n(a3.f181960a);
        return !z16 ? isAndroidDeviceUsingFaceID() : z16;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isPatternLockBlock() {
        return yg4.j.f();
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isPatternLockOpenLocal() {
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        if (com.tencent.mm.plugin.walletlock.model.l.instance.h() == 1) {
            m2.j(TAG, "pattern lock open", null);
            return true;
        }
        m2.j(TAG, "pattern lock not open", null);
        return false;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isTouchLockOpenLocal() {
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        if (com.tencent.mm.plugin.walletlock.model.l.instance.h() == 2) {
            m2.j(TAG, "touch lock open", null);
            return true;
        }
        m2.j(TAG, "touch lock not open", null);
        return false;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public boolean isiOSDeviceUsingFaceID() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void prepareAndroidTouchLockAuthImpl(String pwd, boolean z16, VoidITransmitKvDataCallback callback) {
        o.g(pwd, "pwd");
        o.g(callback, "callback");
        m2.j(TAG, "prepare touch lock", null);
        this.prepareKindaCallback = callback;
        k kVar = (k) n0.c(k.class);
        boolean zIsAndroidDeviceUsingFaceID = isAndroidDeviceUsingFaceID();
        i iVar = this.prepareResultCallback;
        sg4.i iVar2 = (sg4.i) kVar;
        if (iVar2.f356068e == null) {
            iVar2.f356068e = new wg4.f();
        }
        m2.j("MicroMsg.PluginWalletLock", "do touchlock prepare, isOffline :%s, isfaceId : %s", Boolean.valueOf(z16), Boolean.valueOf(zIsAndroidDeviceUsingFaceID));
        iVar2.f356072i = false;
        m.c().b();
        Bundle bundle = new Bundle();
        bundle.putString("key_pay_passwd", pwd);
        bundle.putBoolean("key_fp_lock_offline_mode", z16);
        ((wg4.f) iVar2.f356068e).a(a3.f181960a, new sg4.e(iVar2, iVar, zIsAndroidDeviceUsingFaceID), bundle);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void releaseTouchLockService() {
        m2.j(TAG, "release touch lock", null);
        sg4.i iVar = (sg4.i) ((k) n0.c(k.class));
        m2.j("MicroMsg.PluginWalletLock", "releaseTouchLockAuth isCancelled: %b", Boolean.valueOf(iVar.f356072i));
        if (iVar.f356072i) {
            return;
        }
        iVar.f356072i = true;
        n nVar = iVar.f356069f;
        if (nVar != null) {
            m2.j("MicroMsg.SoterFingerprintAuthManager", "release fingerprint auth", null);
            q qVar = nVar.f391932a;
            if (qVar != null) {
                ((e14.m) qVar).a();
            }
        }
        wg4.h hVar = iVar.f356068e;
        if (hVar != null) {
            wg4.f fVar = (wg4.f) hVar;
            fVar.f391915d = null;
            fVar.f391916e = null;
            fVar.f391919h = true;
            j1.d().s(1967, fVar);
            j1.d().s(1548, fVar);
        }
        m.c().b();
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setPatternLockBlock() {
        yg4.i.h(SystemClock.elapsedRealtime(), 0L);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setPatternLockOpen(ITransmitKvData iTransmitKvData) {
        m2.j(TAG, "setPatternLockOpen", null);
        if (o.b(iTransmitKvData != null ? Boolean.valueOf(iTransmitKvData.getBool("is_modify")) : null, Boolean.TRUE)) {
            yg4.i.f436637a = -1L;
        }
        if (iTransmitKvData != null && iTransmitKvData.getBool("patternlock_hasbuffer")) {
            wt4 wt4Var = new wt4();
            wt4Var.f413716d = iTransmitKvData.getInt("patternlock_uin");
            wt4Var.f413717e = iTransmitKvData.getInt("patternlock_version");
            wt4Var.f413719g = iTransmitKvData.getInt("patternlock_status");
            String string = iTransmitKvData.getString("patternlock_hash");
            if (!x8.K0(string)) {
                o.d(string);
                byte[] bytes = string.getBytes(c.f393260a);
                o.f(bytes, "getBytes(...)");
                wt4Var.f413718f = yy0.j1.a(bytes);
            }
            String string2 = iTransmitKvData.getString("patternlock_sign");
            if (!x8.K0(string2)) {
                o.d(string2);
                byte[] bytes2 = string2.getBytes(c.f393260a);
                o.f(bytes2, "getBytes(...)");
                wt4Var.f413720h = yy0.j1.a(bytes2);
            }
            m2.j(TAG, "update patternlock buff", null);
            yg4.i.j(wt4Var);
        }
        ((sg4.i) ((k) n0.c(k.class))).aa().k(1);
        p90.j jVar = (p90.j) n0.c(p90.j.class);
        String strS = w1.s();
        ((o90.e) jVar).getClass();
        h1.N(strS, 9, "PatternLockUpdate", "");
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setPatternLockVerifyErrorCount(int i16) {
        yg4.i.i(SystemClock.elapsedRealtime(), 0L);
        r2 r2VarD = j1.u().d();
        if (r2VarD != null) {
            r2VarD.w(339972, Integer.valueOf(i16));
            r2VarD.i(true);
        }
        yg4.i.f436637a = -1L;
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setTouchLockClose(ITransmitKvData iTransmitKvData) {
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setTouchLockOpen(ITransmitKvData iTransmitKvData) {
        m2.j(TAG, "setTouchLockOpen", null);
        String string = iTransmitKvData != null ? iTransmitKvData.getString("auth_fid") : null;
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        m2.j("MicroMsg.PluginWalletLock", "set touch lock open, fid is %s", string);
        wg4.a.b();
        wg4.a.a(string);
        wg4.a.f391910a = -1L;
        com.tencent.mm.plugin.walletlock.model.l.instance.l(true);
        com.tencent.mm.plugin.walletlock.model.n.INSTANCE.i();
        ((sg4.i) ((k) n0.c(k.class))).aa().k(2);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void setWalletlockClose() {
        m2.j(TAG, "setWalletlockClose", null);
        ((sg4.i) ((k) n0.c(k.class))).aa().k(0);
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        m2.j("MicroMsg.PluginWalletLock", "close walletlock , remove verify time , remove authkey", null);
        com.tencent.mm.plugin.walletlock.model.l.instance.c(true);
        yg4.i.f436637a = -1L;
        wg4.a.f391910a = -1L;
        b.f(3);
    }

    @Override // com.tencent.kinda.gen.KWalletLockService
    public void showTouchLockAuthViewImpl(VoidITransmitKvDataCallback callback) {
        o.g(callback, "callback");
        m2.j(TAG, "show touch lock auth", null);
        this.authenKindaCallback = callback;
        k kVar = (k) n0.c(k.class);
        boolean zIsAndroidDeviceUsingFaceID = isAndroidDeviceUsingFaceID();
        sg4.i iVar = (sg4.i) kVar;
        iVar.f356071h = this.touchLockAuthCallback;
        iVar.f356074n = zIsAndroidDeviceUsingFaceID;
        m2.j("MicroMsg.PluginWalletLock", "show touchlock auth, isfaceId: %s", Boolean.valueOf(zIsAndroidDeviceUsingFaceID));
        if (zIsAndroidDeviceUsingFaceID) {
            m2.j("MicroMsg.PluginWalletLock", "requestFaceIdAuth", null);
            d2.IML.f205292d = com.tencent.mm.plugin.walletlock.model.l.instance.f171337d;
            e1 e1Var = (e1) n0.c(e1.class);
            Bundle bundle = new Bundle();
            bundle.putInt("face_auth_scene", 2);
            ((cc.q) ((dc.n) n0.c(dc.n.class))).getClass();
            ComponentActivity componentActivity = (ComponentActivity) KindaContext.getTopActivity();
            g gVar = new g(iVar);
            ((j2) e1Var).getClass();
            WalletFaceIdDialog walletFaceIdDialog = new WalletFaceIdDialog(componentActivity, gVar, bundle);
            walletFaceIdDialog.setCancelable(false);
            componentActivity.getLifecycle().a(walletFaceIdDialog);
            walletFaceIdDialog.show();
            return;
        }
        if (iVar.f356069f == null) {
            iVar.f356069f = new n();
        }
        if (iVar.f356070g == null) {
            iVar.f356070g = new sg4.h(iVar, iVar);
        }
        boolean z16 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_soter_adopt_to_android12_by_device, 0) == 1 || c1.f378898a.i(y.RepairerConfig_Pay_UseBiometricPrompt_Int, 0) == 1;
        m2.j("MicroMsg.PluginWalletLock", "use biometric prompt: %s", Boolean.valueOf(z16));
        if (!z16) {
            iVar.f356069f.a(iVar.f356070g);
            return;
        }
        z00.n nVar = new z00.n();
        nVar.f440921a = a3.f181960a.getString(R.string.ko8);
        nVar.f440923c = a3.f181960a.getString(R.string.f46319sg);
        iVar.f356069f.b(iVar.f356070g, nVar);
    }
}
