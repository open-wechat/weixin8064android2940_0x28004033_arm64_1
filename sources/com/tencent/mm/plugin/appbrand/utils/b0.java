package com.tencent.mm.plugin.appbrand.utils;

import java.util.HashMap;
import java.util.List;

/* loaded from: classes6.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f85153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f85154e;

    public b0(String str, String str2) {
        this.f85153d = str;
        this.f85154e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f85153d;
        String str2 = this.f85154e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandLiveFileLoadHelper.javayhu", "doCallback url:%s, localPath:%s", str, str2);
        HashMap map = (HashMap) d0.f85166b;
        List list = (List) map.get(str);
        if (list == null || list.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.AppBrandLiveFileLoadHelper.javayhu", "doCallback callbacks nil", null);
            return;
        }
        for (int i16 = 0; i16 < list.size(); i16++) {
            ((c0) list.get(i16)).a(str2);
        }
        map.remove(str);
    }
}
