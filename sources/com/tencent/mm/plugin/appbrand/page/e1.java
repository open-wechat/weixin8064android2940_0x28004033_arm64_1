package com.tencent.mm.plugin.appbrand.page;

import java.io.IOException;
import java.util.HashMap;
import wq4.oa0;

/* loaded from: classes6.dex */
public class e1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81499d;

    public e1(String str) {
        this.f81499d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            String strT = com.tencent.mm.sdk.platformtools.r4.H("appbrand_profile_info_mmkv_name" + this.f81499d).t("appbrand_developer_service_info_key", "");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "textEncode:%s", strT);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strT)) {
                return;
            }
            oa0 oa0Var = (oa0) new oa0().parseFrom(pn5.a.a(strT));
            HashMap map = n1.f81799g;
            synchronized (map) {
                map.put(this.f81499d, oa0Var);
            }
        } catch (IOException unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandMenuHeaderDataHelper", "initDeveloperServiceInfo, encode error", null);
        }
    }
}
