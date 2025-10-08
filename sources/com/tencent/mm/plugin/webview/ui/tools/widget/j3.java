package com.tencent.mm.plugin.webview.ui.tools.widget;

/* loaded from: classes6.dex */
public class j3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f177184d;

    /* renamed from: e */
    public final /* synthetic */ int f177185e;

    /* renamed from: f */
    public final /* synthetic */ o3 f177186f;

    public j3(o3 o3Var, String str, int i16) {
        this.f177186f = o3Var;
        this.f177184d = str;
        this.f177185e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f177186f.f177313f.f177374g;
        if (mVar != null) {
            mVar.O(this.f177184d, this.f177185e);
        }
    }
}
