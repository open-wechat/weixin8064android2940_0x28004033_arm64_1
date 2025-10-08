package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes6.dex */
public class zc implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a */
    public final /* synthetic */ wc f79041a;

    public zc(wc wcVar) {
        this.f79041a = wcVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "fav localPath:%s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        com.tencent.mm.ipcinvoker.d0.d(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(str), md.class, new yc(this));
    }
}
