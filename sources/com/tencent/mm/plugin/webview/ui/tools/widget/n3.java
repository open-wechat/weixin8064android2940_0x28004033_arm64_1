package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class n3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177276d;

    /* renamed from: e */
    public final /* synthetic */ int f177277e;

    /* renamed from: f */
    public final /* synthetic */ o3 f177278f;

    public n3(o3 o3Var, String str, int i16) {
        this.f177278f = o3Var;
        this.f177276d = str;
        this.f177277e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177278f.f177313f.f177374g;
        if (mVar != null) {
            mVar.n0(this.f177276d, this.f177277e);
        }
    }
}
