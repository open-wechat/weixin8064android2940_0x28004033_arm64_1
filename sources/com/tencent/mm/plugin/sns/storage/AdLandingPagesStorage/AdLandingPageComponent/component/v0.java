package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.SnsAdNativePageLifecycleEvent;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI;
import com.tencent.mm.plugin.sns.ui.md;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class v0 extends a2 implements rx3.k {
    public static MMWebView E;
    public final Runnable A;
    public com.tencent.mm.ui.widget.dialog.r3 B;
    public final pw3.z C;
    public final di5.q D;

    /* renamed from: s, reason: collision with root package name */
    public MMWebView f155817s;

    /* renamed from: t, reason: collision with root package name */
    public yb0.r2 f155818t;

    /* renamed from: u, reason: collision with root package name */
    public volatile boolean f155819u;

    /* renamed from: v, reason: collision with root package name */
    public IListener f155820v;

    /* renamed from: w, reason: collision with root package name */
    public final String[] f155821w;

    /* renamed from: x, reason: collision with root package name */
    public volatile boolean f155822x;

    /* renamed from: y, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f155823y;

    /* renamed from: z, reason: collision with root package name */
    public final Runnable f155824z;

    public v0(Context context, nx3.d0 d0Var, ViewGroup viewGroup) {
        super(context, d0Var, viewGroup);
        this.f155819u = false;
        this.f155821w = new String[]{"weixin.qq.com", "wxs.qq.com", "h5.gdt.qq.com", "xj.gdt.qq.com", "test-xj.gdt.qq.com", "bricks.e.qq.com", "test.bricks.e.qq.com"};
        this.f155823y = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f155824z = new g1(this);
        this.A = new l1(this);
        this.B = null;
        this.C = new a1(this);
        this.D = new e1(this);
    }

    public static /* synthetic */ boolean L(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        boolean z16 = v0Var.f155822x;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        return z16;
    }

    public static /* synthetic */ MMWebView N(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        MMWebView mMWebView = v0Var.f155817s;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        return mMWebView;
    }

    public static void O(v0 v0Var) {
        ViewGroup viewGroup;
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("fixWebViewWhiteLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        MMWebView mMWebView = v0Var.f155817s;
        if (mMWebView != null && mMWebView.isAttachedToWindow() && (viewGroup = (ViewGroup) mMWebView.getChildAt(0)) != null && viewGroup.getChildCount() > 0) {
            viewGroup.setPadding(0, 0, 0, 0);
            View childAt = viewGroup.getChildAt(0);
            if (childAt != null) {
                childAt.requestLayout();
            }
        }
        SnsMethodCalculate.markEndTimeMs("fixWebViewWhiteLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public static void P(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        ((rd5.t0) rd5.t0.f344539d).B(new z0(v0Var));
        SnsMethodCalculate.markEndTimeMs("hideLoading", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public static /* synthetic */ void Q(v0 v0Var, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        v0Var.W(str, z16);
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public static /* synthetic */ void S(v0 v0Var, String str, String str2, Map map) {
        SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        v0Var.X(str, str2, map);
        SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public static /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 T(v0 v0Var) {
        SnsMethodCalculate.markStartTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        com.tencent.mm.ui.widget.dialog.r3 r3Var = v0Var.B;
        SnsMethodCalculate.markEndTimeMs("access$800", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        return r3Var;
    }

    public static void U(v0 v0Var, int i16) {
        MMWebView mMWebView;
        SnsMethodCalculate.markStartTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("onOwnerActivityLifeCycle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        IListener iListener = v0Var.f155820v;
        if (iListener != null) {
            iListener.dead();
            v0Var.f155820v = null;
        }
        if (5 == i16 && (mMWebView = v0Var.f155817s) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "onDestroy", null);
            mMWebView.setCleanOnDetached(true);
            try {
                mMWebView.P0();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "cleanUpClient exp=" + e16.toString(), null);
                pw3.p.c("AdLandingNewH5Comp cleanUpClient", e16);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onOwnerActivityLifeCycle", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        SnsMethodCalculate.markEndTimeMs("access$900", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public static void c0() {
        SnsMethodCalculate.markStartTimeMs("preloadWebView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "try preloadWebView sWebViewInstance= " + E, null);
        try {
            if (pw3.l0.p()) {
                ((rd5.t0) rd5.t0.f344539d).B(new f1());
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("preloadWebView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void D() {
        SnsMethodCalculate.markStartTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            nx3.d0 d0Var = this.f155307e;
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
        }
        this.f155313n.setLayoutParams(layoutParams);
        SnsMethodCalculate.markEndTimeMs("setPadding", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        super.H();
        SnsMethodCalculate.markStartTimeMs("requestWebViewLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        try {
            MMWebView mMWebView = this.f155817s;
            if (mMWebView != null) {
                mMWebView.postOnAnimation(this.A);
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("requestWebViewLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        super.I();
        nx3.v0 v0Var = (nx3.v0) w();
        if (v0Var != null && v0Var.f315235J) {
            this.f155823y.removeCallbacks(this.f155824z);
        }
        v();
        MMWebView mMWebView = this.f155817s;
        if (mMWebView != null && mMWebView.getParent() != null) {
            ((ViewGroup) mMWebView.getParent()).removeView(mMWebView);
            mMWebView.setTag(null);
            mMWebView.destroy();
        }
        this.f155819u = true;
        this.f155818t = null;
        this.f155313n = null;
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public final void V(String str) {
        String host;
        SnsMethodCalculate.markStartTimeMs("acquireDeviceInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        String url = this.f155817s.getUrl();
        SnsMethodCalculate.markStartTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        boolean z16 = true;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_ad_landing_page_form_device_id, 1) != 0 && !TextUtils.isEmpty(url) && (host = Uri.parse(url).getHost()) != null) {
            String[] strArr = this.f155821w;
            if (bv3.b0.g(strArr)) {
                for (String str2 : strArr) {
                    if (str2 != null && host.contains(str2)) {
                        SnsMethodCalculate.markEndTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                        break;
                    }
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("checkDeviceInfoUrlPermission", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        z16 = false;
        if (!z16) {
            d0(str, -2, "url permission denied", "");
            SnsMethodCalculate.markEndTimeMs("acquireDeviceInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            return;
        }
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        if (!pp4.u.h(this.f155306d, "android.permission.READ_PHONE_STATE")) {
            d0(str, -3, "system permission denied", "");
            SnsMethodCalculate.markEndTimeMs("acquireDeviceInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            return;
        }
        String strG = vn.w0.g(false);
        if (TextUtils.isEmpty(strG)) {
            d0(str, -1, "id is empty", "");
            SnsMethodCalculate.markEndTimeMs("acquireDeviceInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        } else {
            d0(str, 0, "ok", com.tencent.mm.sdk.platformtools.z2.a(strG));
            SnsMethodCalculate.markEndTimeMs("acquireDeviceInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        }
    }

    public final void W(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("callbackQRResultToJS", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "callbackQRResultToJS, isSucc=" + z16 + ", callbackId=" + str, null);
        ((rd5.t0) rd5.t0.f344539d).B(new x0(this, z16, str));
        SnsMethodCalculate.markEndTimeMs("callbackQRResultToJS", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void X(java.lang.String r16, java.lang.String r17, java.util.Map r18) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.v0.X(java.lang.String, java.lang.String, java.util.Map):void");
    }

    public final Method Y(Class cls) {
        Method method;
        SnsMethodCalculate.markStartTimeMs("findJsapiMethod", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        try {
            Method[] declaredMethods = cls.getDeclaredMethods();
            int length = declaredMethods.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i16];
                method.getReturnType();
                if (bv3.b0.d(method.getParameterTypes())) {
                    break;
                }
                i16++;
            }
            if (method == null) {
                try {
                    com.tencent.mm.sdk.platformtools.m2.s("AdLandingNewH5Comp", "there is no method satisfying the condition", null);
                } catch (Throwable unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "finding the js method occurs something exception", null);
                    SnsMethodCalculate.markEndTimeMs("findJsapiMethod", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                    return method;
                }
            }
        } catch (Throwable unused2) {
            method = null;
        }
        SnsMethodCalculate.markEndTimeMs("findJsapiMethod", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        return method;
    }

    public void Z(String str, JSONObject jSONObject) {
        String str2;
        String str3;
        View view;
        SnsMethodCalculate.markStartTimeMs("handleBindPhoneNumber", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        String phoneNumber = AdLandingPagesProxy.getInstance().getPhoneNumber();
        String strOptString = jSONObject.optString("requestName");
        String strOptString2 = jSONObject.optString("requestIconUrl");
        StringBuilder sb6 = new StringBuilder("handleBindPhoneNumber, phone.len=");
        sb6.append(phoneNumber == null ? 0 : phoneNumber.length());
        sb6.append(", name=");
        sb6.append(strOptString);
        sb6.append(", iconUrl=");
        sb6.append(strOptString2);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", sb6.toString(), null);
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            str2 = "handleBindPhoneNumber";
            str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp";
            HashMap map = new HashMap();
            map.put("ret", "-3");
            map.put("err_msg", "params error");
            X(str, "params error", map);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "handleBindPhoneNumber, params error", null);
        } else {
            SnsMethodCalculate.markStartTimeMs("showRequestPhoneNumDialog", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            Context context = this.f155306d;
            com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 0, 0, false);
            o3Var.f198538g.setBackgroundColor(context.getResources().getColor(R.color.aaw));
            View viewInflate = View.inflate(context, R.layout.coy, null);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.lzs);
            TextView textView = (TextView) viewInflate.findViewById(R.id.lzw);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.kuo);
            View viewFindViewById = viewInflate.findViewById(R.id.kup);
            str2 = "handleBindPhoneNumber";
            View viewFindViewById2 = viewInflate.findViewById(R.id.b3v);
            View viewFindViewById3 = viewInflate.findViewById(R.id.b3w);
            View viewFindViewById4 = viewInflate.findViewById(R.id.lzn);
            View viewFindViewById5 = viewInflate.findViewById(R.id.lzx);
            if (TextUtils.isEmpty(phoneNumber)) {
                view = viewFindViewById5;
                textView2.setVisibility(0);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView2.setTextColor(context.getResources().getColor(R.color.f36062tk));
                textView2.setText(context.getText(R.string.j8b));
            } else {
                view = viewFindViewById5;
                textView2.setVisibility(0);
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(0);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById, arrayList4.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(viewFindViewById2, arrayList5.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingNewH5Comp", "showRequestPhoneNumDialog", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                textView2.setText(phoneNumber);
            }
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strOptString == null) {
                strOptString = "";
            }
            textView.setText(strOptString);
            if (!TextUtils.isEmpty(strOptString2)) {
                wu0.f fVar = new wu0.f();
                fVar.f417282c = true;
                fVar.f417294o = R.raw.default_avatar_round;
                fVar.f417299t = true;
                vu0.a.b().h(strOptString2, imageView, fVar.a());
            }
            viewFindViewById4.setOnClickListener(new b1(this, o3Var, str));
            view.setOnClickListener(new c1(this, o3Var, phoneNumber, str));
            viewFindViewById3.setOnClickListener(new d1(this, o3Var, str));
            o3Var.j(viewInflate);
            o3Var.A();
            str3 = "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp";
            SnsMethodCalculate.markEndTimeMs("showRequestPhoneNumDialog", str3);
        }
        SnsMethodCalculate.markEndTimeMs(str2, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0146  */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a0(java.lang.String r24, int r25, int r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.v0.a0(java.lang.String, int, int, java.lang.String):void");
    }

    public final void b0(String str, JSONObject jSONObject) {
        String str2;
        boolean z16;
        String str3;
        String str4;
        Intent intent;
        SnsMethodCalculate.markStartTimeMs("openWeApp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        String strOptString = jSONObject.optString("weAppUserName");
        String strOptString2 = jSONObject.optString("weAppPath");
        String strOptString3 = jSONObject.optString(ProviderConstants.API_COLNAME_FEATURE_VERSION);
        Context context = this.f155306d;
        nx3.n0 n0VarS = s();
        String strX = x();
        SnsMethodCalculate.markStartTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
        if (TextUtils.isEmpty(strOptString) || n0VarS == null) {
            str2 = "openWeApp";
            com.tencent.mm.sdk.platformtools.m2.s("AdLandingPageH5Jumper", "the we app name is null or page data is null, Please check the input parameters!!!", null);
            SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
            z16 = false;
        } else {
            String strO = n0VarS.o();
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str5 = strO == null ? "" : strO;
            String strJ = n0VarS.j();
            String str6 = strJ == null ? "" : strJ;
            String strC = n0VarS.c();
            if (strC == null) {
                strC = "";
            }
            String strM = n0VarS.m();
            if (strM == null) {
                strM = "";
            }
            int iD = n0VarS.d();
            if ((context instanceof Activity) && iD == 2 && (intent = ((Activity) context).getIntent()) != null) {
                str2 = "openWeApp";
                String strL = com.tencent.mm.sdk.platformtools.c2.l(intent, "sns_landing_pages_sessionId");
                str3 = strL == null ? "" : strL;
                String strL2 = com.tencent.mm.sdk.platformtools.c2.l(intent, "sns_landing_pages_ad_buffer");
                if (strL2 == null) {
                    strL2 = "";
                }
                str4 = strL2;
            } else {
                str2 = "openWeApp";
                str3 = "";
                str4 = str3;
            }
            pw3.x0.q0(context, strOptString, strOptString2 == null ? "" : strOptString2, strOptString3 == null ? "" : strOptString3, strC, strM, String.format("%s:%s:%s:%s:%d:%s:%s:%d", str3, str4, strX == null ? "" : strX, String.valueOf(System.currentTimeMillis() / 1000), Integer.valueOf(iD), str5, str6, Integer.valueOf(n0VarS.l())), str5, 1084);
            SnsMethodCalculate.markEndTimeMs("jumpWeApp", "com.tencent.mm.plugin.sns.ad.utils.AdLandingPageH5Jumper");
            z16 = true;
        }
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(z16 ? 0 : -1));
        X(str, z16 ? "ok" : "fail", map);
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    public final void d0(String str, int i16, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("resultDeviceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        HashMap map = new HashMap();
        map.put("ret", Integer.valueOf(i16));
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        map.put(TPDownloadProxyEnum.USER_DEVICE_ID, str3);
        X(str, str2, map);
        SnsMethodCalculate.markEndTimeMs("resultDeviceId", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    @Override // rx3.k
    public void e(String str, String str2, Map map) {
        SnsMethodCalculate.markStartTimeMs("callJs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        X(str, str2, map);
        SnsMethodCalculate.markEndTimeMs("callJs", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void f() {
        SnsMethodCalculate.markStartTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        nx3.v0 v0Var = (nx3.v0) w();
        if (v0Var != null && v0Var.H != null && v0Var.f315133p == 2) {
            SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        } else {
            super.f();
            SnsMethodCalculate.markEndTimeMs("applyLayoutParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        }
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        this.f155819u = false;
        boolean z16 = pw3.l0.l0(iw1.c0.clicfg_sns_ad_disable_input_out_of_keyboard_landing_page, 0) == 1;
        MMWebView mMWebView = E;
        if (mMWebView != null) {
            this.f155817s = mMWebView;
            E = null;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 0);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "is preload webView, disableFixAdKeyboardLandingPage is " + z16, null);
        } else {
            com.tencent.mm.plugin.webview.ui.tools.widget.a2 a2Var = com.tencent.mm.plugin.webview.ui.tools.widget.z1.f177458a;
            Context context = this.f155306d;
            ((xb0.v2) a2Var).getClass();
            this.f155817s = com.tencent.mm.plugin.webview.ui.tools.widget.o4.a(context);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1911, 1);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "just new webView, disableFixAdKeyboardLandingPage is " + z16, null);
        }
        this.f155817s.setCleanOnDetached(false);
        this.f155817s.getSettings().k(true);
        this.f155817s.getSettings().s(-1);
        this.f155817s.getSettings().z(true);
        if (!z16) {
            os3.s.f322162a.b(this.f155817s, false);
        }
        nx3.v0 v0Var = (nx3.v0) w();
        if (v0Var != null && v0Var.f315235J) {
            this.f155817s.setAlpha(0.0f);
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f155817s, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.addListener(new h1(this));
        MMWebView mMWebView2 = this.f155817s;
        com.tencent.mm.plugin.webview.ui.tools.widget.v1 v1Var = com.tencent.mm.plugin.webview.ui.tools.widget.u1.f177401a;
        i1 i1Var = new i1(this, v0Var, objectAnimatorOfFloat);
        ((xb0.s2) v1Var).getClass();
        mMWebView2.setWebViewClient(new com.tencent.mm.plugin.webview.ui.tools.widget.v3(mMWebView2, false, i1Var, null));
        if (v0Var == null || v0Var.H == null || v0Var.f315133p != 2) {
            MMWebView mMWebView3 = this.f155817s;
            SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
            return mMWebView3;
        }
        j1 j1Var = new j1(this, this.f155306d);
        j1Var.addView(this.f155817s);
        ViewGroup.LayoutParams layoutParams = this.f155817s.getLayoutParams();
        layoutParams.width = -1;
        float fK = is4.a.k(this.f155306d);
        double d16 = v0Var.G;
        nx3.a1 a1Var = v0Var.H;
        layoutParams.height = (int) (fK - mx3.z0.o(d16, a1Var.f315107a, a1Var.f315108b, a1Var.f315109c));
        this.f155817s.setLayoutParams(layoutParams);
        Object obj = this.f155306d;
        if ((obj instanceof md) && (obj instanceof androidx.lifecycle.y)) {
            SnsAdNativeLandingPagesUI snsAdNativeLandingPagesUI = (SnsAdNativeLandingPagesUI) ((md) obj);
            snsAdNativeLandingPagesUI.getClass();
            SnsMethodCalculate.markStartTimeMs("getRootViewHeight", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            androidx.lifecycle.j0 j0Var = snsAdNativeLandingPagesUI.B2;
            SnsMethodCalculate.markEndTimeMs("getRootViewHeight", "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesUI");
            j0Var.observe((androidx.lifecycle.y) this.f155306d, new k1(this, v0Var));
        }
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        return j1Var;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() throws UnsupportedEncodingException {
        String strB;
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        nx3.v0 v0Var = (nx3.v0) w();
        if (v0Var != null) {
            v();
            MMWebView mMWebView = this.f155817s;
            if (mMWebView != null) {
                SnsMethodCalculate.markStartTimeMs("getUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                nx3.v0 v0Var2 = (nx3.v0) w();
                if (TextUtils.isEmpty(v0Var2.F)) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "final url empty", null);
                    strB = v0Var2.F;
                    SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                } else {
                    String strE = v0Var2.F;
                    String adWuid = AdLandingPagesProxy.getInstance().getAdWuid();
                    if (TextUtils.isEmpty(adWuid)) {
                        com.tencent.mm.sdk.platformtools.m2.e("AdLandingNewH5Comp", "AdWuidHelper, wuid is empty", null);
                    } else {
                        strE = pw3.x0.e(strE, "wuid", adWuid);
                    }
                    strB = pw3.x0.b(strE, s().o());
                    String strB2 = s().b();
                    if (!TextUtils.isEmpty(strB2)) {
                        strB = pw3.x0.e(strB, "adRewardParams", strB2);
                    }
                    if (v0Var2.f315133p == 1) {
                        String adVoteInfo = AdLandingPagesProxy.getInstance().getAdVoteInfo(v0Var2.F, s().o(), adWuid);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(adVoteInfo)) {
                            strB = strB + "&" + adVoteInfo;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingNewH5Comp", "final url=" + strB, null);
                    SnsMethodCalculate.markEndTimeMs("getUrl", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
                }
                mMWebView.loadUrl(strB);
                if (v0Var.f315235J) {
                    com.tencent.mm.sdk.platformtools.q3 q3Var = this.f155823y;
                    Runnable runnable = this.f155824z;
                    q3Var.removeCallbacks(runnable);
                    q3Var.postDelayed(runnable, 3000L);
                }
            }
        }
        SnsMethodCalculate.markStartTimeMs("ensureNativeActivityLifeCycleListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        try {
            if (this.f155820v == null) {
                final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
                IListener<SnsAdNativePageLifecycleEvent> iListener = new IListener<SnsAdNativePageLifecycleEvent>(b0Var) { // from class: com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$15
                    {
                        this.__eventId = 1181431009;
                    }

                    @Override // com.tencent.mm.sdk.event.IListener
                    public boolean callback(IEvent iEvent) {
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$15");
                        SnsAdNativePageLifecycleEvent snsAdNativePageLifecycleEvent = (SnsAdNativePageLifecycleEvent) iEvent;
                        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$15");
                        try {
                            v0.U(this.f155297d, snsAdNativePageLifecycleEvent.f52137g.f212659a);
                        } catch (Throwable unused) {
                        }
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$15");
                        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp$15");
                        return false;
                    }
                };
                this.f155820v = iListener;
                iListener.alive();
            }
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("ensureNativeActivityLifeCycleListener", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingNewH5Comp");
    }
}
