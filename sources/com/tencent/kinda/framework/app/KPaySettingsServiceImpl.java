package com.tencent.kinda.framework.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ResultReceiver;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KBioPayType;
import com.tencent.kinda.gen.KHbRefundWayType;
import com.tencent.kinda.gen.KPaySettingsService;
import com.tencent.kinda.gen.KTransferDelayType;
import com.tencent.kinda.gen.KXMLPayRedDot;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.CloseFingerPrintEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.wallet.pwd.ui.WalletBiometricPaySettingsUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.a;
import com.tencent.mm.wallet_core.g;
import com.tencent.mm.wallet_core.ui.b2;
import com.tencent.mm.wallet_core.ui.r1;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import java.util.ArrayList;
import java.util.Collections;
import jf4.e0;
import lv0.b0;
import org.json.JSONException;
import org.json.JSONObject;
import r53.i3;
import rg0.j1;
import s53.h0;
import tw4.e1;
import wq4.pd4;
import wq4.qd4;

/* loaded from: classes10.dex */
public class KPaySettingsServiceImpl implements KPaySettingsService {
    private static final String TAG = "MicroMsg.KPaySettingsServiceImpl";
    private byte _hellAccFlag_;
    private g bioPayProcessCallback = null;

    /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$1 */
    public class AnonymousClass1 extends ResultReceiver {
        final /* synthetic */ VoidCallback val$shouldUpdateCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Handler handler, VoidCallback voidCallback) {
            super(handler);
            voidCallback = voidCallback;
        }

