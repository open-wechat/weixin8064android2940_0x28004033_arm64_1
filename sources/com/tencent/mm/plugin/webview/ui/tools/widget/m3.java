package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class m3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177244d;

    /* renamed from: e */
    public final /* synthetic */ int f177245e;

    /* renamed from: f */
    public final /* synthetic */ o3 f177246f;

    public m3(o3 o3Var, String str, int i16) {
        this.f177246f = o3Var;
        this.f177244d = str;
        this.f177245e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177246f.f177313f.f177374g;
        if (mVar != null) {
            mVar.o0(this.f177244d, this.f177245e);
        }
    }
}
