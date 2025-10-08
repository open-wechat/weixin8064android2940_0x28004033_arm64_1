package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkg$Info;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s f139259d;

    /* renamed from: e */
    public final /* synthetic */ String f139260e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, String str) {
        super(0);
        this.f139259d = sVar;
        this.f139260e = str;
    }

    @Override // di5.a
    public Object invoke() {
        s sVar = this.f139259d;
        sVar.getClass();
        String str = this.f139260e;
        h8 h8Var = new h8(str);
        if (!h8Var.a()) {
            m2.j("MicroMsg.MagicBrushPkgMergeDirReader", "guardedMergeModule readInfo file, customName:" + sVar.f139263a + ", pkgPath:" + str, null);
        }
        o oVar = new o(sVar);
        for (WxaPkg$Info wxaPkg$Info : h8Var.j()) {
            ConcurrentHashMap concurrentHashMap = sVar.f139265c;
            String fileName = wxaPkg$Info.f71029e;
            kotlin.jvm.internal.o.f(fileName, "fileName");
            a aVar = new a();
            aVar.f139214a = h8Var;
            aVar.f139215b = h8Var.b();
            aVar.f139216c = wxaPkg$Info.f71029e;
            aVar.f139217d = wxaPkg$Info.f71030f;
            aVar.f139218e = wxaPkg$Info.f71031g;
            oVar.invoke(aVar);
            concurrentHashMap.put(fileName, aVar);
        }
        return f0.f319900a;
    }
}
