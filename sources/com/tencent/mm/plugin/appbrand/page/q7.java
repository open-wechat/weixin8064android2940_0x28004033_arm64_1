package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class q7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f81934d;

    public q7(h7 h7Var) {
        this.f81934d = h7Var;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPageViewWC", "customActionBarIfNeed toSinglePageModeActionBar", null);
        this.f81934d.r2();
    }
}
