package com.tencent.mm.plugin.topstory.ui.webview;

import nt0.kc;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f165218d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f165219e;

    public g0(l lVar, JSONObject jSONObject) {
        this.f165219e = lVar;
        this.f165218d = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        String string = this.f165218d.toString();
        l lVar = this.f165219e;
        b.a(lVar, "onSearchDataReady", string);
        o94.u.b(lVar.f165244g, "dataReady", kc.c());
    }
}
