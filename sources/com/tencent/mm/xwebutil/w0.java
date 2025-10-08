package com.tencent.mm.xwebutil;

import com.tencent.mm.autogen.events.XWebViewInitCompleteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.e1;

/* loaded from: classes6.dex */
public class w0 implements e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f201516a;

    public w0(e1 e1Var) {
        this.f201516a = e1Var;
    }

    @Override // com.tencent.xweb.e1
    public void a() {
        m2.j("XWeb.MM.XWebUtil", "onCoreInitFinished", null);
        XWebViewInitCompleteEvent xWebViewInitCompleteEvent = new XWebViewInitCompleteEvent();
        xWebViewInitCompleteEvent.f52349g.getClass();
        xWebViewInitCompleteEvent.e();
        e1 e1Var = this.f201516a;
        if (e1Var != null) {
            e1Var.a();
        }
    }

    @Override // com.tencent.xweb.e1
    public void b() {
        m2.j("XWeb.MM.XWebUtil", "onCoreInitFailed", null);
        XWebViewInitCompleteEvent xWebViewInitCompleteEvent = new XWebViewInitCompleteEvent();
        xWebViewInitCompleteEvent.f52349g.getClass();
        xWebViewInitCompleteEvent.e();
        e1 e1Var = this.f201516a;
        if (e1Var != null) {
            e1Var.b();
        }
    }
}
