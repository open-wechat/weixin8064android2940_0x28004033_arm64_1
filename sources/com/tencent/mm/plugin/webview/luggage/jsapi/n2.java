package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f172368d;

    /* renamed from: e */
    public final /* synthetic */ zc.b f172369e;

    /* renamed from: f */
    public final /* synthetic */ String f172370f;

    /* renamed from: g */
    public final /* synthetic */ Bundle f172371g;

    public n2(o2 o2Var, boolean z16, zc.b bVar, String str, Bundle bundle) {
        this.f172368d = z16;
        this.f172369e = bVar;
        this.f172370f = str;
        this.f172371g = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f172368d;
        Bundle bundle = this.f172371g;
        String str = this.f172370f;
        zc.b bVar = this.f172369e;
        if (!z16) {
            ((zc.u) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443408f).f443449a.g(str, bundle);
            return;
        }
        zc.w wVar = ((zc.u) ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443408f).f443449a;
        zc.v vVar = wVar.f443459d;
        zc.k kVar = vVar.size() == 0 ? null : (zc.k) vVar.pop();
        if (kVar != null) {
            wVar.j(kVar);
        }
        wVar.h(str, bundle, false);
    }
}
