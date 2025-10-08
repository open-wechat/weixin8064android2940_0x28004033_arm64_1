package com.tencent.mm.plugin.appbrand.video.player.thumb;

import android.content.Context;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.api.TPPlayerMgr;
import com.tencent.thumbplayer.config.TPPlayerConfig;
import com.tencent.thumbplayer.core.downloadproxy.api.ITPDownloadProxy;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDLProxyInitParam;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyFactory;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyHelper;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import wk5.i0;
import wk5.n0;

/* loaded from: classes14.dex */
public final class o {

    /* renamed from: a */
    public static final o f85643a = new o();

    /* renamed from: b */
    public static final AtomicBoolean f85644b = new AtomicBoolean(false);

    static {
        oh5.h.a(n.f85642d);
    }

    public final String a(String str) {
        String string;
        if (str != null) {
            try {
                Uri uri = Uri.parse(str);
                String query = uri.getQuery();
                if (query == null || n0.K(query)) {
                    string = str;
                } else {
                    String queryParameter = uri.getQueryParameter(TPReportKeys.Common.COMMON_VID);
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    String queryParameter2 = uri.getQueryParameter("format_id");
                    if (queryParameter2 == null) {
                        queryParameter2 = "";
                    }
                    if (n0.K(queryParameter) && n0.K(queryParameter2)) {
                        string = str;
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        String query2 = uri.getQuery();
                        kotlin.jvm.internal.o.d(query2);
                        sb6.append(i0.r(str, query2, "", false));
                        sb6.append(queryParameter);
                        sb6.append('_');
                        sb6.append(queryParameter2);
                        string = sb6.toString();
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrand.ThumbPlayerInitLogic", "getFileIdFromVideoUrl  error: " + e16.getMessage(), null);
                return "";
            }
        } else {
            string = "";
        }
        byte[] bytes = string.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        String strG = rj.k.g(bytes);
        m2.j("MicroMsg.AppBrand.ThumbPlayerInitLogic", "getFileIdFromVideoUrl: newUrl: " + string + "   url:" + str + "  fileId:" + strG, null);
        kotlin.jvm.internal.o.d(strG);
        return strG;
    }

    public final long b(String str) {
        boolean z16;
        if (str != null) {
            try {
                z16 = n0.K(str);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrand.ThumbPlayerInitLogic", e16, "", new Object[0]);
                return 0L;
            }
        }
        if (z16) {
            return 0L;
        }
        return c().q(str, 0L);
    }

    public final y3 c() {
        r4 r4VarH = r4.H("ttplayer_preload_file");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return new y3(r4VarH, 1800L);
    }

    public final void d(Context context, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        if (f85644b.compareAndSet(false, true)) {
            TPPlayerMgr.setOnLogListener(new m());
            TPPlayerMgr.initSdk(context.getApplicationContext(), "60303", 1);
            TPPlayerMgr.setProxyEnable(true);
            TPPlayerMgr.setProxyServiceType(100);
            TPDownloadProxyHelper.setUseService(false);
            Context applicationContext = context.getApplicationContext();
            kotlin.jvm.internal.o.f(applicationContext, "getApplicationContext(...)");
            String strA = l.a();
            ITPDownloadProxy tPDownloadProxy = TPDownloadProxyFactory.getTPDownloadProxy(100);
            r6 r6Var = new r6(vj0.b.D(), "ThumbVideoCache/TPDownload");
            w6.v(r6Var.o());
            r6 r6Var2 = new r6(r6Var, strA);
            w6.v(r6Var2.o());
            String strO = new r6(r6Var2, "cache").o();
            w6.v(strO);
            String strI = w6.i(strO, true);
            String strO2 = new r6(r6Var2, "data").o();
            w6.v(strO2);
            String strI2 = w6.i(strO2, true);
            JSONObject jSONObject = new JSONObject();
            if (z16) {
                try {
                    jSONObject.put("VodCacheEnable", true);
                    jSONObject.put("MemoryAjustInterval", Integer.MAX_VALUE);
                } catch (Exception unused) {
                }
            }
            jSONObject.put("EnableOnlyHttpsUseCurl", false);
            if (z17) {
                jSONObject.put("key_localserver_buffer_size", 524288L);
                jSONObject.put("key_localserver_send_socket_buffer_size", 131072L);
            }
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            tPDownloadProxy.init(applicationContext, new TPDLProxyInitParam(TPPlayerConfig.getPlatform(), TPPlayerConfig.getAppVersionName(applicationContext), TPPlayerConfig.getGuid(), strI, strI2, string));
            if (z16) {
                tPDownloadProxy.setUserData(TPDownloadProxyEnum.USER_MAX_USE_MEMORY_MB, 5);
            }
            tPDownloadProxy.setMaxStorageSizeMB(512L);
        }
    }

    public final void e(String str, long j16) {
        try {
            String strA = a(str);
            if (n0.K(strA)) {
                return;
            }
            ((r4) c().i()).y(strA, j16);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrand.ThumbPlayerInitLogic", e16, "", new Object[0]);
        }
    }
}