        @Override // android.os.ResultReceiver
        public void onReceiveResult(int i16, Bundle bundle) {
            voidCallback.call();
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$2 */
    public class AnonymousClass2 implements g {
        final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

        public AnonymousClass2(VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
            voidITransmitKvDataCallback = voidITransmitKvDataCallback;
        }

        @Override // com.tencent.mm.wallet_core.g
        public Intent onProcessEnd(int i16, Bundle bundle) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            if ((bundle != null ? bundle.getInt("key_process_err_code", -1) : -1) == 0) {
                iTransmitKvDataCreate.putBool("result", true);
                String string = bundle.getString("token");
                if (!x8.K0(string)) {
                    iTransmitKvDataCreate.putString("token", string);
                }
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            } else {
                iTransmitKvDataCreate.putBool("result", false);
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            }
            KPaySettingsServiceImpl.this.bioPayProcessCallback = null;
            return null;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$3 */
    public class AnonymousClass3 implements DialogInterface.OnClickListener {
        final /* synthetic */ int val$biometricType;
        final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

        /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$3$1 */
        public class AnonymousClass1 implements Runnable {
            final /* synthetic */ CloseFingerPrintEvent val$closeFingerPrintEvent;
            final /* synthetic */ Dialog val$progressDialog;

            public AnonymousClass1(CloseFingerPrintEvent closeFingerPrintEvent, Dialog dialog) {
                closeFingerPrintEvent = closeFingerPrintEvent;
                dialog = dialog;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (closeFingerPrintEvent.f51414h == null) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putBool("result", false);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                    return;
                }
                Dialog dialog = dialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
                m2.j(KPaySettingsServiceImpl.TAG, "close event result: %s", Integer.valueOf(closeFingerPrintEvent.f51414h.f212901a));
                ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                if (closeFingerPrintEvent.f51414h.f212901a == 0) {
                    j1.n().f345592b.g(new e0(null, 19));
                    iTransmitKvDataCreate2.putBool("result", true);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                    return;
                }
                Context context = KindaContext.get();
                String string = context.getString(R.string.f_h);
                if (i == 2) {
                    string = context.getString(R.string.kud);
                }
                e1.E(context, string, "", true);
                iTransmitKvDataCreate2.putBool("result", false);
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
            }
        }

        public AnonymousClass3(int i16, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
            i = i16;
            voidITransmitKvDataCallback = voidITransmitKvDataCallback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            Dialog dialogE = b2.e(KindaContext.get(), false, false, null);
            CloseFingerPrintEvent closeFingerPrintEvent = new CloseFingerPrintEvent();
            closeFingerPrintEvent.f51413g.f212782a = i;
            closeFingerPrintEvent.f181874d = new Runnable() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.3.1
                final /* synthetic */ CloseFingerPrintEvent val$closeFingerPrintEvent;
                final /* synthetic */ Dialog val$progressDialog;

                public AnonymousClass1(CloseFingerPrintEvent closeFingerPrintEvent2, Dialog dialogE2) {
                    closeFingerPrintEvent = closeFingerPrintEvent2;
                    dialog = dialogE2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (closeFingerPrintEvent.f51414h == null) {
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBool("result", false);
                        voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                        return;
                    }
                    Dialog dialog = dialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    m2.j(KPaySettingsServiceImpl.TAG, "close event result: %s", Integer.valueOf(closeFingerPrintEvent.f51414h.f212901a));
                    ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                    if (closeFingerPrintEvent.f51414h.f212901a == 0) {
                        j1.n().f345592b.g(new e0(null, 19));
                        iTransmitKvDataCreate2.putBool("result", true);
                        voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                        return;
                    }
                    Context context = KindaContext.get();
                    String string = context.getString(R.string.f_h);
                    if (i == 2) {
                        string = context.getString(R.string.kud);
                    }
                    e1.E(context, string, "", true);
                    iTransmitKvDataCreate2.putBool("result", false);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                }
            };
            closeFingerPrintEvent2.b(KindaContext.get().getMainLooper());
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$4 */
    public class AnonymousClass4 implements DialogInterface.OnClickListener {
        final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

        public AnonymousClass4(VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
            voidITransmitKvDataCallback = voidITransmitKvDataCallback;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBool("result", false);
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$5 */
    public class AnonymousClass5 implements DialogInterface.OnClickListener {
        public AnonymousClass5() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i16) {
        }
    }

    private void closeBioPay(int i16, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        Context context = KindaContext.get();
        KindaContext.getTopOrUIPageFragmentActivity();
        String string = context.getString(R.string.f_g);
        if (i16 == 2) {
            string = context.getString(R.string.c8s);
        }
        e1.J(context, false, string, "", context.getString(R.string.lda), context.getString(R.string.sg), new DialogInterface.OnClickListener() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.3
            final /* synthetic */ int val$biometricType;
            final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

            /* renamed from: com.tencent.kinda.framework.app.KPaySettingsServiceImpl$3$1 */
            public class AnonymousClass1 implements Runnable {
                final /* synthetic */ CloseFingerPrintEvent val$closeFingerPrintEvent;
                final /* synthetic */ Dialog val$progressDialog;

                public AnonymousClass1(CloseFingerPrintEvent closeFingerPrintEvent2, Dialog dialogE2) {
                    closeFingerPrintEvent = closeFingerPrintEvent2;
                    dialog = dialogE2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (closeFingerPrintEvent.f51414h == null) {
                        ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                        iTransmitKvDataCreate.putBool("result", false);
                        voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                        return;
                    }
                    Dialog dialog = dialog;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    m2.j(KPaySettingsServiceImpl.TAG, "close event result: %s", Integer.valueOf(closeFingerPrintEvent.f51414h.f212901a));
                    ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                    if (closeFingerPrintEvent.f51414h.f212901a == 0) {
                        j1.n().f345592b.g(new e0(null, 19));
                        iTransmitKvDataCreate2.putBool("result", true);
                        voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                        return;
                    }
                    Context context = KindaContext.get();
                    String string = context.getString(R.string.f_h);
                    if (i == 2) {
                        string = context.getString(R.string.kud);
                    }
                    e1.E(context, string, "", true);
                    iTransmitKvDataCreate2.putBool("result", false);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                }
            }

            public AnonymousClass3(int i162, VoidITransmitKvDataCallback voidITransmitKvDataCallback2) {
                i = i162;
                voidITransmitKvDataCallback = voidITransmitKvDataCallback2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                Dialog dialogE2 = b2.e(KindaContext.get(), false, false, null);
                CloseFingerPrintEvent closeFingerPrintEvent2 = new CloseFingerPrintEvent();
                closeFingerPrintEvent2.f51413g.f212782a = i;
                closeFingerPrintEvent2.f181874d = new Runnable() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.3.1
                    final /* synthetic */ CloseFingerPrintEvent val$closeFingerPrintEvent;
                    final /* synthetic */ Dialog val$progressDialog;

                    public AnonymousClass1(CloseFingerPrintEvent closeFingerPrintEvent22, Dialog dialogE22) {
                        closeFingerPrintEvent = closeFingerPrintEvent22;
                        dialog = dialogE22;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        if (closeFingerPrintEvent.f51414h == null) {
                            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                            iTransmitKvDataCreate.putBool("result", false);
                            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                            return;
                        }
                        Dialog dialog = dialog;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        m2.j(KPaySettingsServiceImpl.TAG, "close event result: %s", Integer.valueOf(closeFingerPrintEvent.f51414h.f212901a));
                        ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
                        if (closeFingerPrintEvent.f51414h.f212901a == 0) {
                            j1.n().f345592b.g(new e0(null, 19));
                            iTransmitKvDataCreate2.putBool("result", true);
                            voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                            return;
                        }
                        Context context2 = KindaContext.get();
                        String string2 = context2.getString(R.string.f_h);
                        if (i == 2) {
                            string2 = context2.getString(R.string.kud);
                        }
                        e1.E(context2, string2, "", true);
                        iTransmitKvDataCreate2.putBool("result", false);
                        voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
                    }
                };
                closeFingerPrintEvent22.b(KindaContext.get().getMainLooper());
            }
        }, new DialogInterface.OnClickListener() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.4
            final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

            public AnonymousClass4(VoidITransmitKvDataCallback voidITransmitKvDataCallback2) {
                voidITransmitKvDataCallback = voidITransmitKvDataCallback2;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                iTransmitKvDataCreate.putBool("result", false);
                voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            }
        });
    }

