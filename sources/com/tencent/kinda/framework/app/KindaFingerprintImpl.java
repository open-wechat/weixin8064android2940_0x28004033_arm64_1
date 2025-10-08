package com.tencent.kinda.framework.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import androidx.lifecycle.y;
import bv4.n0;
import com.eclipsesource.mmv8.Platform;
import com.tencent.kinda.framework.app.FingerprintInsets;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.BioType;
import com.tencent.kinda.gen.FingerType;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KFingerprintService;
import com.tencent.kinda.gen.KPoint;
import com.tencent.kinda.gen.KRect;
import com.tencent.kinda.gen.KSize;
import com.tencent.kinda.gen.VoidBinaryI32Callback;
import com.tencent.kinda.gen.VoidBoolCallback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.kinda.gen.VoidStringBinaryCallback;
import com.tencent.kinda.gen.VoidStringCallback;
import com.tencent.kinda.gen.VoidStringStringCallback;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.GenFingerPrintRsaKeyEvent;
import com.tencent.mm.autogen.events.KindaActivityStopEvent;
import com.tencent.mm.autogen.events.OnSoterInitializedEvent;
import com.tencent.mm.autogen.events.ReleaseFingerPrintAuthEvent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.walletlock.model.l;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.wallet_core.ui.b2;
import cq2.d2;
import cq2.e1;
import cq2.j2;
import cq2.m0;
import dl.af;
import dl.bf;
import dq2.c;
import dq2.d;
import dq2.e;
import dq2.f;
import dq2.o;
import fq2.a;
import gd5.p;
import gg5.k0;
import i14.n;
import j14.h;
import java.io.IOException;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import tg4.k;
import tm4.i;
import u90.m;
import vn.w1;
import wq4.db;

/* loaded from: classes10.dex */
public class KindaFingerprintImpl implements KFingerprintService {
    static String TAG = "KindaFingerprintImpl";
    private static FingerType cacheFingerType;
    private static KRect cacheRect;
    private static boolean cacheValid;
    private static VoidCallback initEndCallback;
    private static long initStartTime;
    private static IListener<OnSoterInitializedEvent> onSoterInitListener = new IListener<OnSoterInitializedEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.1

        /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$1$1 */
        public class RunnableC00041 implements Runnable {
            final /* synthetic */ OnSoterInitializedEvent val$event;

            public RunnableC00041(OnSoterInitializedEvent onSoterInitializedEvent) {
                onSoterInitializedEvent = onSoterInitializedEvent;
            }

            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis;
                KindaFingerprintImpl.onSoterInitListener.dead();
                if (KindaFingerprintImpl.initStartTime > 0) {
                    long j16 = KindaFingerprintImpl.initStartTime;
                    boolean z16 = x8.f182599a;
                    jCurrentTimeMillis = System.currentTimeMillis() - j16;
                    i.f365905a.a("5", "5", String.valueOf(onSoterInitializedEvent.f51929g.f212504a), String.valueOf(jCurrentTimeMillis));
                    long unused = KindaFingerprintImpl.initStartTime = 0L;
                } else {
                    jCurrentTimeMillis = -1;
                }
                if (KindaFingerprintImpl.initEndCallback == null) {
                    m2.j(KindaFingerprintImpl.TAG, "init soter finish, but initEndEvent is null, maybe out time: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                    return;
                }
                m2.j(KindaFingerprintImpl.TAG, "init soter finish, call initEndEvent: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                KindaFingerprintImpl.initEndCallback.call();
                VoidCallback unused2 = KindaFingerprintImpl.initEndCallback = null;
            }
        }

        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -1482822212;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(OnSoterInitializedEvent onSoterInitializedEvent) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.1.1
                final /* synthetic */ OnSoterInitializedEvent val$event;

