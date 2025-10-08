package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import java.util.HashSet;

/* loaded from: classes6.dex */
public final class ke {

    /* renamed from: a, reason: collision with root package name */
    public final String f81720a;

    /* renamed from: b, reason: collision with root package name */
    public String f81721b;

    /* renamed from: c, reason: collision with root package name */
    public int f81722c;

    public ke(Context context, h7 pageView, f3 actionSheetController) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        kotlin.jvm.internal.o.g(actionSheetController, "actionSheetController");
        this.f81720a = "MicroMsg.AppBrand.SupportRecentForwardController.ReportLogic#" + hashCode();
        this.f81721b = "";
        this.f81722c = 1;
        actionSheetController.f81381n = new ie(this);
        ((HashSet) actionSheetController.f81380m).add(new je(this, context));
    }

    public final void a(boolean z16) {
        int i16;
        if (z16) {
            i16 = this.f81721b.length() > 0 ? 3 : 2;
        } else {
            i16 = 4;
        }
        this.f81722c = i16;
        com.tencent.mm.sdk.platformtools.m2.j(this.f81720a, "doSomethingOnMenuClick, toUser: " + this.f81721b + ", exitType: " + this.f81722c, null);
    }
}