    private JSONObject getRedDotConfig() {
        j1.i();
        String str = (String) j1.u().d().m(y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, "");
        if (!x8.K0(str)) {
            try {
                return new JSONObject(str);
            } catch (JSONException e16) {
                m2.n(TAG, e16, "", new Object[0]);
            }
        }
        return null;
    }

    private String normalizedReddotId(String str) {
        return str + "_BOOLEAN_SYNC";
    }

    private void showEnrollBiometricGuideAlert(int i16) {
        m2.j(TAG, "show enroll biometric guide: %s", Integer.valueOf(i16));
        Context context = KindaContext.get();
        String string = context.getString(R.string.kur);
        if (i16 == 1) {
            string = context.getString(R.string.kut);
        }
        e1.x(context, string, "", context.getString(R.string.kuq), new DialogInterface.OnClickListener() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.5
            public AnonymousClass5() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i162) {
            }
        });
    }

    private void startOpenBioPayProcess(int i16, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        m2.j(TAG, "start open process: %s", Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        bundle.putInt("key_open_biometric_type", i16);
        if (iTransmitKvData != null) {
            String string = iTransmitKvData.getString("bus_info");
            if (!x8.K0(string)) {
                bundle.putString("bus_info", string);
            }
        }
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        AnonymousClass2 anonymousClass2 = new g() { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.2
            final /* synthetic */ VoidITransmitKvDataCallback val$resultCallback;

            public AnonymousClass2(VoidITransmitKvDataCallback voidITransmitKvDataCallback2) {
                voidITransmitKvDataCallback = voidITransmitKvDataCallback2;
            }

            @Override // com.tencent.mm.wallet_core.g
            public Intent onProcessEnd(int i162, Bundle bundle2) {
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                if ((bundle2 != null ? bundle2.getInt("key_process_err_code", -1) : -1) == 0) {
                    iTransmitKvDataCreate.putBool("result", true);
                    String string2 = bundle2.getString("token");
                    if (!x8.K0(string2)) {
                        iTransmitKvDataCreate.putString("token", string2);
                    }
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                } else {
                    iTransmitKvDataCreate.putBool("result", false);
                    voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
                }
                KPaySettingsServiceImpl.this.bioPayProcessCallback = null;
                return null;
            }
        };
        this.bioPayProcessCallback = anonymousClass2;
        a.k(topOrUIPageFragmentActivity, FingerprintManagerProxy.FINGERPRINT_SERVICE, "FingerprintAuth", bundle, anonymousClass2);
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void commitHbRefundWayTypeChange() {
        pd4 pd4Var = new pd4();
        j1.i();
        long jLongValue = ((Long) j1.u().d().m(y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, 0L)).longValue();
        if ((jLongValue & 1) != 0) {
            pd4Var.f407295d = 1L;
            pd4Var.f407296e = 2L;
        } else if ((jLongValue & 2) != 0) {
            pd4Var.f407295d = 2L;
            pd4Var.f407296e = 1L;
        }
        m2.j(TAG, "doSettingsOplog: extStatus: %s, set_bitmask: %s, clear_bitmask:%s", Long.toBinaryString(jLongValue), Long.toBinaryString(pd4Var.f407295d), Long.toBinaryString(pd4Var.f407296e));
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(218, pd4Var));
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void commitTransferDelayTypeChange() {
        j1.i();
        long jLongValue = ((Long) j1.u().d().l(147457, 0L)).longValue();
        int i16 = (16 & jLongValue) != 0 ? 1 : (jLongValue & 32) != 0 ? 2 : 0;
        qd4 qd4Var = new qd4();
        qd4Var.f408213d = i16;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(205, qd4Var));
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public KHbRefundWayType getHbRefundWayType() {
        j1.i();
        return x8.B0(((Long) j1.u().d().m(y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC, 0L)).longValue() & 3, 2L) ? KHbRefundWayType.ORIGIN : KHbRefundWayType.LQ;
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public boolean getReddotStatus(String str) {
        j1.i();
        return ((Boolean) j1.u().d().p(normalizedReddotId(str), Boolean.FALSE)).booleanValue();
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public KTransferDelayType getTransferDelayType() {
        j1.i();
        long jLongValue = ((Long) j1.u().d().l(147457, 0L)).longValue();
        return (16 & jLongValue) != 0 ? KTransferDelayType.DELAY2HOUR : (jLongValue & 32) != 0 ? KTransferDelayType.DELAY24HOUR : KTransferDelayType.NODELAY;
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public int getTransferPhoneGrantFlag() {
        j1.i();
        return ((Integer) j1.u().d().m(y2.USERINFO_MOBILE_REMITTANCE_SWITCH_GRANT_FLAG_INT_SYNC, 2)).intValue();
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public KXMLPayRedDot getUnexpiredXMLReddot(String str) {
        JSONObject redDotConfig = getRedDotConfig();
        if (redDotConfig == null) {
            return new KXMLPayRedDot("", 0L, "");
        }
        if (!(redDotConfig.optInt(str, 0) == 1)) {
            return new KXMLPayRedDot("", 0L, "");
        }
        long jOptLong = redDotConfig.optLong(String.format("%s_expiretime", str), 0L);
        if (jOptLong <= 0 || System.currentTimeMillis() <= jOptLong) {
            return new KXMLPayRedDot(str, jOptLong, redDotConfig.optString(String.format("%s_wording", str)));
        }
        m2.j(TAG, "Reddot expired: %s, expireTime=%d", str, Long.valueOf(jOptLong));
        return new KXMLPayRedDot("", 0L, "");
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void handlePushBioPaySettingPageImpl(VoidCallback voidCallback) {
        AnonymousClass1 anonymousClass1 = new ResultReceiver(new Handler(Looper.getMainLooper())) { // from class: com.tencent.kinda.framework.app.KPaySettingsServiceImpl.1
            final /* synthetic */ VoidCallback val$shouldUpdateCallback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(Handler handler, VoidCallback voidCallback2) {
                super(handler);
                voidCallback = voidCallback2;
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i16, Bundle bundle) {
                voidCallback.call();
            }
        };
        Context context = KindaContext.get();
        Intent intent = new Intent(context, (Class<?>) WalletBiometricPaySettingsUI.class);
        intent.putExtra("key_should_update_result_receiver", anonymousClass1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/kinda/framework/app/KPaySettingsServiceImpl", "handlePushBioPaySettingPageImpl", "(Lcom/tencent/kinda/gen/VoidCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/kinda/framework/app/KPaySettingsServiceImpl", "handlePushBioPaySettingPageImpl", "(Lcom/tencent/kinda/gen/VoidCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public boolean isBioPayTypeEnabled(KBioPayType kBioPayType) {
        fq2.a aVar = (fq2.a) j1.s(fq2.a.class);
        return kBioPayType == KBioPayType.FACEID ? ((cq2.a) aVar).b() : ((cq2.a) aVar).a();
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void logGeneralUserAction(int i16) {
        r1.s0(i16, 1);
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void markReddotConsumed(String str) {
        j1.i();
        j1.u().d().y(normalizedReddotId(str), Boolean.TRUE);
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void markXMLReddotConsumed(String str) {
        m2.j(TAG, "clear reddot: %s", str);
        JSONObject redDotConfig = getRedDotConfig();
        if (redDotConfig == null) {
            return;
        }
        redDotConfig.remove(str);
        redDotConfig.remove(String.format("%s_expiretime", str));
        redDotConfig.remove(String.format("%s_wording", str));
        j1.u().d().x(y2.USERINFO_WALLET_New_MALL_UI_ITEM_REDDOT_CONFIG_STRING_SYNC, redDotConfig.toString());
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void setBioPayTypeEnabledImpl(KBioPayType kBioPayType, boolean z16, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        r4.H("mmkv.wallet").putInt("MMKV_KEY_SOTER_OPEN_SCENE", 1);
        m2.j(TAG, "open bio pay, open scene is 1", null);
        if (kBioPayType == KBioPayType.FACEID) {
            if (!z16) {
                closeBioPay(2, voidITransmitKvDataCallback);
                return;
            }
            if (ze4.a.b()) {
                startOpenBioPayProcess(2, iTransmitKvData, voidITransmitKvDataCallback);
                return;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            iTransmitKvDataCreate.putBool("result", false);
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate);
            showEnrollBiometricGuideAlert(2);
            return;
        }
        if (kBioPayType == KBioPayType.TOUCHID) {
            if (!z16) {
                closeBioPay(1, voidITransmitKvDataCallback);
                return;
            }
            if (ze4.a.c()) {
                startOpenBioPayProcess(1, iTransmitKvData, voidITransmitKvDataCallback);
                return;
            }
            ITransmitKvData iTransmitKvDataCreate2 = ITransmitKvData.create();
            iTransmitKvDataCreate2.putBool("result", false);
            voidITransmitKvDataCallback.call(iTransmitKvDataCreate2);
            showEnrollBiometricGuideAlert(1);
        }
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void setHbRefundWayType(KHbRefundWayType kHbRefundWayType) {
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_EXT_PAY_SETTING_LONG_SYNC;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        if (kHbRefundWayType == KHbRefundWayType.LQ) {
            jLongValue = (jLongValue | 1) & (-3);
        } else if (kHbRefundWayType == KHbRefundWayType.ORIGIN) {
            jLongValue = (jLongValue & (-2)) | 2;
        }
        j1.i();
        j1.u().d().x(y2Var, Long.valueOf(jLongValue));
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void setTransferDelayType(KTransferDelayType kTransferDelayType) {
        long j16;
        long j17;
        j1.i();
        long jLongValue = ((Long) j1.u().d().l(147457, 0L)).longValue();
        if (kTransferDelayType == KTransferDelayType.NODELAY) {
            jLongValue = jLongValue & (-17) & (-33);
        } else {
            if (kTransferDelayType == KTransferDelayType.DELAY2HOUR) {
                j16 = jLongValue & (-33);
                j17 = 16;
            } else if (kTransferDelayType == KTransferDelayType.DELAY24HOUR) {
                j16 = jLongValue & (-17);
                j17 = 32;
            }
            jLongValue = j16 | j17;
        }
        j1.i();
        j1.u().d().w(147457, Long.valueOf(jLongValue));
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public void setTransferPhoneGrantFlag(int i16) {
        j1.u().d().x(y2.USERINFO_MOBILE_REMITTANCE_SWITCH_GRANT_FLAG_INT_SYNC, Integer.valueOf(i16));
    }

    @Override // com.tencent.kinda.gen.KPaySettingsService
    public ArrayList<KBioPayType> supportedBioPayTypes() {
        ArrayList<KBioPayType> arrayList = new ArrayList<>();
        if (ze4.a.b()) {
            arrayList.add(KBioPayType.FACEID);
        }
        if (ze4.a.c()) {
            arrayList.add(KBioPayType.TOUCHID);
        }
        return arrayList;
    }
}
