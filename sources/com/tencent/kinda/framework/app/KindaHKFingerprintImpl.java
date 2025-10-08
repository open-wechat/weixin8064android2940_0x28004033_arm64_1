package com.tencent.kinda.framework.app;

import android.app.ProgressDialog;
import android.os.Handler;
import android.os.Message;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.BioType;
import com.tencent.kinda.gen.FingerType;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KHKFingerPrintService;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KRect;
import com.tencent.kinda.gen.KSize;
import com.tencent.kinda.gen.VoidBinaryI32Callback;
import com.tencent.kinda.gen.VoidBoolCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.kinda.gen.VoidStringStringStringCallback;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.d4;
import com.tencent.mm.ui.widget.dialog.g0;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import f14.i;
import g14.m;
import g14.o;
import g70.f;
import gd5.h;
import h70.j;
import i14.c0;
import i14.d0;
import java.lang.ref.WeakReference;
import nd5.a;
import nd5.b;
import nd5.c;
import org.json.JSONException;
import org.json.JSONObject;
import pp4.b0;
import pp4.u;
import qd5.n;

/* loaded from: classes15.dex */
public class KindaHKFingerprintImpl implements KHKFingerPrintService {
    public static HKSoterMpAuthenHandler ACTION_HANDLER = null;
    private static final String TAG = "MicroMsg.KindaHKFingerprintImpl";
    private static FingerType cacheFingerType;
    private static KRect cacheRect;
    private static boolean cacheValid;
    private static g0 mAuthenDialog;
    private static FingerprintInsets vivoFingerHelper;
    private BioAuthCallback authCallback;
    private VoidCallback cancelCallback;
    private String challengeString;
    private VoidCallback changePwdCallback;
    private VoidCallback failCallback;
    private String reasonString;
    private VoidStringStringStringCallback succCallback;
    private o mController = null;
    private ProgressDialog mProgressDialog = null;
    private boolean hasHandleCallback = false;

    /* loaded from: classes10.dex */
    public interface BioAuthCallback {
        void onResult(JSONObject jSONObject);
    }

    public static class HKSoterMpAuthenHandler extends Handler {
        private WeakReference<KindaHKFingerprintImpl> mUi;
        private boolean showProgress;

        public /* synthetic */ HKSoterMpAuthenHandler(KindaHKFingerprintImpl kindaHKFingerprintImpl, boolean z16, AnonymousClass1 anonymousClass1) {
            this(kindaHKFingerprintImpl, z16);
        }

