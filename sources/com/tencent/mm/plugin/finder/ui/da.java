package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import dl.jx;

/* loaded from: classes.dex */
public final class da extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f121383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f121384e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(String str, String str2) {
        super(1);
        this.f121383d = str;
        this.f121384e = str2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderModifyNameUI", "click ".concat(it), null);
        String str2 = this.f121383d;
        if (str2 != null && (str = this.f121384e) != null) {
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = str2;
            jxVar.f213337b = str;
            startAppBrandUIFromOuterEvent.e();
        }
        return oh5.f0.f319900a;
    }
}
