package com.tencent.mm.plugin.appbrand.page;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class i4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81644d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f81645e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81646f;

    public i4(g3 g3Var, String str, boolean z16) {
        this.f81646f = g3Var;
        this.f81644d = str;
        this.f81645e = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        this.f81646f.z(this.f81644d, this.f81645e ? qd.AUTO_RE_LAUNCH : qd.RE_LAUNCH, null);
    }
}
