package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class k3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177199d;

    /* renamed from: e */
    public final /* synthetic */ int f177200e;

    /* renamed from: f */
    public final /* synthetic */ o3 f177201f;

    public k3(o3 o3Var, String str, int i16) {
        this.f177201f = o3Var;
        this.f177199d = str;
        this.f177200e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177201f.f177313f.f177374g;
        if (mVar != null) {
            mVar.N(this.f177199d, this.f177200e);
        }
    }
}
