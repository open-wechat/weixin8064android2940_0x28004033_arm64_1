package com.tencent.mm.plugin.multitalk.model;

import com.tencent.mm.autogen.events.RefreshMainUIMultitalkIconEvent;

/* loaded from: classes7.dex */
public class b2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f141085d;

    /* renamed from: e */
    public final /* synthetic */ d2 f141086e;

    public b2(d2 d2Var, String str) {
        this.f141086e = d2Var;
        this.f141085d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f141086e.da(this.f141085d);
        RefreshMainUIMultitalkIconEvent refreshMainUIMultitalkIconEvent = new RefreshMainUIMultitalkIconEvent();
        refreshMainUIMultitalkIconEvent.f52019g.f213782a = 2;
        refreshMainUIMultitalkIconEvent.e();
    }
}