        public /* synthetic */ void lambda$handleMessage$0(int i16, String[] strArr, int[] iArr) {
            this.mUi.get().handleOnRequestPermissionsResult(i16, strArr, iArr);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws JSONException {
            super.handleMessage(message);
            switch (message.what) {
                case 0:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: inform ok", null);
                    d0 d0Var = (d0) message.obj;
                    WeakReference<KindaHKFingerprintImpl> weakReference = this.mUi;
                    if (weakReference == null || weakReference.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    } else {
                        this.mUi.get().informOk(d0Var);
                        return;
                    }
                case 1:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: inform cancel", null);
                    d0 d0Var2 = (d0) message.obj;
                    WeakReference<KindaHKFingerprintImpl> weakReference2 = this.mUi;
                    if (weakReference2 == null || weakReference2.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    } else {
                        this.mUi.get().informCancel(d0Var2);
                        return;
                    }
                case 2:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: inform fail", null);
                    d0 d0Var3 = (d0) message.obj;
                    WeakReference<KindaHKFingerprintImpl> weakReference3 = this.mUi;
                    if (weakReference3 == null || weakReference3.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    } else {
                        this.mUi.get().informFail(d0Var3);
                        return;
                    }
                case 3:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: request permission", null);
                    WeakReference<KindaHKFingerprintImpl> weakReference4 = this.mUi;
                    if (weakReference4 == null || weakReference4.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    }
                    String[] stringArray = message.getData().getStringArray("permissions");
                    int i16 = message.getData().getInt("request_code");
                    if (stringArray == null || stringArray.length <= 1) {
                        m2.e(KindaHKFingerprintImpl.TAG, "hy: permission null", null);
                        return;
                    }
                    ((f) ((j) n0.c(j.class))).getClass();
                    u.j(KindaContext.getTopOrUIPageFragmentActivity(), i16, new b0() { // from class: com.tencent.kinda.framework.app.KindaHKFingerprintImpl$HKSoterMpAuthenHandler$$a
                        @Override // pp4.b0
                        public final void onRequestPermissionsResult(int i17, String[] strArr, int[] iArr) {
                            this.f27483a.lambda$handleMessage$0(i17, strArr, iArr);
                        }
                    }, new String[]{"android.permission.USE_FINGERPRINT"}, null, null);
                    return;
                case 4:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: show progress", null);
                    if (this.showProgress) {
                        WeakReference<KindaHKFingerprintImpl> weakReference5 = this.mUi;
                        if (weakReference5 == null || weakReference5.get() == null) {
                            m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                            return;
                        } else {
                            this.mUi.get().showProgress();
                            return;
                        }
                    }
                    return;
                case 5:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: dismiss progress", null);
                    WeakReference<KindaHKFingerprintImpl> weakReference6 = this.mUi;
                    if (weakReference6 == null || weakReference6.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    } else {
                        this.mUi.get().dismissProgress();
                        return;
                    }
                case 6:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: show dialog", null);
                    WeakReference<KindaHKFingerprintImpl> weakReference7 = this.mUi;
                    if (weakReference7 == null || weakReference7.get() == null) {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        return;
                    } else {
                        g0 unused = KindaHKFingerprintImpl.mAuthenDialog = (g0) message.obj;
                        return;
                    }
                case 7:
                    m2.j(KindaHKFingerprintImpl.TAG, "hy: inform retry", null);
                    WeakReference<KindaHKFingerprintImpl> weakReference8 = this.mUi;
                    if (weakReference8 != null && weakReference8.get() != null) {
                        this.mUi.get().informRetry((d0) message.obj);
                        break;
                    } else {
                        m2.s(KindaHKFingerprintImpl.TAG, "hy: ui cleared", null);
                        break;
                    }
                    break;
            }
            m2.e(KindaHKFingerprintImpl.TAG, "hy: unidentified msg: %d", Integer.valueOf(message.what));
        }

        private HKSoterMpAuthenHandler(KindaHKFingerprintImpl kindaHKFingerprintImpl, boolean z16) {
            this.showProgress = false;
            this.mUi = null;
            this.mUi = new WeakReference<>(kindaHKFingerprintImpl);
            this.showProgress = z16;
        }
    }

    public void dismissProgress() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.mProgressDialog.dismiss();
    }

