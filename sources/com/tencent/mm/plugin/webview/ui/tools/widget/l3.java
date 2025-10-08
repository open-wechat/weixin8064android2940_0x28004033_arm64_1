package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class l3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177217d;

    /* renamed from: e */
    public final /* synthetic */ int f177218e;

    /* renamed from: f */
    public final /* synthetic */ o3 f177219f;

    public l3(o3 o3Var, String str, int i16) {
        this.f177219f = o3Var;
        this.f177217d = str;
        this.f177218e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177219f.f177313f.f177374g;
        if (mVar != null) {
            mVar.r0(this.f177217d, this.f177218e);
        }
    }
}
