package com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host;

import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k0;
import com.tencent.mm.plugin.appbrand.service.c0;
import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class e implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k6 f80808d;

    /* renamed from: e */
    public final /* synthetic */ OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage f80809e;

    public e(k6 k6Var, OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage) {
        this.f80808d = k6Var;
        this.f80809e = onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = (c0) this.f80808d.f70473p;
        if (c0Var != null) {
            c cVar = new c();
            OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage = this.f80809e;
            cVar.s("appId", onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage.f80803f);
            String strName = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.b(onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage.f80804g).name();
            Locale ENGLISH = Locale.ENGLISH;
            o.f(ENGLISH, "ENGLISH");
            String lowerCase = strName.toLowerCase(ENGLISH);
            o.f(lowerCase, "toLowerCase(...)");
            cVar.s("envVersion", lowerCase);
            cVar.p(c0Var);
            cVar.m();
        }
        k0 k0Var = k0.f79429a;
        OnMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage2 = this.f80809e;
        k0Var.a(onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage2.f80803f, onMiniProgramRemovedNotify$OnMiniProgramRemovedIPCMessage2.f80804g);
    }
}