                public RunnableC00041(OnSoterInitializedEvent onSoterInitializedEvent2) {
                    onSoterInitializedEvent = onSoterInitializedEvent2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis;
                    KindaFingerprintImpl.onSoterInitListener.dead();
                    if (KindaFingerprintImpl.initStartTime > 0) {
                        long j16 = KindaFingerprintImpl.initStartTime;
                        boolean z16 = x8.f182599a;
                        jCurrentTimeMillis = System.currentTimeMillis() - j16;
                        i.f365905a.a("5", "5", String.valueOf(onSoterInitializedEvent.f51929g.f212504a), String.valueOf(jCurrentTimeMillis));
                        long unused = KindaFingerprintImpl.initStartTime = 0L;
                    } else {
                        jCurrentTimeMillis = -1;
                    }
                    if (KindaFingerprintImpl.initEndCallback == null) {
                        m2.j(KindaFingerprintImpl.TAG, "init soter finish, but initEndEvent is null, maybe out time: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                        return;
                    }
                    m2.j(KindaFingerprintImpl.TAG, "init soter finish, call initEndEvent: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                    KindaFingerprintImpl.initEndCallback.call();
                    VoidCallback unused2 = KindaFingerprintImpl.initEndCallback = null;
                }
            });
            return false;
        }
    };
    private static FingerprintInsets vivoFingerHelper;
    private VoidBoolCallback changePwdCallback;
    private IListener<KindaActivityStopEvent> activetyListener = new IListener<KindaActivityStopEvent>(b0.f50648d) { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.4
        public AnonymousClass4(y yVar) {
            super(yVar);
            this.__eventId = 884305868;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(KindaActivityStopEvent kindaActivityStopEvent) {
            if (kindaActivityStopEvent != null && KindaFingerprintImpl.this.changePwdCallback != null) {
                KindaFingerprintImpl.this.changePwdCallback.call(false);
            }
            return false;
        }
    };
    a mgr = (a) j1.s(a.class);
    int identify_num = 0;
    private Dialog tipDialog = null;

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$1 */
    public class AnonymousClass1 extends IListener<OnSoterInitializedEvent> {

        /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$1$1 */
        public class RunnableC00041 implements Runnable {
            final /* synthetic */ OnSoterInitializedEvent val$event;

            public RunnableC00041(OnSoterInitializedEvent onSoterInitializedEvent2) {
                onSoterInitializedEvent = onSoterInitializedEvent2;
            }

            @Override // java.lang.Runnable
            public void run() {
                long jCurrentTimeMillis;
                KindaFingerprintImpl.onSoterInitListener.dead();
                if (KindaFingerprintImpl.initStartTime > 0) {
                    long j16 = KindaFingerprintImpl.initStartTime;
                    boolean z16 = x8.f182599a;
                    jCurrentTimeMillis = System.currentTimeMillis() - j16;
                    i.f365905a.a("5", "5", String.valueOf(onSoterInitializedEvent.f51929g.f212504a), String.valueOf(jCurrentTimeMillis));
                    long unused = KindaFingerprintImpl.initStartTime = 0L;
                } else {
                    jCurrentTimeMillis = -1;
                }
                if (KindaFingerprintImpl.initEndCallback == null) {
                    m2.j(KindaFingerprintImpl.TAG, "init soter finish, but initEndEvent is null, maybe out time: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                    return;
                }
                m2.j(KindaFingerprintImpl.TAG, "init soter finish, call initEndEvent: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                KindaFingerprintImpl.initEndCallback.call();
                VoidCallback unused2 = KindaFingerprintImpl.initEndCallback = null;
            }
        }

        public AnonymousClass1(y yVar) {
            super(yVar);
            this.__eventId = -1482822212;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(OnSoterInitializedEvent onSoterInitializedEvent2) {
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.1.1
                final /* synthetic */ OnSoterInitializedEvent val$event;

                public RunnableC00041(OnSoterInitializedEvent onSoterInitializedEvent22) {
                    onSoterInitializedEvent = onSoterInitializedEvent22;
                }

                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis;
                    KindaFingerprintImpl.onSoterInitListener.dead();
                    if (KindaFingerprintImpl.initStartTime > 0) {
                        long j16 = KindaFingerprintImpl.initStartTime;
                        boolean z16 = x8.f182599a;
                        jCurrentTimeMillis = System.currentTimeMillis() - j16;
                        i.f365905a.a("5", "5", String.valueOf(onSoterInitializedEvent.f51929g.f212504a), String.valueOf(jCurrentTimeMillis));
                        long unused = KindaFingerprintImpl.initStartTime = 0L;
                    } else {
                        jCurrentTimeMillis = -1;
                    }
                    if (KindaFingerprintImpl.initEndCallback == null) {
                        m2.j(KindaFingerprintImpl.TAG, "init soter finish, but initEndEvent is null, maybe out time: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                        return;
                    }
                    m2.j(KindaFingerprintImpl.TAG, "init soter finish, call initEndEvent: %s %s, use time:%s", Integer.valueOf(onSoterInitializedEvent.f51929g.f212504a), onSoterInitializedEvent.f51929g.f212505b, Long.valueOf(jCurrentTimeMillis));
                    KindaFingerprintImpl.initEndCallback.call();
                    VoidCallback unused2 = KindaFingerprintImpl.initEndCallback = null;
                }
            });
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$10 */
    public class AnonymousClass10 implements DialogInterface.OnCancelListener {
        public AnonymousClass10() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialogInterface) {
            KindaFingerprintImpl.this.closeTipDialog();
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ VoidCallback val$initEndEvent;

        public AnonymousClass2(VoidCallback voidCallback) {
            voidCallback = voidCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            m2.j(KindaFingerprintImpl.TAG, "soter wait, because not has prepare", null);
            voidCallback.call();
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$3 */
    public class AnonymousClass3 implements Runnable {
        public AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (KindaFingerprintImpl.initEndCallback == null) {
                m2.j(KindaFingerprintImpl.TAG, "init soter out time, but initEndEvent is null, normal case", null);
                return;
            }
            m2.s(KindaFingerprintImpl.TAG, "init soter out time, call initEndEvent", null);
            KindaFingerprintImpl.initEndCallback.call();
            VoidCallback unused = KindaFingerprintImpl.initEndCallback = null;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$4 */
    public class AnonymousClass4 extends IListener<KindaActivityStopEvent> {
        public AnonymousClass4(y yVar) {
            super(yVar);
            this.__eventId = 884305868;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(KindaActivityStopEvent kindaActivityStopEvent) {
            if (kindaActivityStopEvent != null && KindaFingerprintImpl.this.changePwdCallback != null) {
                KindaFingerprintImpl.this.changePwdCallback.call(false);
            }
            return false;
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$5 */
    public class AnonymousClass5 implements d {
        final /* synthetic */ VoidBoolCallback val$change2Pwd;
        final /* synthetic */ VoidCallback val$fail;
        final /* synthetic */ VoidBinaryI32Callback val$success;

        public AnonymousClass5(VoidBinaryI32Callback voidBinaryI32Callback, VoidBoolCallback voidBoolCallback, VoidCallback voidCallback) {
            voidBinaryI32Callback = voidBinaryI32Callback;
            voidBoolCallback = voidBoolCallback;
            voidCallback = voidCallback;
        }

        @Override // dq2.d
        public void onFail(e eVar) {
            n.f(2);
            c cVar = eVar.f215473c;
            int i16 = cVar.f215465a;
            if (i16 == 2005 || i16 == 2007) {
                g0.INSTANCE.y(1104, 36);
            }
            int i17 = cVar.f215465a;
            if (i17 == 10308 || i17 == 2 || i17 == 1001) {
                m2.j(KindaFingerprintImpl.TAG, "hy: FingerPrintAuthEvent callback, auth | fail max | common err | pipeline exception, should change to pwd!", null);
                voidBoolCallback.call(true);
            } else {
                voidBoolCallback.call(false);
            }
            m2.j(KindaFingerprintImpl.TAG, "FingerPrint fail! retry count: " + eVar.f215472b, null);
        }

        @Override // dq2.d
        public void onRetry(e eVar) {
            n.f(1);
            voidCallback.call();
            m2.j(KindaFingerprintImpl.TAG, "FingerPrint retry! retry count: " + eVar.f215472b, null);
        }

        @Override // dq2.d
        public void onSuccess(e eVar) throws JSONException {
            m2.j(KindaFingerprintImpl.TAG, "FingerPrint success!, encrypted_pay_info: %s, retry count: ", eVar.f215473c.f215467c, Integer.valueOf(eVar.f215472b));
            db dbVar = new db();
            dbVar.f397260d = true;
            c cVar = eVar.f215473c;
            dbVar.f397262f = cVar.f215467c;
            dbVar.f397263g = cVar.f215468d;
            dbVar.f397261e = eVar.f215472b;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("json", eVar.f215473c.f215469e);
                jSONObject.put("signature", eVar.f215473c.f215470f);
                jSONObject.put("soter_type", ((a3) n0.c(a3.class)).Ma().G());
                dbVar.f397264h = jSONObject.toString();
            } catch (JSONException e16) {
                m2.n(KindaFingerprintImpl.TAG, e16, "json exception while construct json for soter_req. message: %s", e16.getMessage());
            }
            try {
                voidBinaryI32Callback.call(dbVar.toByteArray(), eVar.f215473c.f215466b);
            } catch (IOException e17) {
                m2.n(KindaFingerprintImpl.TAG, e17, "FingerPrint exception: %s", e17.getMessage());
            }
            g0.INSTANCE.y(1104, 37);
            n.f(0);
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ VoidCallback val$fail;
        final /* synthetic */ GenFingerPrintRsaKeyEvent val$genRsaEvent;
        final /* synthetic */ VoidStringStringCallback val$success;

        public AnonymousClass6(GenFingerPrintRsaKeyEvent genFingerPrintRsaKeyEvent, VoidStringStringCallback voidStringStringCallback, VoidCallback voidCallback) {
            genFingerPrintRsaKeyEvent = genFingerPrintRsaKeyEvent;
            voidStringStringCallback = voidStringStringCallback;
            voidCallback = voidCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback", null);
            bf bfVar = genFingerPrintRsaKeyEvent.f51720h;
            if (bfVar != null && bfVar.f212416a) {
                m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result.isSuccess is true", null);
                KindaFingerprintImpl.this.closeTipDialog();
                VoidStringStringCallback voidStringStringCallback = voidStringStringCallback;
                if (voidStringStringCallback != null) {
                    voidStringStringCallback.call(bfVar.f212417b, bfVar.f212418c);
                    return;
                }
                return;
            }
            if (bfVar == null || bfVar.f212416a) {
                m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result == null", null);
                return;
            }
            m2.e(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result.isSuccess is false", null);
            KindaFingerprintImpl.this.closeTipDialog();
            VoidCallback voidCallback = voidCallback;
            if (voidCallback != null) {
                voidCallback.call();
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$7 */
    public class AnonymousClass7 implements bq2.a {
        final /* synthetic */ VoidCallback val$cancel;
        final /* synthetic */ VoidCallback val$fail;
        final /* synthetic */ VoidBinaryI32Callback val$success;

        public AnonymousClass7(VoidBinaryI32Callback voidBinaryI32Callback, VoidCallback voidCallback, VoidCallback voidCallback2) {
            voidBinaryI32Callback = voidBinaryI32Callback;
            voidCallback = voidCallback;
            voidCallback = voidCallback2;
        }

        @Override // bq2.a
        public void onAuthCancel() {
            m2.j(KindaFingerprintImpl.TAG, "face id auth cancel", null);
            VoidCallback voidCallback = voidCallback;
            if (voidCallback != null) {
                voidCallback.call();
            }
        }

        @Override // bq2.a
        public void onAuthFail(int i16) {
            m2.j(KindaFingerprintImpl.TAG, "face id auth fail: %s, %s", Integer.valueOf(i16), Integer.valueOf(KindaFingerprintImpl.this.identify_num));
            VoidCallback voidCallback = voidCallback;
            if (voidCallback != null) {
                voidCallback.call();
            }
            KindaFingerprintImpl.this.identify_num++;
        }

        @Override // bq2.a
        public void onAuthSuccess(int i16, int i17) {
            m2.j(KindaFingerprintImpl.TAG, "face id auth success", null);
            db dbVar = new db();
            dbVar.f397260d = true;
            dbVar.f397262f = "";
            dbVar.f397263g = "";
            dbVar.f397264h = ((a) j1.s(a.class)).x9();
            KindaFingerprintImpl kindaFingerprintImpl = KindaFingerprintImpl.this;
            int i18 = kindaFingerprintImpl.identify_num + 1;
            kindaFingerprintImpl.identify_num = i18;
            dbVar.f397261e = i18;
            try {
                voidBinaryI32Callback.call(dbVar.toByteArray(), i16);
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$8 */
    public class AnonymousClass8 implements FingerprintInsets.FingerprintInsetsListener {
        public AnonymousClass8() {
        }

        @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
        public void onIconStateChanged(int i16) {
        }

        @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
        public void onReady() {
            try {
                boolean zHasUnderDisplayFingerprint = KindaFingerprintImpl.vivoFingerHelper.hasUnderDisplayFingerprint();
                m2.j(KindaFingerprintImpl.TAG, "vivo hasUdFeature " + zHasUnderDisplayFingerprint, null);
                if (zHasUnderDisplayFingerprint) {
                    Rect fingerprintIconPosition = KindaFingerprintImpl.vivoFingerHelper.getFingerprintIconPosition();
                    m2.j(KindaFingerprintImpl.TAG, "vivo pos " + fingerprintIconPosition.toShortString(), null);
                    FingerType unused = KindaFingerprintImpl.cacheFingerType = FingerType.INSIDEFINGER;
                    KRect unused2 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint((float) fingerprintIconPosition.centerX(), (float) fingerprintIconPosition.centerY()), new KSize((float) fingerprintIconPosition.width(), (float) fingerprintIconPosition.height()));
                } else {
                    FingerType unused3 = KindaFingerprintImpl.cacheFingerType = FingerType.NONE;
                    KRect unused4 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
                }
                boolean unused5 = KindaFingerprintImpl.cacheValid = true;
                KindaFingerprintImpl.vivoFingerHelper.destroy();
                FingerprintInsets unused6 = KindaFingerprintImpl.vivoFingerHelper = null;
            } catch (Exception e16) {
                m2.n(KindaFingerprintImpl.TAG, e16, "getFingerType onReady", new Object[0]);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.app.KindaFingerprintImpl$9 */
    public class AnonymousClass9 implements FingerprintInsets.FingerprintInsetsListener {
        public AnonymousClass9() {
        }

        @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
        public void onIconStateChanged(int i16) {
        }

        @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
        public void onReady() {
            try {
                boolean zHasUnderDisplayFingerprint = KindaFingerprintImpl.vivoFingerHelper.hasUnderDisplayFingerprint();
                m2.j(KindaFingerprintImpl.TAG, "vivo hasUdFeature " + zHasUnderDisplayFingerprint, null);
                if (zHasUnderDisplayFingerprint) {
                    Rect fingerprintIconPosition = KindaFingerprintImpl.vivoFingerHelper.getFingerprintIconPosition();
                    m2.j(KindaFingerprintImpl.TAG, "vivo pos " + fingerprintIconPosition.toShortString(), null);
                    FingerType unused = KindaFingerprintImpl.cacheFingerType = FingerType.INSIDEFINGER;
                    KRect unused2 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint((float) fingerprintIconPosition.centerX(), (float) fingerprintIconPosition.centerY()), new KSize((float) fingerprintIconPosition.width(), (float) fingerprintIconPosition.height()));
                } else {
                    FingerType unused3 = KindaFingerprintImpl.cacheFingerType = FingerType.NONE;
                    KRect unused4 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
                }
                boolean unused5 = KindaFingerprintImpl.cacheValid = true;
                KindaFingerprintImpl.vivoFingerHelper.destroy();
                FingerprintInsets unused6 = KindaFingerprintImpl.vivoFingerHelper = null;
            } catch (Exception e16) {
                m2.n(KindaFingerprintImpl.TAG, e16, "getFingerType onReady", new Object[0]);
            }
        }
    }

    private KRect getFingerPosWithSoterServiceAfter(String str, Context context) {
        KRect kRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
        try {
            if (str.contains("vivo")) {
                if (cacheValid) {
                    return cacheRect;
                }
                m2.j(TAG, "vivo cache is invalid", null);
                return kRect;
            }
            if (str.contains("meizu")) {
                kRect.mOrigin.mX = getSystemDimen(context, "under_glass_fp_x");
                kRect.mOrigin.mY = getSystemDimen(context, "under_glass_fp_y");
                kRect.mSize.mWidth = getSystemDimen(context, "under_glass_fp_width");
                kRect.mSize.mHeight = getSystemDimen(context, "under_glass_fp_height");
                m2.j(TAG, "meizu pos is %s", kRect.toString());
                return kRect;
            }
            if (str.contains("huawei")) {
                Object objD = k0.d("huawei.android.hardware.fingerprint.FingerprintManagerEx", "getHardwarePosition");
                if (objD == null) {
                    m2.j(TAG, "huawei pos is null", null);
                    return kRect;
                }
                m2.j(TAG, "huawei pos %s", objD.toString());
                if (!(objD instanceof int[])) {
                    return kRect;
                }
                int[] iArr = (int[]) objD;
                kRect.mOrigin.mX = is4.a.c(context, iArr[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr[1]);
                return kRect;
            }
            if (str.contains("honor")) {
                Object objD2 = k0.d("com.hihonor.android.hardware.fingerprint.FingerprintManagerEx", "getHardwarePosition");
                if (objD2 == null) {
                    m2.j(TAG, "honor pos is null", null);
                    return kRect;
                }
                m2.j(TAG, "honor pos %s", objD2.toString());
                if (!(objD2 instanceof int[])) {
                    return kRect;
                }
                int[] iArr2 = (int[]) objD2;
                kRect.mOrigin.mX = is4.a.c(context, iArr2[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr2[1]);
                return kRect;
            }
            if (!str.contains("xiaomi")) {
                Object objB = p.a().b("fingerprint_hardware_position", null);
                int[] iArr3 = objB instanceof int[] ? (int[]) objB : null;
                if (iArr3 == null) {
                    m2.j(TAG, "soter pos is null", null);
                    return kRect;
                }
                m2.j(TAG, "soter pos is %s", Arrays.toString(iArr3));
                if (iArr3.length != 4) {
                    m2.j(TAG, "soter pos length %d is invalid", Integer.valueOf(iArr3.length));
                    return kRect;
                }
                kRect.mOrigin.mX = is4.a.c(context, iArr3[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr3[1]);
                kRect.mSize.mWidth = is4.a.c(context, iArr3[2] - iArr3[0]);
                kRect.mSize.mHeight = is4.a.c(context, iArr3[3] - iArr3[1]);
                return kRect;
            }
            String strA = w1.a("persist.vendor.sys.fp.fod.location.X_Y");
            String strA2 = w1.a("persist.vendor.sys.fp.fod.size.width_height");
            m2.j(TAG, "xiaomi pos %s size %s", strA, strA2);
            if (x8.K0(strA) || x8.K0(strA2)) {
                return kRect;
            }
            String[] strArrSplit = strA.replace(" ", "").split(",");
            String[] strArrSplit2 = strA2.replace(" ", "").split(",");
            if (strArrSplit.length != 2 || strArrSplit2.length != 2) {
                return kRect;
            }
            kRect.mOrigin.mX = is4.a.c(context, Integer.parseInt(strArrSplit[0]) + (Integer.parseInt(strArrSplit2[0]) / 2));
            kRect.mOrigin.mY = is4.a.c(context, Integer.parseInt(strArrSplit[1]) + (Integer.parseInt(strArrSplit2[1]) / 2));
            kRect.mSize.mWidth = is4.a.c(context, Integer.parseInt(strArrSplit2[0]));
            kRect.mSize.mHeight = is4.a.c(context, Integer.parseInt(strArrSplit2[1]));
            return kRect;
        } catch (Exception e16) {
            m2.n(TAG, e16, "getFingerPosition", new Object[0]);
            return kRect;
        }
    }

    private KRect getFingerPosWithSoterServiceFirst(String str, Context context) {
        KRect kRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
        try {
            Object objB = p.a().b("fingerprint_hardware_position", null);
            int[] iArr = objB instanceof int[] ? (int[]) objB : null;
            if (iArr != null && iArr.length == 4) {
                m2.j(TAG, "soter pos is %s", Arrays.toString(iArr));
                kRect.mOrigin.mX = is4.a.c(context, iArr[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr[1]);
                kRect.mSize.mWidth = is4.a.c(context, iArr[2] - iArr[0]);
                kRect.mSize.mHeight = is4.a.c(context, iArr[3] - iArr[1]);
                return kRect;
            }
            if (iArr != null) {
                m2.j(TAG, "soter pos is invalid length : %s", Arrays.toString(iArr));
            } else {
                m2.j(TAG, "soter pos is null", null);
            }
            if (str.contains("vivo")) {
                if (cacheValid) {
                    return cacheRect;
                }
                m2.j(TAG, "vivo cache is invalid", null);
                return kRect;
            }
            if (str.contains("meizu")) {
                kRect.mOrigin.mX = getSystemDimen(context, "under_glass_fp_x");
                kRect.mOrigin.mY = getSystemDimen(context, "under_glass_fp_y");
                kRect.mSize.mWidth = getSystemDimen(context, "under_glass_fp_width");
                kRect.mSize.mHeight = getSystemDimen(context, "under_glass_fp_height");
                m2.j(TAG, "meizu pos is %s", kRect.toString());
                return kRect;
            }
            if (str.contains("huawei")) {
                Object objD = k0.d("huawei.android.hardware.fingerprint.FingerprintManagerEx", "getHardwarePosition");
                if (objD == null) {
                    m2.j(TAG, "huawei pos is null", null);
                    return kRect;
                }
                m2.j(TAG, "huawei pos %s", objD.toString());
                if (!(objD instanceof int[])) {
                    return kRect;
                }
                int[] iArr2 = (int[]) objD;
                kRect.mOrigin.mX = is4.a.c(context, iArr2[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr2[1]);
                return kRect;
            }
            if (str.contains("honor")) {
                Object objD2 = k0.d("com.hihonor.android.hardware.fingerprint.FingerprintManagerEx", "getHardwarePosition");
                if (objD2 == null) {
                    m2.j(TAG, "honor pos is null", null);
                    return kRect;
                }
                m2.j(TAG, "honor pos %s", objD2.toString());
                if (!(objD2 instanceof int[])) {
                    return kRect;
                }
                int[] iArr3 = (int[]) objD2;
                kRect.mOrigin.mX = is4.a.c(context, iArr3[0]);
                kRect.mOrigin.mY = is4.a.c(context, iArr3[1]);
                return kRect;
            }
            if (!str.contains("xiaomi")) {
                m2.e(TAG, "soter get FingerPos fail, unknown brand:%s", str);
                return kRect;
            }
            String strA = w1.a("persist.vendor.sys.fp.fod.location.X_Y");
            String strA2 = w1.a("persist.vendor.sys.fp.fod.size.width_height");
            m2.j(TAG, "xiaomi pos %s size %s", strA, strA2);
            if (x8.K0(strA) || x8.K0(strA2)) {
                return kRect;
            }
            String[] strArrSplit = strA.replace(" ", "").split(",");
            String[] strArrSplit2 = strA2.replace(" ", "").split(",");
            if (strArrSplit.length != 2 || strArrSplit2.length != 2) {
                return kRect;
            }
            kRect.mOrigin.mX = is4.a.c(context, Integer.parseInt(strArrSplit[0]) + (Integer.parseInt(strArrSplit2[0]) / 2));
            kRect.mOrigin.mY = is4.a.c(context, Integer.parseInt(strArrSplit[1]) + (Integer.parseInt(strArrSplit2[1]) / 2));
            kRect.mSize.mWidth = is4.a.c(context, Integer.parseInt(strArrSplit2[0]));
            kRect.mSize.mHeight = is4.a.c(context, Integer.parseInt(strArrSplit2[1]));
            return kRect;
        } catch (Exception e16) {
            m2.n(TAG, e16, "getFingerPosition", new Object[0]);
            return kRect;
        }
    }

    private FingerType getFingerTypeWithSoterServiceAfter(String str, Context context) {
        FingerType fingerType = FingerType.NONE;
        try {
            if (str.contains("vivo")) {
                if (cacheValid) {
                    return cacheFingerType;
                }
                m2.j(TAG, "vivo cache is invalid", null);
                FingerprintInsets.setDebugEnable(true);
                vivoFingerHelper = FingerprintInsets.create(context, new FingerprintInsets.FingerprintInsetsListener() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.9
                    public AnonymousClass9() {
                    }

                    @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
                    public void onIconStateChanged(int i16) {
                    }

                    @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
                    public void onReady() {
                        try {
                            boolean zHasUnderDisplayFingerprint = KindaFingerprintImpl.vivoFingerHelper.hasUnderDisplayFingerprint();
                            m2.j(KindaFingerprintImpl.TAG, "vivo hasUdFeature " + zHasUnderDisplayFingerprint, null);
                            if (zHasUnderDisplayFingerprint) {
                                Rect fingerprintIconPosition = KindaFingerprintImpl.vivoFingerHelper.getFingerprintIconPosition();
                                m2.j(KindaFingerprintImpl.TAG, "vivo pos " + fingerprintIconPosition.toShortString(), null);
                                FingerType unused = KindaFingerprintImpl.cacheFingerType = FingerType.INSIDEFINGER;
                                KRect unused2 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint((float) fingerprintIconPosition.centerX(), (float) fingerprintIconPosition.centerY()), new KSize((float) fingerprintIconPosition.width(), (float) fingerprintIconPosition.height()));
                            } else {
                                FingerType unused3 = KindaFingerprintImpl.cacheFingerType = FingerType.NONE;
                                KRect unused4 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
                            }
                            boolean unused5 = KindaFingerprintImpl.cacheValid = true;
                            KindaFingerprintImpl.vivoFingerHelper.destroy();
                            FingerprintInsets unused6 = KindaFingerprintImpl.vivoFingerHelper = null;
                        } catch (Exception e16) {
                            m2.n(KindaFingerprintImpl.TAG, e16, "getFingerType onReady", new Object[0]);
                        }
                    }
                });
                return fingerType;
            }
            if (str.contains("meizu")) {
                Object objA = k0.a("flyme.config.FlymeFeature", "SHELL_UNDER_GLASS_FINGERPRINT");
                Object objA2 = k0.a("flyme.config.FlymeFeature", "UNDER_GLASS_ULTRASONIC_FINGERPRINT");
                if (objA instanceof Boolean) {
                    m2.j(TAG, "meizu FingerType typeShell:%b", objA);
                    if (((Boolean) objA).booleanValue()) {
                        fingerType = FingerType.INSIDEFINGER;
                    }
                } else {
                    m2.j(TAG, "meizu FingerType typeShell is not boolean", null);
                }
                if (objA2 instanceof Boolean) {
                    m2.j(TAG, "meizu FingerType typeUltrasonic:%b", objA2);
                    return ((Boolean) objA2).booleanValue() ? FingerType.INSIDEFINGER : fingerType;
                }
                m2.j(TAG, "meizu FingerType typeUltrasonic is not boolean", null);
                return fingerType;
            }
            if (str.contains("huawei")) {
                Object objD = k0.d("huawei.android.hardware.fingerprint.FingerprintManagerEx", "getHardwareType");
                if (!(objD instanceof Integer)) {
                    return fingerType;
                }
                m2.j(TAG, "huawei FingerType is %s", objD.toString());
                int iIntValue = ((Integer) objD).intValue();
                return (iIntValue == 1 || iIntValue == 2) ? FingerType.INSIDEFINGER : fingerType;
            }
            if (str.contains("honor")) {
                Object objD2 = k0.d("com.hihonor.android.hardware.fingerprint.FingerprintManagerEx", "getHardwareType");
                if (!(objD2 instanceof Integer)) {
                    return fingerType;
                }
                m2.j(TAG, "honor FingerType is %s", objD2.toString());
                int iIntValue2 = ((Integer) objD2).intValue();
                return (iIntValue2 == 1 || iIntValue2 == 2) ? FingerType.INSIDEFINGER : fingerType;
            }
            if (!str.contains("xiaomi")) {
                Object objB = p.a().b("fingerprint_type", 0);
                int iIntValue3 = objB instanceof Integer ? ((Integer) objB).intValue() : 0;
                m2.j(TAG, "soter FingerType is %s", Integer.valueOf(iIntValue3));
                return iIntValue3 == 2 ? FingerType.INSIDEFINGER : fingerType;
            }
            String strA = w1.a("ro.hardware.fp.fod");
            m2.j(TAG, "xiaomi FingerType is %s", strA);
            String strA2 = w1.a("persist.vendor.sys.fp.fod.location.X_Y");
            m2.j(TAG, "xiaomi pos %s size %s", strA2, w1.a("persist.vendor.sys.fp.fod.size.width_height"));
            return ("true".equals(strA) || !x8.K0(strA2)) ? FingerType.INSIDEFINGER : fingerType;
        } catch (Exception e16) {
            m2.n(TAG, e16, "getFingerType", new Object[0]);
            return fingerType;
        }
    }

    private FingerType getFingerTypeWithSoterServiceFirst(String str, Context context) {
        FingerType fingerType;
        FingerType fingerType2 = FingerType.NONE;
        try {
            Object objB = p.a().b("fingerprint_type", 0);
            int iIntValue = objB instanceof Integer ? ((Integer) objB).intValue() : 0;
            m2.j(TAG, "soter FingerType is %s", Integer.valueOf(iIntValue));
            if (iIntValue == 2) {
                return FingerType.INSIDEFINGER;
            }
            if (iIntValue == 1) {
                return FingerType.OUTSIDEFINGER;
            }
            if (str.contains("vivo")) {
                if (cacheValid) {
                    return cacheFingerType;
                }
                m2.j(TAG, "vivo cache is invalid", null);
                FingerprintInsets.setDebugEnable(true);
                vivoFingerHelper = FingerprintInsets.create(context, new FingerprintInsets.FingerprintInsetsListener() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.8
                    public AnonymousClass8() {
                    }

                    @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
                    public void onIconStateChanged(int i16) {
                    }

                    @Override // com.tencent.kinda.framework.app.FingerprintInsets.FingerprintInsetsListener
                    public void onReady() {
                        try {
                            boolean zHasUnderDisplayFingerprint = KindaFingerprintImpl.vivoFingerHelper.hasUnderDisplayFingerprint();
                            m2.j(KindaFingerprintImpl.TAG, "vivo hasUdFeature " + zHasUnderDisplayFingerprint, null);
                            if (zHasUnderDisplayFingerprint) {
                                Rect fingerprintIconPosition = KindaFingerprintImpl.vivoFingerHelper.getFingerprintIconPosition();
                                m2.j(KindaFingerprintImpl.TAG, "vivo pos " + fingerprintIconPosition.toShortString(), null);
                                FingerType unused = KindaFingerprintImpl.cacheFingerType = FingerType.INSIDEFINGER;
                                KRect unused2 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint((float) fingerprintIconPosition.centerX(), (float) fingerprintIconPosition.centerY()), new KSize((float) fingerprintIconPosition.width(), (float) fingerprintIconPosition.height()));
                            } else {
                                FingerType unused3 = KindaFingerprintImpl.cacheFingerType = FingerType.NONE;
                                KRect unused4 = KindaFingerprintImpl.cacheRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
                            }
                            boolean unused5 = KindaFingerprintImpl.cacheValid = true;
                            KindaFingerprintImpl.vivoFingerHelper.destroy();
                            FingerprintInsets unused6 = KindaFingerprintImpl.vivoFingerHelper = null;
                        } catch (Exception e16) {
                            m2.n(KindaFingerprintImpl.TAG, e16, "getFingerType onReady", new Object[0]);
                        }
                    }
                });
                return fingerType2;
            }
            if (str.contains("meizu")) {
                Object objA = k0.a("flyme.config.FlymeFeature", "SHELL_UNDER_GLASS_FINGERPRINT");
                Object objA2 = k0.a("flyme.config.FlymeFeature", "UNDER_GLASS_ULTRASONIC_FINGERPRINT");
                if (objA instanceof Boolean) {
                    m2.j(TAG, "meizu FingerType typeShell:%b", objA);
                    if (((Boolean) objA).booleanValue()) {
                        fingerType2 = FingerType.INSIDEFINGER;
                    }
                } else {
                    m2.j(TAG, "meizu FingerType typeShell is not boolean", null);
                }
                if (!(objA2 instanceof Boolean)) {
                    m2.j(TAG, "meizu FingerType typeUltrasonic is not boolean", null);
                    return fingerType2;
                }
                m2.j(TAG, "meizu FingerType typeUltrasonic:%b", objA2);
                if (!((Boolean) objA2).booleanValue()) {
                    return fingerType2;
                }
                fingerType = FingerType.INSIDEFINGER;
            } else {
                if (str.contains("huawei")) {
                    Object objD = k0.d("huawei.android.hardware.fingerprint.FingerprintManagerEx", "getHardwareType");
                    if (!(objD instanceof Integer)) {
                        return fingerType2;
                    }
                    m2.j(TAG, "huawei FingerType is %s", objD.toString());
                    int iIntValue2 = ((Integer) objD).intValue();
                    return (iIntValue2 == 1 || iIntValue2 == 2) ? FingerType.INSIDEFINGER : fingerType2;
                }
                if (str.contains("honor")) {
                    Object objD2 = k0.d("com.hihonor.android.hardware.fingerprint.FingerprintManagerEx", "getHardwareType");
                    if (!(objD2 instanceof Integer)) {
                        return fingerType2;
                    }
                    m2.j(TAG, "honor FingerType is %s", objD2.toString());
                    int iIntValue3 = ((Integer) objD2).intValue();
                    return (iIntValue3 == 1 || iIntValue3 == 2) ? FingerType.INSIDEFINGER : fingerType2;
                }
                if (!str.contains("xiaomi")) {
                    m2.e(TAG, "soter get FingerType fail, unknown brand:%s", str);
                    return fingerType2;
                }
                String strA = w1.a("ro.hardware.fp.fod");
                m2.j(TAG, "xiaomi FingerType is %s", strA);
                String strA2 = w1.a("persist.vendor.sys.fp.fod.location.X_Y");
                m2.j(TAG, "xiaomi pos %s size %s", strA2, w1.a("persist.vendor.sys.fp.fod.size.width_height"));
                if (!"true".equals(strA) && x8.K0(strA2)) {
                    return fingerType2;
                }
                fingerType = FingerType.INSIDEFINGER;
            }
            return fingerType;
        } catch (Exception e16) {
            m2.n(TAG, e16, "getFingerType", new Object[0]);
            return fingerType2;
        }
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void authenticateImpl(String str, String str2, ITransmitKvData iTransmitKvData, VoidBinaryI32Callback voidBinaryI32Callback, VoidCallback voidCallback, VoidBoolCallback voidBoolCallback, VoidStringCallback voidStringCallback) {
        if (KindaContext.get() == null) {
            return;
        }
        d2.IML.f205292d = str2;
        new ReleaseFingerPrintAuthEvent().e();
        n.b();
        m2.j(TAG, "req fingerprint auth 2", null);
        n.b();
        g0.INSTANCE.y(1104, 38);
        o oVar = (o) j1.s(o.class);
        f fVar = new f(str2, 1);
        fVar.f215477c = str;
        if (iTransmitKvData != null) {
            fVar.f215478d = iTransmitKvData.getString("prompt_title");
            fVar.f215479e = iTransmitKvData.getString("prompt_subtitle");
            fVar.f215480f = iTransmitKvData.getString("prompt_button");
        }
        oVar.S4(com.tencent.mm.sdk.platformtools.a3.f181960a, fVar, new d() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.5
            final /* synthetic */ VoidBoolCallback val$change2Pwd;
            final /* synthetic */ VoidCallback val$fail;
            final /* synthetic */ VoidBinaryI32Callback val$success;

            public AnonymousClass5(VoidBinaryI32Callback voidBinaryI32Callback2, VoidBoolCallback voidBoolCallback2, VoidCallback voidCallback2) {
                voidBinaryI32Callback = voidBinaryI32Callback2;
                voidBoolCallback = voidBoolCallback2;
                voidCallback = voidCallback2;
            }

            @Override // dq2.d
            public void onFail(e eVar) {
                n.f(2);
                c cVar = eVar.f215473c;
                int i16 = cVar.f215465a;
                if (i16 == 2005 || i16 == 2007) {
                    g0.INSTANCE.y(1104, 36);
                }
                int i17 = cVar.f215465a;
                if (i17 == 10308 || i17 == 2 || i17 == 1001) {
                    m2.j(KindaFingerprintImpl.TAG, "hy: FingerPrintAuthEvent callback, auth | fail max | common err | pipeline exception, should change to pwd!", null);
                    voidBoolCallback.call(true);
                } else {
                    voidBoolCallback.call(false);
                }
                m2.j(KindaFingerprintImpl.TAG, "FingerPrint fail! retry count: " + eVar.f215472b, null);
            }

            @Override // dq2.d
            public void onRetry(e eVar) {
                n.f(1);
                voidCallback.call();
                m2.j(KindaFingerprintImpl.TAG, "FingerPrint retry! retry count: " + eVar.f215472b, null);
            }

            @Override // dq2.d
            public void onSuccess(e eVar) throws JSONException {
                m2.j(KindaFingerprintImpl.TAG, "FingerPrint success!, encrypted_pay_info: %s, retry count: ", eVar.f215473c.f215467c, Integer.valueOf(eVar.f215472b));
                db dbVar = new db();
                dbVar.f397260d = true;
                c cVar = eVar.f215473c;
                dbVar.f397262f = cVar.f215467c;
                dbVar.f397263g = cVar.f215468d;
                dbVar.f397261e = eVar.f215472b;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("json", eVar.f215473c.f215469e);
                    jSONObject.put("signature", eVar.f215473c.f215470f);
                    jSONObject.put("soter_type", ((a3) n0.c(a3.class)).Ma().G());
                    dbVar.f397264h = jSONObject.toString();
                } catch (JSONException e16) {
                    m2.n(KindaFingerprintImpl.TAG, e16, "json exception while construct json for soter_req. message: %s", e16.getMessage());
                }
                try {
                    voidBinaryI32Callback.call(dbVar.toByteArray(), eVar.f215473c.f215466b);
                } catch (IOException e17) {
                    m2.n(KindaFingerprintImpl.TAG, e17, "FingerPrint exception: %s", e17.getMessage());
                }
                g0.INSTANCE.y(1104, 37);
                n.f(0);
            }
        });
        this.changePwdCallback = voidBoolCallback2;
        this.activetyListener.alive();
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void changeAuthKey(boolean z16, boolean z17, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("pwd", str);
        if (((dq2.a) ((o) j1.s(o.class))).a() || m0.a()) {
            if (z17) {
                bundle.putInt("key_open_biometric_type", ((cq2.a) this.mgr).a() ? 1 : ((cq2.a) this.mgr).b() ? 2 : 0);
            }
            this.mgr.A7(z16, z17, bundle);
        }
    }

    public void closeTipDialog() {
        Dialog dialog = this.tipDialog;
        if (dialog != null) {
            dialog.dismiss();
            this.tipDialog = null;
        }
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public KRect getFingerPosition() {
        String str = Build.MANUFACTURER + "-" + Build.BRAND;
        m2.j(TAG, "getFingerPosition start %s", str);
        KRect kRect = new KRect(new KPoint(0.0f, 0.0f), new KSize(0.0f, 0.0f));
        Context context = KindaContext.get();
        if (context == null || str == null) {
            return kRect;
        }
        String lowerCase = str.toLowerCase();
        KRect fingerPosWithSoterServiceFirst = !lowerCase.contains("vivo") ? getFingerPosWithSoterServiceFirst(lowerCase, context) : getFingerPosWithSoterServiceAfter(lowerCase, context);
        m2.j(TAG, "getFingerPosition end %s", fingerPosWithSoterServiceFirst.toString());
        return fingerPosWithSoterServiceFirst;
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public FingerType getFingerType() {
        Context context;
        FingerType fingerTypeWithSoterServiceAfter;
        FingerType fingerType = FingerType.NONE;
        String str = Build.MANUFACTURER + "-" + Build.BRAND;
        m2.j(TAG, "getFingerType start %s", str);
        if (str == null || (context = KindaContext.get()) == null) {
            return fingerType;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.contains("vivo")) {
            m2.j(TAG, "soterFirst %s", Boolean.TRUE);
            fingerTypeWithSoterServiceAfter = getFingerTypeWithSoterServiceAfter(lowerCase, context);
        } else {
            m2.j(TAG, "soterFirst %s, is not vivo", Boolean.TRUE);
            fingerTypeWithSoterServiceAfter = getFingerTypeWithSoterServiceFirst(lowerCase, context);
        }
        m2.j(TAG, "getFingerType end %s", fingerTypeWithSoterServiceAfter.toString());
        return fingerTypeWithSoterServiceAfter;
    }

    public int getSystemDimen(Context context, String str) {
        int identifier = Resources.getSystem().getIdentifier(str, "dimen", Platform.ANDROID);
        int iC = is4.a.c(context, Resources.getSystem().getDimensionPixelSize(identifier));
        m2.j(TAG, "getSystemDimen %s id is %d, val is %d", str, Integer.valueOf(identifier), Integer.valueOf(iC));
        return iC;
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public boolean isNeedChangeAuthKey() {
        boolean zH1 = this.mgr.h1();
        d2 d2Var = d2.IML;
        boolean z16 = d2Var.f205294f || !zH1;
        d2Var.f205294f = z16;
        return z16;
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void reGenFpRsaKeyImpl(boolean z16, int i16, String str, VoidStringStringCallback voidStringStringCallback, VoidCallback voidCallback) {
        GenFingerPrintRsaKeyEvent genFingerPrintRsaKeyEvent = new GenFingerPrintRsaKeyEvent();
        genFingerPrintRsaKeyEvent.f51720h = null;
        af afVar = genFingerPrintRsaKeyEvent.f51719g;
        afVar.f212311a = z16;
        if (z16) {
            showProgress();
        }
        afVar.f212312b = i16;
        afVar.f212313c = str;
        genFingerPrintRsaKeyEvent.f181874d = new Runnable() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.6
            final /* synthetic */ VoidCallback val$fail;
            final /* synthetic */ GenFingerPrintRsaKeyEvent val$genRsaEvent;
            final /* synthetic */ VoidStringStringCallback val$success;

            public AnonymousClass6(GenFingerPrintRsaKeyEvent genFingerPrintRsaKeyEvent2, VoidStringStringCallback voidStringStringCallback2, VoidCallback voidCallback2) {
                genFingerPrintRsaKeyEvent = genFingerPrintRsaKeyEvent2;
                voidStringStringCallback = voidStringStringCallback2;
                voidCallback = voidCallback2;
            }

            @Override // java.lang.Runnable
            public void run() {
                m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback", null);
                bf bfVar = genFingerPrintRsaKeyEvent.f51720h;
                if (bfVar != null && bfVar.f212416a) {
                    m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result.isSuccess is true", null);
                    KindaFingerprintImpl.this.closeTipDialog();
                    VoidStringStringCallback voidStringStringCallback2 = voidStringStringCallback;
                    if (voidStringStringCallback2 != null) {
                        voidStringStringCallback2.call(bfVar.f212417b, bfVar.f212418c);
                        return;
                    }
                    return;
                }
                if (bfVar == null || bfVar.f212416a) {
                    m2.j(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result == null", null);
                    return;
                }
                m2.e(KindaFingerprintImpl.TAG, "GenFingerPrintRsaKeyEvent callback, result.isSuccess is false", null);
                KindaFingerprintImpl.this.closeTipDialog();
                VoidCallback voidCallback2 = voidCallback;
                if (voidCallback2 != null) {
                    voidCallback2.call();
                }
            }
        };
        genFingerPrintRsaKeyEvent2.b(Looper.getMainLooper());
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void releaseService() {
        new ReleaseFingerPrintAuthEvent().e();
        this.activetyListener.dead();
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void setNeedChangeAuthKey(boolean z16) {
        d2.IML.f205294f = z16;
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void showBioAuthViewImpl(String str, String str2, VoidStringBinaryCallback voidStringBinaryCallback, VoidCallback voidCallback, VoidCallback voidCallback2, VoidCallback voidCallback3) {
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void showFaceIdAuthDialogImpl(String str, VoidBinaryI32Callback voidBinaryI32Callback, VoidCallback voidCallback, VoidCallback voidCallback2) {
        m2.j(TAG, "showFaceIdAuthDialogImpl begin", null);
        d2.IML.f205292d = str;
        g0.INSTANCE.c(15817, 3);
        e1 e1Var = (e1) n0.c(e1.class);
        Bundle bundle = new Bundle();
        bundle.putInt("face_auth_scene", 1);
        ((j2) e1Var).aa((MMActivity) KindaContext.get(), new bq2.a() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.7
            final /* synthetic */ VoidCallback val$cancel;
            final /* synthetic */ VoidCallback val$fail;
            final /* synthetic */ VoidBinaryI32Callback val$success;

            public AnonymousClass7(VoidBinaryI32Callback voidBinaryI32Callback2, VoidCallback voidCallback3, VoidCallback voidCallback22) {
                voidBinaryI32Callback = voidBinaryI32Callback2;
                voidCallback = voidCallback3;
                voidCallback = voidCallback22;
            }

            @Override // bq2.a
            public void onAuthCancel() {
                m2.j(KindaFingerprintImpl.TAG, "face id auth cancel", null);
                VoidCallback voidCallback3 = voidCallback;
                if (voidCallback3 != null) {
                    voidCallback3.call();
                }
            }

            @Override // bq2.a
            public void onAuthFail(int i16) {
                m2.j(KindaFingerprintImpl.TAG, "face id auth fail: %s, %s", Integer.valueOf(i16), Integer.valueOf(KindaFingerprintImpl.this.identify_num));
                VoidCallback voidCallback3 = voidCallback;
                if (voidCallback3 != null) {
                    voidCallback3.call();
                }
                KindaFingerprintImpl.this.identify_num++;
            }

            @Override // bq2.a
            public void onAuthSuccess(int i16, int i17) {
                m2.j(KindaFingerprintImpl.TAG, "face id auth success", null);
                db dbVar = new db();
                dbVar.f397260d = true;
                dbVar.f397262f = "";
                dbVar.f397263g = "";
                dbVar.f397264h = ((a) j1.s(a.class)).x9();
                KindaFingerprintImpl kindaFingerprintImpl = KindaFingerprintImpl.this;
                int i18 = kindaFingerprintImpl.identify_num + 1;
                kindaFingerprintImpl.identify_num = i18;
                dbVar.f397261e = i18;
                try {
                    voidBinaryI32Callback.call(dbVar.toByteArray(), i16);
                } catch (IOException unused) {
                }
            }
        }, bundle);
    }

    public void showProgress() {
        Dialog dialog = this.tipDialog;
        if (dialog == null || !dialog.isShowing()) {
            Dialog dialog2 = this.tipDialog;
            if (dialog2 != null) {
                dialog2.dismiss();
            }
            if (KindaContext.get() != null) {
                this.tipDialog = b2.h(KindaContext.get(), false, new DialogInterface.OnCancelListener() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.10
                    public AnonymousClass10() {
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public void onCancel(DialogInterface dialogInterface) {
                        KindaFingerprintImpl.this.closeTipDialog();
                    }
                });
            } else {
                m2.e(TAG, "fingerprint loading error! KindaContext return null!!", null);
            }
        }
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public BioType supportBioType() {
        a aVar = this.mgr;
        if (aVar != null && aVar.H6() && !this.mgr.w2() && ((cq2.a) this.mgr).a()) {
            return BioType.FINGERPRINT;
        }
        a aVar2 = this.mgr;
        return (aVar2 == null || !aVar2.i6() || this.mgr.u() || !((cq2.a) this.mgr).b()) ? BioType.NONE : BioType.FACEID;
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void tryInitBiometricImpl(VoidCallback voidCallback) {
        a aVar = (a) j1.s(a.class);
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        l lVar = l.instance;
        boolean z16 = lVar.h() == 2;
        ((sg4.i) ((k) n0.c(k.class))).getClass();
        boolean z17 = lVar.h() == 3;
        cq2.a aVar2 = (cq2.a) aVar;
        if (!aVar2.b() && !aVar2.a() && !z16 && !z17) {
            m2.j(TAG, "not open biometric pay or biometric lock, not need init soter", null);
            voidCallback.call();
            return;
        }
        ((m) ((v90.i) n0.c(v90.i.class))).getClass();
        if (h.f276068a) {
            m2.j(TAG, "soter have init success", null);
            if (aVar2.type() == 2) {
                voidCallback.call();
                return;
            }
            u0 u0Var = t0.f344539d;
            AnonymousClass2 anonymousClass2 = new Runnable() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.2
                final /* synthetic */ VoidCallback val$initEndEvent;

                public AnonymousClass2(VoidCallback voidCallback2) {
                    voidCallback = voidCallback2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    m2.j(KindaFingerprintImpl.TAG, "soter wait, because not has prepare", null);
                    voidCallback.call();
                }
            };
            t0 t0Var = (t0) u0Var;
            t0Var.getClass();
            t0Var.z(anonymousClass2, 1000L, false);
            return;
        }
        if (((m) ((v90.i) n0.c(v90.i.class))).da() && !((m) ((v90.i) n0.c(v90.i.class))).aa()) {
            m2.j(TAG, "really not support soter", null);
            voidCallback2.call();
            return;
        }
        m2.j(TAG, "start tryInitBiometricImpl", null);
        boolean z18 = x8.f182599a;
        initStartTime = System.currentTimeMillis();
        initEndCallback = voidCallback2;
        u0 u0Var2 = t0.f344539d;
        AnonymousClass3 anonymousClass3 = new Runnable() { // from class: com.tencent.kinda.framework.app.KindaFingerprintImpl.3
            public AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (KindaFingerprintImpl.initEndCallback == null) {
                    m2.j(KindaFingerprintImpl.TAG, "init soter out time, but initEndEvent is null, normal case", null);
                    return;
                }
                m2.s(KindaFingerprintImpl.TAG, "init soter out time, call initEndEvent", null);
                KindaFingerprintImpl.initEndCallback.call();
                VoidCallback unused = KindaFingerprintImpl.initEndCallback = null;
            }
        };
        t0 t0Var2 = (t0) u0Var2;
        t0Var2.getClass();
        t0Var2.z(anonymousClass3, 4000L, false);
        onSoterInitListener.alive();
        ((m) ((v90.i) n0.c(v90.i.class))).getClass();
        h.a(true, true, null);
    }

    @Override // com.tencent.kinda.gen.KFingerprintService
    public void userCancel() {
        a aVar = this.mgr;
        if (aVar == null) {
            return;
        }
        aVar.userCancel();
    }
}
