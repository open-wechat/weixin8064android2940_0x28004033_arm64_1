package com.tencent.kinda.framework.module.impl;

import ah0.v;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.x;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.KindaContext;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.KThirdPayService;
import com.tencent.kinda.gen.VoidITransmitKvDataCallback;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.k;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.v9;
import com.unionpay.a;
import iw1.d0;
import iw1.e0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import mq4.p;
import org.json.JSONException;
import oy1.e;
import pd0.b;
import pd0.c;
import v55.c1;
import v55.y;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J0\u0010\r\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016R\u0016\u0010\u0011\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0016"}, d2 = {"Lcom/tencent/kinda/framework/module/impl/KindaThirdPayService;", "Lcom/tencent/kinda/gen/KThirdPayService;", "", "tn", "Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;", "resultCallback", "Loh5/f0;", "startYunShanFuPayImpl", "", "isYunShanFuAppInstalled", "requestUrl", "Lcom/tencent/kinda/gen/ITransmitKvData;", "extra", "startDcepPayImpl", "isDcepAppInstalled", "isSupportApplePay", k.NAME, "hasCallbacked", "Z", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaThirdPayService implements KThirdPayService {
    private static final int REQUEST_YUNSHANFU = 10;
    private static final String TAG = "MicroMsg.KindaThirdPayService";
    private boolean hasCallbacked;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"", "requestCode", "resultCode", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "data", "Loh5/f0;", "mmOnActivityResult", "(IILandroid/content/Intent;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.tencent.kinda.framework.module.impl.KindaThirdPayService$startYunShanFuPayImpl$1 */
    public static final class AnonymousClass1 implements v9 {
        final /* synthetic */ KindaThirdPayService$startYunShanFuPayImpl$observer$1 $observer;
        final /* synthetic */ VoidITransmitKvDataCallback $resultCallback;
        final /* synthetic */ Activity $topActivity;
        final /* synthetic */ KindaThirdPayService this$0;

        public AnonymousClass1(Activity activity, KindaThirdPayService$startYunShanFuPayImpl$observer$1 kindaThirdPayService$startYunShanFuPayImpl$observer$1, KindaThirdPayService kindaThirdPayService, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
            activity = activity;
            kindaThirdPayService$startYunShanFuPayImpl$observer$1 = kindaThirdPayService$startYunShanFuPayImpl$observer$1;
            kindaThirdPayService = kindaThirdPayService;
            voidITransmitKvDataCallback = voidITransmitKvDataCallback;
        }

        /* JADX WARN: Removed duplicated region for block: B:76:0x00bd  */
        @Override // com.tencent.mm.ui.qc
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void mmOnActivityResult(int r8, int r9, android.content.Intent r10) {
            /*
                r7 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "onActivityResult: "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r1 = ", "
                r0.append(r1)
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                java.lang.String r0 = "MicroMsg.KindaThirdPayService"
                r1 = 0
                com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r1)
                r9 = 10
                if (r8 != r9) goto Lc7
                android.app.Activity r8 = r1
                com.tencent.mm.ui.MMActivity r8 = (com.tencent.mm.ui.MMActivity) r8
                r8.mmSetOnActivityResultCallback(r1)
                android.app.Activity r8 = r1
                com.tencent.mm.ui.MMActivity r8 = (com.tencent.mm.ui.MMActivity) r8
                androidx.lifecycle.o r8 = r8.getLifecycle()
                com.tencent.kinda.framework.module.impl.KindaThirdPayService$startYunShanFuPayImpl$observer$1 r9 = r2
                r8.c(r9)
                com.tencent.kinda.gen.ITransmitKvData r8 = com.tencent.kinda.gen.ITransmitKvData.create()
                java.lang.String r9 = "ret_scene"
                r2 = 0
                r8.putInt(r9, r2)
                com.tencent.kinda.framework.module.impl.KindaThirdPayService r9 = r3
                r3 = 1
                com.tencent.kinda.framework.module.impl.KindaThirdPayService.access$setHasCallbacked$p(r9, r3)
                r9 = 2
                java.lang.String r4 = "ret"
                if (r10 != 0) goto L54
                r8.putInt(r4, r9)
                com.tencent.kinda.gen.VoidITransmitKvDataCallback r9 = r4
                if (r9 == 0) goto L53
                r9.call(r8)
            L53:
                return
            L54:
                android.os.Bundle r10 = r10.getExtras()
                kotlin.jvm.internal.o.d(r10)
                java.lang.String r5 = "pay_result"
                java.lang.String r10 = r10.getString(r5)
                if (r10 == 0) goto L6e
                java.lang.String r10 = r10.toLowerCase()
                java.lang.String r5 = "toLowerCase(...)"
                kotlin.jvm.internal.o.f(r10, r5)
                goto L6f
            L6e:
                r10 = r1
            L6f:
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "pay result: "
                r5.<init>(r6)
                r5.append(r10)
                java.lang.String r5 = r5.toString()
                com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r1)
                if (r10 == 0) goto Lbd
                int r0 = r10.hashCode()
                r1 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
                if (r0 == r1) goto Lb0
                r1 = -1367724422(0xffffffffae7a2e7a, float:-5.68847E-11)
                if (r0 == r1) goto La3
                r1 = 3135262(0x2fd71e, float:4.393438E-39)
                if (r0 == r1) goto L96
                goto Lbd
            L96:
                java.lang.String r0 = "fail"
                boolean r10 = r10.equals(r0)
                if (r10 != 0) goto L9f
                goto Lbd
            L9f:
                r8.putInt(r4, r3)
                goto Lc0
            La3:
                java.lang.String r0 = "cancel"
                boolean r10 = r10.equals(r0)
                if (r10 != 0) goto Lac
                goto Lbd
            Lac:
                r8.putInt(r4, r9)
                goto Lc0
            Lb0:
                java.lang.String r0 = "success"
                boolean r10 = r10.equals(r0)
                if (r10 == 0) goto Lbd
                r8.putInt(r4, r2)
                goto Lc0
            Lbd:
                r8.putInt(r4, r9)
            Lc0:
                com.tencent.kinda.gen.VoidITransmitKvDataCallback r9 = r4
                if (r9 == 0) goto Lc7
                r9.call(r8)
            Lc7:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.module.impl.KindaThirdPayService.AnonymousClass1.mmOnActivityResult(int, int, android.content.Intent):void");
        }
    }

    @Override // com.tencent.kinda.gen.KThirdPayService
    public boolean isDcepAppInstalled() {
        HashMap map = c.f326620a;
        return k1.f(a3.f181960a, "cn.gov.pbc.dcep");
    }

    @Override // com.tencent.kinda.gen.KThirdPayService
    public boolean isSupportApplePay() {
        return false;
    }

    @Override // com.tencent.kinda.gen.KThirdPayService
    public boolean isSupportNFC() {
        return ((p) n0.c(p.class)).isDeviceSupportNFC();
    }

    @Override // com.tencent.kinda.gen.KThirdPayService
    public boolean isYunShanFuAppInstalled() {
        if (!((e) ((e0) n0.c(e0.class))).Na(d0.clicfg_wechat_query_yunshanfu_installed_switch, false)) {
            return a.e(a3.f181960a);
        }
        m2.j(TAG, "wechat check isYunShanFuAppInstalled", null);
        return k1.f(a3.f181960a, "com.unionpay");
    }

    @Override // com.tencent.kinda.gen.KThirdPayService
    public void startDcepPayImpl(String str, String str2, ITransmitKvData iTransmitKvData, VoidITransmitKvDataCallback voidITransmitKvDataCallback) {
        HashMap map = c.f326620a;
        k1.f(a3.f181960a, "cn.gov.pbc.dcep");
        boolean z16 = true;
        if (str == null || str.length() == 0) {
            return;
        }
        if (str2 != null && str2.length() != 0) {
            z16 = false;
        }
        if (z16 || voidITransmitKvDataCallback == null) {
            return;
        }
        if (!k1.f(a3.f181960a, "cn.gov.pbc.dcep")) {
            m2.s("MicroMsg.DCEPHandler", "not installed decp app", null);
            return;
        }
        Uri uri = Uri.parse(str2);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        ComponentName componentNameResolveActivity = intent.resolveActivity(a3.f181960a.getPackageManager());
        if (componentNameResolveActivity == null || !o.b(componentNameResolveActivity.getPackageName(), "cn.gov.pbc.dcep")) {
            m2.s("MicroMsg.DCEPHandler", "can't find resolve activity: " + componentNameResolveActivity, null);
        }
        Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (!(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity)) {
            m2.s("MicroMsg.DCEPHandler", "current activity is not kinda activity: " + topOrUIPageFragmentActivity, null);
            return;
        }
        c.f326621b = new WeakReference(topOrUIPageFragmentActivity);
        ((MMFragmentActivity) topOrUIPageFragmentActivity).getLifecycle().a(new x(str, topOrUIPageFragmentActivity) { // from class: com.tencent.mm.framework.app.modal.DCEPHandler$startDCEPPay$observer$1

            /* renamed from: d */
            public boolean f64168d = true;

            /* renamed from: e */
            public final Runnable f64169e;

            /* renamed from: f */
            public final /* synthetic */ String f64170f;

            /* renamed from: g */
            public final /* synthetic */ Activity f64171g;

            public DCEPHandler$startDCEPPay$observer$1(String str3, Activity topOrUIPageFragmentActivity2) {
                this.f64170f = str3;
                this.f64171g = topOrUIPageFragmentActivity2;
                this.f64169e = new b(str3, topOrUIPageFragmentActivity2, this);
            }

            @l0(m.ON_DESTROY)
            public final void onActivityDestroy() {
                VoidITransmitKvDataCallback voidITransmitKvDataCallback2 = (VoidITransmitKvDataCallback) c.f326620a.remove(this.f64170f);
                if (voidITransmitKvDataCallback2 != null) {
                    m2.j("MicroMsg.DCEPHandler", "callback from destroy", null);
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putString("procSts", "0001");
                    iTransmitKvDataCreate.putInt("ret_scene", 2);
                    voidITransmitKvDataCallback2.call(iTransmitKvDataCreate);
                }
                Activity activity = this.f64171g;
                o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
                ((MMFragmentActivity) activity).getLifecycle().c(this);
            }

            @l0(m.ON_PAUSE)
            public final void onActivityPause() {
                m2.j("MicroMsg.DCEPHandler", "on pause", null);
                v.B(this.f64169e);
            }

            @l0(m.ON_RESUME)
            public final void onActivityResume() {
                m2.j("MicroMsg.DCEPHandler", "on resume " + this.f64168d, null);
                if (((UIPageFragmentActivity) this.f64171g).isFinishing()) {
                    return;
                }
                if (this.f64168d) {
                    this.f64168d = false;
                } else {
                    v.U(500L, this.f64169e);
                }
            }
        });
        ((UIPageFragmentActivity) topOrUIPageFragmentActivity2).mmSetOnActivityResultCallback(new pd0.a(str3));
        if (str3 != null) {
            c.f326620a.put(str3, voidITransmitKvDataCallback);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(topOrUIPageFragmentActivity2, arrayList.toArray(), "com/tencent/mm/framework/app/modal/DCEPHandler", "startDCEPPay", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        topOrUIPageFragmentActivity2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(topOrUIPageFragmentActivity2, "com/tencent/mm/framework/app/modal/DCEPHandler", "startDCEPPay", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/kinda/gen/VoidITransmitKvDataCallback;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [androidx.lifecycle.x, com.tencent.kinda.framework.module.impl.KindaThirdPayService$startYunShanFuPayImpl$observer$1] */
    @Override // com.tencent.kinda.gen.KThirdPayService
    public void startYunShanFuPayImpl(String str, final VoidITransmitKvDataCallback voidITransmitKvDataCallback) throws JSONException, PackageManager.NameNotFoundException, NumberFormatException {
        m2.j(TAG, "start yunshanfu " + str, null);
        final Activity topOrUIPageFragmentActivity = KindaContext.getTopOrUIPageFragmentActivity();
        if (!(topOrUIPageFragmentActivity instanceof UIPageFragmentActivity)) {
            m2.s(TAG, "current activity is not kinda activity", null);
        }
        ?? r16 = new x() { // from class: com.tencent.kinda.framework.module.impl.KindaThirdPayService$startYunShanFuPayImpl$observer$1
            private boolean firstResume = true;

            public final boolean getFirstResume() {
                return this.firstResume;
            }

            @l0(m.ON_DESTROY)
            public final void onActivityDestroy() {
                if (!this.hasCallbacked) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("ret", 2);
                    iTransmitKvDataCreate.putInt("ret_scene", 2);
                    VoidITransmitKvDataCallback voidITransmitKvDataCallback2 = voidITransmitKvDataCallback;
                    if (voidITransmitKvDataCallback2 != null) {
                        voidITransmitKvDataCallback2.call(iTransmitKvDataCreate);
                    }
                    this.hasCallbacked = true;
                }
                Activity activity = topOrUIPageFragmentActivity;
                o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity).getLifecycle().c(this);
            }

            @l0(m.ON_RESUME)
            public final void onActivityResume() {
                m2.j("MicroMsg.KindaThirdPayService", "on resume " + this.firstResume, null);
                if (topOrUIPageFragmentActivity.isFinishing()) {
                    return;
                }
                if (this.firstResume) {
                    this.firstResume = false;
                    return;
                }
                if (!this.hasCallbacked) {
                    ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                    iTransmitKvDataCreate.putInt("ret", 2);
                    iTransmitKvDataCreate.putInt("ret_scene", 1);
                    VoidITransmitKvDataCallback voidITransmitKvDataCallback2 = voidITransmitKvDataCallback;
                    if (voidITransmitKvDataCallback2 != null) {
                        voidITransmitKvDataCallback2.call(iTransmitKvDataCreate);
                    }
                    this.hasCallbacked = true;
                }
                Activity activity = topOrUIPageFragmentActivity;
                o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
                ((MMActivity) activity).getLifecycle().c(this);
            }

            public final void setFirstResume(boolean z16) {
                this.firstResume = z16;
            }
        };
        o.e(topOrUIPageFragmentActivity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        MMActivity mMActivity = (MMActivity) topOrUIPageFragmentActivity;
        mMActivity.getLifecycle().a(r16);
        mMActivity.mmSetOnActivityResultCallback(new v9() { // from class: com.tencent.kinda.framework.module.impl.KindaThirdPayService.startYunShanFuPayImpl.1
            final /* synthetic */ KindaThirdPayService$startYunShanFuPayImpl$observer$1 $observer;
            final /* synthetic */ VoidITransmitKvDataCallback $resultCallback;
            final /* synthetic */ Activity $topActivity;
            final /* synthetic */ KindaThirdPayService this$0;

            public AnonymousClass1(final Activity topOrUIPageFragmentActivity2, KindaThirdPayService$startYunShanFuPayImpl$observer$1 r162, final KindaThirdPayService this, final VoidITransmitKvDataCallback voidITransmitKvDataCallback2) {
                activity = topOrUIPageFragmentActivity2;
                kindaThirdPayService$startYunShanFuPayImpl$observer$1 = r162;
                kindaThirdPayService = this;
                voidITransmitKvDataCallback = voidITransmitKvDataCallback2;
            }

            @Override // com.tencent.mm.ui.qc
            public final void mmOnActivityResult(int v16, int v17, Intent v18) {
                /*
                    this = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "onActivityResult: "
                    r0.<init>(r1)
                    r0.append(r8)
                    java.lang.String r1 = ", "
                    r0.append(r1)
                    r0.append(r9)
                    java.lang.String r9 = r0.toString()
                    java.lang.String r0 = "MicroMsg.KindaThirdPayService"
                    r1 = 0
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r9, r1)
                    r9 = 10
                    if (r8 != r9) goto Lc7
                    android.app.Activity r8 = r1
                    com.tencent.mm.ui.MMActivity r8 = (com.tencent.mm.ui.MMActivity) r8
                    r8.mmSetOnActivityResultCallback(r1)
                    android.app.Activity r8 = r1
                    com.tencent.mm.ui.MMActivity r8 = (com.tencent.mm.ui.MMActivity) r8
                    androidx.lifecycle.o r8 = r8.getLifecycle()
                    com.tencent.kinda.framework.module.impl.KindaThirdPayService$startYunShanFuPayImpl$observer$1 r9 = r2
                    r8.c(r9)
                    com.tencent.kinda.gen.ITransmitKvData r8 = com.tencent.kinda.gen.ITransmitKvData.create()
                    java.lang.String r9 = "ret_scene"
                    r2 = 0
                    r8.putInt(r9, r2)
                    com.tencent.kinda.framework.module.impl.KindaThirdPayService r9 = r3
                    r3 = 1
                    com.tencent.kinda.framework.module.impl.KindaThirdPayService.access$setHasCallbacked$p(r9, r3)
                    r9 = 2
                    java.lang.String r4 = "ret"
                    if (r10 != 0) goto L54
                    r8.putInt(r4, r9)
                    com.tencent.kinda.gen.VoidITransmitKvDataCallback r9 = r4
                    if (r9 == 0) goto L53
                    r9.call(r8)
                L53:
                    return
                L54:
                    android.os.Bundle r10 = r10.getExtras()
                    kotlin.jvm.internal.o.d(r10)
                    java.lang.String r5 = "pay_result"
                    java.lang.String r10 = r10.getString(r5)
                    if (r10 == 0) goto L6e
                    java.lang.String r10 = r10.toLowerCase()
                    java.lang.String r5 = "toLowerCase(...)"
                    kotlin.jvm.internal.o.f(r10, r5)
                    goto L6f
                L6e:
                    r10 = r1
                L6f:
                    java.lang.StringBuilder r5 = new java.lang.StringBuilder
                    java.lang.String r6 = "pay result: "
                    r5.<init>(r6)
                    r5.append(r10)
                    java.lang.String r5 = r5.toString()
                    com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r1)
                    if (r10 == 0) goto Lbd
                    int r0 = r10.hashCode()
                    r1 = -1867169789(0xffffffff90b54003, float:-7.149054E-29)
                    if (r0 == r1) goto Lb0
                    r1 = -1367724422(0xffffffffae7a2e7a, float:-5.68847E-11)
                    if (r0 == r1) goto La3
                    r1 = 3135262(0x2fd71e, float:4.393438E-39)
                    if (r0 == r1) goto L96
                    goto Lbd
                L96:
                    java.lang.String r0 = "fail"
                    boolean r10 = r10.equals(r0)
                    if (r10 != 0) goto L9f
                    goto Lbd
                L9f:
                    r8.putInt(r4, r3)
                    goto Lc0
                La3:
                    java.lang.String r0 = "cancel"
                    boolean r10 = r10.equals(r0)
                    if (r10 != 0) goto Lac
                    goto Lbd
                Lac:
                    r8.putInt(r4, r9)
                    goto Lc0
                Lb0:
                    java.lang.String r0 = "success"
                    boolean r10 = r10.equals(r0)
                    if (r10 == 0) goto Lbd
                    r8.putInt(r4, r2)
                    goto Lc0
                Lbd:
                    r8.putInt(r4, r9)
                Lc0:
                    com.tencent.kinda.gen.VoidITransmitKvDataCallback r9 = r4
                    if (r9 == 0) goto Lc7
                    r9.call(r8)
                Lc7:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.module.impl.KindaThirdPayService.AnonymousClass1.mmOnActivityResult(int, int, android.content.Intent):void");
            }
        });
        String str2 = c1.f378898a.i(y.RepairerConfig_Pay_YSFDebugEnv_Int, 0) == 1 ? "01" : "00";
        boolean z16 = topOrUIPageFragmentActivity2 instanceof UIPageFragmentActivity;
        if (z16) {
            ((UIPageFragmentActivity) topOrUIPageFragmentActivity2).f64167u = true;
        }
        a.f(topOrUIPageFragmentActivity2, null, null, str, str2);
        if (z16) {
            ((UIPageFragmentActivity) topOrUIPageFragmentActivity2).f64167u = false;
        }
    }
}