    public void handleOnRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        o oVar = this.mController;
        if (oVar != null) {
            oVar.f(i16, strArr, iArr);
        }
    }

    public void informCancel(d0 d0Var) {
        m2.j(TAG, "inform cancel", null);
        if (this.hasHandleCallback) {
            m2.j(TAG, "inform cancel has handled callbacl ignore", null);
            return;
        }
        this.hasHandleCallback = true;
        BioAuthCallback bioAuthCallback = this.authCallback;
        if (bioAuthCallback == null) {
            this.cancelCallback.call();
            return;
        }
        try {
            bioAuthCallback.onResult(new JSONObject().put("operationStatus", OperationStatus.CANCELED.name()));
        } catch (JSONException unused) {
            m2.e(TAG, "JSON error", null);
        }
    }

    public void informFail(d0 d0Var) {
        m2.j(TAG, "inform fail", null);
        if (this.hasHandleCallback) {
            m2.j(TAG, "inform fail has handled callbacl ignore", null);
            return;
        }
        this.hasHandleCallback = true;
        BioAuthCallback bioAuthCallback = this.authCallback;
        if (bioAuthCallback == null) {
            this.failCallback.call();
        } else {
            if (d0Var.f266248f) {
                m2.j(TAG, "auth cancelled, do not callback", null);
                return;
            }
            try {
                bioAuthCallback.onResult(new JSONObject().put("operationStatus", OperationStatus.FAILURE.name()));
            } catch (JSONException unused) {
                m2.e(TAG, "JSON error", null);
            }
        }
    }

    public void informOk(d0 d0Var) throws JSONException {
        m2.j(TAG, "inform ok", null);
        if (this.hasHandleCallback) {
            m2.j(TAG, "inform ok has handled callbacl ignore", null);
            return;
        }
        this.hasHandleCallback = true;
        String str = d0Var.f266246d;
        String str2 = d0Var.f266247e;
        if (this.authCallback == null) {
            this.succCallback.call(str, str2, "");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("json", str);
            jSONObject.put("signature", str2);
            this.authCallback.onResult(new JSONObject().put("operationStatus", OperationStatus.SUCCESS.name()).put("authInfo", jSONObject));
        } catch (JSONException unused) {
            m2.e(TAG, "JSON error", null);
        }
    }

    public void informRetry(d0 d0Var) throws JSONException {
        m2.j(TAG, "inform retry", null);
        if (this.authCallback != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("errCode", d0Var.f266243a);
                this.authCallback.onResult(new JSONObject().put("operationStatus", OperationStatus.RETRY.name()).put("authInfo", jSONObject));
            } catch (JSONException unused) {
                m2.e(TAG, "JSON error", null);
            }
        }
    }

    private void prepareData(c0 c0Var, d0 d0Var) {
        try {
            boolean z16 = x8.f182599a;
            c0Var.f266236a = Byte.parseByte("01", 16);
            c0Var.f266237b = this.challengeString;
            c0Var.f266238c = this.reasonString;
            if (!i14.g0.c()) {
                m2.e(TAG, "hy: not support soter", null);
                d0Var.f266243a = CodecError.FLUSH_CODECEXCEPTION;
                d0Var.f266244b = "not support soter";
                return;
            }
            if (c0Var.f266236a <= 0) {
                m2.e(TAG, "hy: param error: request mode illegal", null);
                d0Var.f266243a = 90003;
                d0Var.f266244b = "resp model error";
                return;
            }
            if (x8.K0(c0Var.f266237b)) {
                m2.e(TAG, "hy: param error: challenge null", null);
                d0Var.f266243a = 90004;
                d0Var.f266244b = "challenge is null";
            } else if (c0Var.f266237b.length() >= 512) {
                m2.e(TAG, "hy: param error: challenge too long", null);
                d0Var.f266243a = 90004;
                d0Var.f266244b = "challenge is too long. 512 chars at most";
            } else if (x8.K0(c0Var.f266238c)) {
                c0Var.f266238c = KindaContext.get().getString(R.string.jie);
            } else if (c0Var.f266238c.length() > 42) {
                m2.e(TAG, "hy: param error: content too long. use default", null);
                c0Var.f266238c = KindaContext.get().getString(R.string.jie);
            }
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            d0Var.f266243a = 90003;
            d0Var.f266244b = "authen mode is illegal: number format error. found: 0X01";
        }
    }

    public void showProgress() {
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog == null || !progressDialog.isShowing()) {
            d4 d4VarB = d4.b(KindaContext.get(), KindaContext.get().getString(R.string.jid), false, null);
            this.mProgressDialog = d4VarB;
            d4VarB.show();
        }
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public void authenticateImpl(String str, String str2, ITransmitKvData iTransmitKvData, VoidBinaryI32Callback voidBinaryI32Callback, VoidCallback voidCallback, VoidBoolCallback voidBoolCallback, VoidStringCallback voidStringCallback) {
    }

    public void cancelBioAuth() {
        o oVar = this.mController;
        if (oVar == null) {
            m2.e(TAG, "cancel bio auth request error, mController not init", null);
            return;
        }
        m mVar = (m) oVar;
        c cVar = mVar.f235126k;
        if (cVar == null) {
            m2.e("MicroMsg.SoterControllerFingerprint", "cancel bioAuth request error, mFingerprintCanceller is null", null);
            return;
        }
        mVar.f235138e = true;
        h.e("Soter.SoterFingerprintCanceller", "soter: publishing cancellation. should publish: %b", Boolean.TRUE);
        if (cVar.f310509a.isCanceled()) {
            h.c("Soter.SoterFingerprintCanceller", "soter: cancellation signal already expired.", new Object[0]);
            return;
        }
        n.a().c(new a(cVar));
        n nVarA = n.a();
        nVarA.f335767b.postDelayed(new b(cVar), 350L);
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public KRect getFingerPosition() {
        return new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public FingerType getFingerType() {
        return FingerType.NONE;
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public void releaseService() {
        o oVar = this.mController;
        if (oVar != null) {
            oVar.getClass();
        }
        ProgressDialog progressDialog = this.mProgressDialog;
        if (progressDialog != null && progressDialog.isShowing()) {
            m2.j(TAG, "releaseService mProgressDialog dismiss!", null);
            this.mProgressDialog.dismiss();
        }
        g0 g0Var = mAuthenDialog;
        if (g0Var == null || !g0Var.isShowing()) {
            return;
        }
        m2.j(TAG, "releaseService mAuthenDialog dismiss!", null);
        mAuthenDialog.dismiss();
    }

    public void showBioAuthModalImpl(String str, String str2, BioAuthCallback bioAuthCallback) {
        if (KindaContext.get() == null) {
            m2.j(TAG, "context is null, invalid", null);
            return;
        }
        if (KindaContext.getTopOrUIPageFragmentActivity() == null) {
            m2.j(TAG, "kinda getTopOrUIPageFragmentActivity is null, invalid", null);
            return;
        }
        this.hasHandleCallback = false;
        ACTION_HANDLER = new HKSoterMpAuthenHandler(false);
        this.reasonString = str;
        this.challengeString = str2;
        this.authCallback = bioAuthCallback;
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        prepareData(c0Var, d0Var);
        Boolean bool = Boolean.TRUE;
        c0Var.f266239d = bool;
        c0Var.f266240e = bool;
        if (d0Var.f266243a != 0) {
            informFail(d0Var);
            return;
        }
        o oVarA = g14.a.IML.a(KindaContext.getTopOrUIPageFragmentActivity(), c0Var, d0Var, ACTION_HANDLER);
        this.mController = oVarA;
        if (oVarA == null) {
            m2.e(TAG, "no corresponding authen mode", null);
            d0Var.f266243a = 90003;
            d0Var.f266244b = "no corresponding mode";
            informFail(d0Var);
            return;
        }
        ((u90.o) ((v90.j) n0.c(v90.j.class))).getClass();
        oVarA.f235140g = new i();
        o oVar = this.mController;
        ((u90.o) ((v90.j) n0.c(v90.j.class))).getClass();
        oVar.f235139f = new f14.h();
        o oVar2 = this.mController;
        oVar2.f235141h = 2;
        oVar2.e(null);
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public void showBioAuthViewImpl(String str, String str2, VoidStringStringStringCallback voidStringStringStringCallback, VoidCallback voidCallback, VoidCallback voidCallback2, VoidCallback voidCallback3) {
        if (KindaContext.get() == null) {
            m2.j(TAG, "context is null, invalid", null);
            return;
        }
        if (KindaContext.getTopOrUIPageFragmentActivity() == null) {
            m2.j(TAG, "kinda getTopOrUIPageFragmentActivity is null, invalid", null);
            return;
        }
        this.hasHandleCallback = false;
        ACTION_HANDLER = new HKSoterMpAuthenHandler(true);
        this.reasonString = str;
        this.challengeString = str2;
        this.succCallback = voidStringStringStringCallback;
        this.failCallback = voidCallback;
        this.cancelCallback = voidCallback2;
        this.changePwdCallback = voidCallback3;
        c0 c0Var = new c0();
        d0 d0Var = new d0();
        prepareData(c0Var, d0Var);
        if (d0Var.f266243a != 0) {
            informFail(d0Var);
            return;
        }
        o oVarA = g14.a.IML.a(KindaContext.getTopOrUIPageFragmentActivity(), c0Var, d0Var, ACTION_HANDLER);
        this.mController = oVarA;
        if (oVarA == null) {
            m2.e(TAG, "no corresponding authen mode", null);
            d0Var.f266243a = 90003;
            d0Var.f266244b = "no corresponding mode";
            informFail(d0Var);
            return;
        }
        ((u90.o) ((v90.j) n0.c(v90.j.class))).getClass();
        oVarA.f235140g = new i();
        o oVar = this.mController;
        ((u90.o) ((v90.j) n0.c(v90.j.class))).getClass();
        oVar.f235139f = new f14.h();
        o oVar2 = this.mController;
        oVar2.f235141h = 2;
        oVar2.e(null);
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public void showFaceIdAuthDialogImpl(String str, VoidBinaryI32Callback voidBinaryI32Callback, VoidCallback voidCallback, VoidCallback voidCallback2) {
    }

    @Override // com.tencent.kinda.gen.KHKFingerPrintService
    public BioType supportBioType() {
        return i14.g0.c() ? BioType.FINGERPRINT : BioType.NONE;
    }
}
