package com.tencent.mm.plugin.appbrand.appcache;

import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d9 implements h21.f1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f71113a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f71114b;

    public d9(e9 e9Var, String str, int i16) {
        this.f71113a = str;
        this.f71114b = i16;
    }

    @Override // h21.f1
    public void a(String str) {
        MMToClientEvent mMToClientEvent;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.WxaPkgPushingXmlHandler", "CommonConfigManager.getConfig config:%s", str);
        String str2 = this.f71113a;
        int i16 = this.f71114b;
        HashMap map = com.tencent.mm.plugin.appbrand.ipc.j0.f74000a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMToClientEventCenter", "notify appId:%s, type:%d, config:%s", str2, Integer.valueOf(i16), str);
        HashMap map2 = com.tencent.mm.plugin.appbrand.ipc.j0.f74000a;
        synchronized (map2) {
            mMToClientEvent = (MMToClientEvent) map2.get(str2);
        }
        if (mMToClientEvent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMToClientEventCenter", "notify fail!!! The MMToClientEvent isn't exist!!!", null);
            return;
        }
        synchronized (mMToClientEvent) {
            mMToClientEvent.f73967f = 3;
            mMToClientEvent.f73968g = str2;
            mMToClientEvent.f73969h = i16;
            mMToClientEvent.f73970i = str;
            mMToClientEvent.c();
        }
    }
}
