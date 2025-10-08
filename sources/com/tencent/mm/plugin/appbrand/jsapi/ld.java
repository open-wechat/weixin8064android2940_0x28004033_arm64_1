package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;

/* loaded from: classes6.dex */
public class ld implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wc f76702a;

    public ld(wc wcVar) {
        this.f76702a = wcVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "saveToSDCard localPath:%s", str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        j70.o oVar = (j70.o) bv4.n0.c(j70.o.class);
        Context context = this.f76702a.f78794c.getContext();
        ((i70.e) oVar).getClass();
        com.tencent.mm.pluginsdk.ui.tools.g7.a(str, context);
    }
}
