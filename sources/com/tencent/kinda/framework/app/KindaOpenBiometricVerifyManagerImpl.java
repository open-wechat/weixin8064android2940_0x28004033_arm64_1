package com.tencent.kinda.framework.app;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.KindaOpenBiometricVerifyManager;
import com.tencent.kinda.gen.SelectBioType;
import com.tencent.mm.autogen.events.WalletGetUserInfoEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import cq2.e1;
import cq2.j2;
import dl.k10;
import me4.f1;
import rf4.u1;

/* loaded from: classes10.dex */
public class KindaOpenBiometricVerifyManagerImpl implements KindaOpenBiometricVerifyManager {
    private static final String TAG = "KindaOpenBiometricVerifyManagerImpl";

    /* renamed from: com.tencent.kinda.framework.app.KindaOpenBiometricVerifyManagerImpl$1 */
    public class AnonymousClass1 implements Runnable {
        final /* synthetic */ Activity val$activity;

        public AnonymousClass1(Activity activity) {
            activity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((j2) ((e1) n0.c(e1.class))).da(activity);
        }
    }

    @Override // com.tencent.kinda.gen.KindaOpenBiometricVerifyManager
    public void openBiometricVerify(String str, boolean z16, SelectBioType selectBioType) {
        Context context = KindaContext.get();
        if (context == null) {
            m2.e(TAG, "Fail to start KindaOpenBiometricVerifyManagerImpl due to context is null!", null);
            return;
        }
        if (!(context instanceof Activity)) {
            m2.e(TAG, "Fail to start KindaOpenBiometricVerifyManagerImpl due to incompatible context(%s)", context.getClass().getName());
            return;
        }
        Activity activity = (Activity) context;
        activity.getIntent().putExtra("isFromKinda", true);
        activity.getIntent().putExtra("kindaPayPwd", str);
        if (z16) {
            activity.getIntent().putExtra("bSupportFaceAndTouch", true);
            if (selectBioType == SelectBioType.TOUCHID) {
                activity.getIntent().putExtra("selectBioType", 1);
            } else if (selectBioType == SelectBioType.FACEID) {
                activity.getIntent().putExtra("selectBioType", 2);
            }
        }
        Bundle extras = activity.getIntent().getExtras();
        if (extras == null) {
            m2.j(TAG, "The Extras data in current kinda Activity is null!", null);
        } else {
            m2.j(TAG, "The Extras data in current kinda Activity is " + extras.toString(), null);
        }
        r4.H("mmkv.wallet").putInt("MMKV_KEY_SOTER_OPEN_SCENE", 2);
        m2.j(TAG, "open bio pay, open scene is 2", null);
        u1 u1VarP = f1.aa().da().p();
        if (u1VarP != null && u1VarP.h()) {
            m2.j(TAG, "WalletSwitchConfig.isSupportTouchPay return that the user has opened fingerprint (biometric) payment in WeChat.", null);
            ((j2) ((e1) n0.c(e1.class))).da(activity);
            return;
        }
        m2.j(TAG, "WalletSwitchConfig.isSupportTouchPay return that the user has not opened fingerprint (biometric) payment in WeChat. Send a message to call the bind query.", null);
        WalletGetUserInfoEvent walletGetUserInfoEvent = new WalletGetUserInfoEvent();
        k10 k10Var = walletGetUserInfoEvent.f52299g;
        k10Var.f213374a = 1;
        k10Var.f213375b = true;
        k10Var.f213376c = true;
        walletGetUserInfoEvent.f52300h.f213458a = new Runnable() { // from class: com.tencent.kinda.framework.app.KindaOpenBiometricVerifyManagerImpl.1
            final /* synthetic */ Activity val$activity;

            public AnonymousClass1(Activity activity2) {
                activity = activity2;
            }

            @Override // java.lang.Runnable
            public void run() {
                ((j2) ((e1) n0.c(e1.class))).da(activity);
            }
        };
        walletGetUserInfoEvent.b(Looper.myLooper());
    }
}
