package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;
import wq4.kc2;

/* loaded from: classes.dex */
public final class h3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kc2 f121628d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(kc2 kc2Var) {
        super(1);
        this.f121628d = kc2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String text = (String) obj;
        kotlin.jvm.internal.o.g(text, "text");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "click ".concat(text), null);
        kc2 kc2Var = this.f121628d;
        String string = kc2Var.getString(3);
        String string2 = kc2Var.getString(2);
        if (string != null && string2 != null) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = string;
            jxVar.f213337b = string2;
            startAppBrandUIFromOuterEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
