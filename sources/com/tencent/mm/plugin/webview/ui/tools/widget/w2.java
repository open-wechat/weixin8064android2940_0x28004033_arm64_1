package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.Map;

/* loaded from: classes6.dex */
public class w2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Map f177418d;

    /* renamed from: e */
    public final /* synthetic */ o3 f177419e;

    public w2(o3 o3Var, Map map) {
        this.f177419e = o3Var;
        this.f177418d = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177419e.f177313f.f177374g;
        if (mVar != null) {
            mVar.q0(this.f177418d);
        }
    }
}
