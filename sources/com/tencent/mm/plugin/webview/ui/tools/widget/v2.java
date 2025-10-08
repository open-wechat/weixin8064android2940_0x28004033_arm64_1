package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.Map;

/* loaded from: classes6.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f177408d;

    /* renamed from: e */
    public final /* synthetic */ o3 f177409e;

    public v2(o3 o3Var, Map map) {
        this.f177409e = o3Var;
        this.f177408d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177409e.f177313f.f177374g;
        if (mVar != null) {
            mVar.p0(this.f177408d);
        }
    }
}
