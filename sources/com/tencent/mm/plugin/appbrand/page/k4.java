package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class k4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81707d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f81708e;

    public k4(g3 g3Var, String str) {
        this.f81708e = g3Var;
        this.f81707d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f81708e.z(this.f81707d, qd.SWITCH_TAB, null);
    }
}
