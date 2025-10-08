package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.plugin.appbrand.launching.b6;
import com.tencent.mm.plugin.appbrand.launching.c6;
import com.tencent.mm.plugin.appbrand.launching.h6;
import com.tencent.mm.plugin.appbrand.launching.j6;
import com.tencent.mm.plugin.appbrand.launching.v6;
import com.tencent.mm.plugin.appbrand.service.j5;
import com.tencent.mm.plugin.appbrand.service.k5;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.plugin.appbrand.service.r5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.d4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public final class u0 extends bv4.w implements m5 {
    public static final u0 aa() {
        bv4.m mVarC = bv4.n0.c(m5.class);
        if (mVarC instanceof u0) {
            return (u0) mVarC;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void M7(String str, String str2, int i16) {
        new o(str, str2, null, i16, null, 16, null).p(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void Nb(List list) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        Iterator it = list.iterator();
        while (true) {
            boolean z16 = true;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (str != null && str.length() != 0) {
                z16 = false;
            }
            if (!z16) {
                try {
                    String queryParameter = Uri.parse(str).getQueryParameter(d4.COL_USERNAME);
                    if (da(queryParameter)) {
                        kotlin.jvm.internal.o.d(queryParameter);
                        linkedList.add(queryParameter);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        if (linkedList.size() > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1342, 1);
            m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchMallIndexWeAppLinks list.size:" + linkedList.size(), null);
            k1.f71462a.a(linkedList, h21.w0.WALLET_MALL_INDEX, f1.f71446d);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void Z4(List list, r5 r5Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        if ((r5Var == null ? -1 : r0.f71492a[r5Var.ordinal()]) == 1) {
            k1.f71462a.a(list, h21.w0.SNS_TIMELINE_AD, f1.f71446d);
            return;
        }
        m2.e("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchWxaAttrs invalid PRELOAD_SCENE:" + r5Var, null);
    }

    public final boolean da(String str) {
        return !(str == null || str.length() == 0) && d3.z3(str) && com.tencent.mm.plugin.appbrand.config.p.k(str);
    }

    public final void fa(String appId) {
        r4 r4VarA;
        String[] strArrB;
        kotlin.jvm.internal.o.g(appId, "appId");
        LinkedList linkedList = new LinkedList();
        String strConcat = "MicroMsg.AppBrand.PreDownloadServiceExportImpl.extendLifespanForPreDownloadedPkgs:".concat(appId);
        r4 r4VarA2 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA2 != null && (strArrB = r4VarA2.b()) != null) {
            for (String str : strArrB) {
                kotlin.jvm.internal.o.d(str);
                if (wk5.i0.w(str, strConcat, false)) {
                    linkedList.add(str);
                }
            }
        }
        if (linkedList.isEmpty() || (r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a()) == null) {
            return;
        }
        r4VarA.S((String[]) linkedList.toArray(new String[0]));
    }

    public final String ga(String str, int i16) {
        return "MicroMsg.AppBrand.PreDownloadServiceExportImpl.extendLifespanForPreDownloadedPkgs:" + str + ':' + i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void l4(String str, String str2, String str3, int i16) {
        new o(str, str2, str3, i16, null, 16, null).p(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void m4() {
        if (da("gh_8c10d2f0f25e@app")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1342, 4);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_prefetch_weapp_data_weishi_chat_item, false)) {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchChattingItemWeishiVideoFakeNative", null);
                k1.f71462a.a(ph5.b0.c("gh_8c10d2f0f25e@app"), h21.w0.CHATTING, f1.f71446d);
            }
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA != null) {
            r4VarA.C("MicroMsg.AppBrand.PreDownloadServiceExportImpl.CanRetryOnGetCodeSequenceNotChangedForScene:15", true);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void t7(String str, int i16) {
        String[] strArr = AppBrandGlobalSystemConfig.b().Q;
        if (strArr == null) {
            strArr = new String[0];
        }
        int length = strArr.length;
        for (int i17 = 0; i17 < length; i17++) {
            String str2 = strArr[i17];
            if (!(str2 == null || str2.length() == 0) && str2.equals(str)) {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "username[" + str + "] blacklist, just return", null);
                return;
            }
        }
        new o(str, null, null, i16, null, 16, null).p(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void u3(k5 request) {
        kotlin.jvm.internal.o.g(request, "request");
        o oVar = new o(request.f83527a, request.f83528b, request.f83530d, request.f83529c, request.f83531e);
        j5 j5Var = request.f83532f;
        if (j5Var != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(request.hashCode());
            sb6.append(':');
            boolean z16 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime());
            String string = sb6.toString();
            oVar.f71485x = string;
            d0 d0Var = d0.f71356a;
            kotlin.jvm.internal.o.d(string);
            if (!(string.length() == 0)) {
                d0.f71357b.put(string, new c0(string, j5Var));
            }
        }
        oVar.p(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void u4(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1342, 1);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_prefetch_weapp_data_mall_index_functions, true)) {
            m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchMallIndexWeAppV2 list.size:" + list.size(), null);
            k1.f71462a.a(list, h21.w0.WALLET_MALL_INDEX, f1.f71446d);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void z3(String str) {
        if (da(str)) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1342, 2);
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_android_appbrand_prefetch_weapp_data_chat_item, false)) {
                m2.j("MicroMsg.AppBrand.PreDownloadServiceExportImpl", "triggerPrefetchChattingItemAppBrandPiece username:" + str, null);
                k1 k1Var = k1.f71462a;
                kotlin.jvm.internal.o.d(str);
                k1Var.a(ph5.b0.c(str), h21.w0.CHATTING, f1.f71446d);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.service.m5
    public void z8(String str, String str2, int i16) {
        h6 h6Var = v6.f80392a;
        j6 j6Var = new j6(i16, str, str2);
        h6Var.getClass();
        c6 c6Var = new c6(j6Var, new b6(j6Var));
        Map map = h6.f79770b;
        if (map instanceof ConcurrentHashMap) {
            c6Var.invoke();
        } else {
            synchronized (map) {
                c6Var.invoke();
            }
        }
    }
}
