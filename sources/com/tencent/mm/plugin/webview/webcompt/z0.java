package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.x3;
import gj4.j2;

/* loaded from: classes6.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f1 f177766d;

    /* renamed from: e */
    public final /* synthetic */ String f177767e;

    /* renamed from: f */
    public final /* synthetic */ di5.l f177768f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(f1 f1Var, String str, di5.l lVar) {
        super(0);
        this.f177766d = f1Var;
        this.f177767e = str;
        this.f177768f = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        gj4.m mVar = (gj4.m) this.f177766d.f177622a.get();
        if (mVar != null) {
            y0 y0Var = new y0(this.f177768f);
            boolean zE = x3.e();
            String str = this.f177767e;
            if (zE) {
                mVar.f247423a.evaluateJavascript(str, y0Var);
            } else {
                x3.h(new j2(mVar, str, y0Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
