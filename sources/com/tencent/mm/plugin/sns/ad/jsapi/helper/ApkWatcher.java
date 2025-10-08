package com.tencent.mm.plugin.sns.ad.jsapi.helper;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import cs3.o0;
import ds3.a;
import ds3.b;
import ds3.c;
import ds3.d;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import pw3.p;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/sns/ad/jsapi/helper/ApkWatcher;", "Lcom/tencent/mm/plugin/sns/device/appstore/ApkInstalledWatcher;", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ApkWatcher extends ApkInstalledWatcher {

    /* renamed from: a */
    public final d f152999a;

    /* renamed from: b */
    public boolean f153000b;

    public ApkWatcher(d action) {
        o.g(action, "action");
        this.f152999a = action;
    }

    @Override // com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher
    public boolean a(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
            return false;
        }
        synchronized (((a) this.f152999a)) {
            SnsMethodCalculate.markStartTimeMs("onApkInstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
            try {
                m2.j("SnsAd.ApkWatcherManager", "the " + str + " is installed", null);
                c cVar = (c) ((LinkedHashMap) a.f215835e).get(str);
                if (cVar != null) {
                    SnsMethodCalculate.markStartTimeMs("getAction", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
                    SnsMethodCalculate.markEndTimeMs("getAction", "com.tencent.mm.plugin.sns.ad.jsapi.helper.InstallPkgData");
                    b bVar = cVar.f215841d;
                    if (bVar != null) {
                        ((o0) bVar).a(str);
                    }
                }
                a.f215834d.a(str);
            } catch (Throwable th6) {
                p.c("SnsAd.ApkWatcherManager", th6);
            }
            SnsMethodCalculate.markEndTimeMs("onApkInstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcherManager");
        }
        SnsMethodCalculate.markEndTimeMs("onAppInstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        return true;
    }

    @Override // com.tencent.mm.plugin.sns.device.appstore.ApkInstalledWatcher
    public boolean b(Context context, String str) {
        SnsMethodCalculate.markStartTimeMs("onAppUninstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        SnsMethodCalculate.markEndTimeMs("onAppUninstalled", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        return false;
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("register", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        try {
            if (!this.f153000b) {
                Context context = a3.f181960a;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
                intentFilter.addDataScheme("package");
                context.registerReceiver(this, intentFilter);
                this.f153000b = true;
            }
        } catch (Throwable th6) {
            p.c("ApkWatcher", th6);
        }
        SnsMethodCalculate.markEndTimeMs("register", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
    }

    public final void d() {
        SnsMethodCalculate.markStartTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
        try {
            if (this.f153000b) {
                a3.f181960a.unregisterReceiver(this);
                this.f153000b = false;
            }
        } catch (Throwable th6) {
            p.c("ApkWatcher", th6);
        }
        SnsMethodCalculate.markEndTimeMs("unregister", "com.tencent.mm.plugin.sns.ad.jsapi.helper.ApkWatcher");
    }
}
