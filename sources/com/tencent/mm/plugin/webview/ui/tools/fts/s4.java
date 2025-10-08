package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;

/* loaded from: classes3.dex */
public class s4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f174599d;

    /* renamed from: e */
    public final /* synthetic */ View f174600e;

    /* renamed from: f */
    public final /* synthetic */ a5 f174601f;

    public s4(a5 a5Var, View view, View view2) {
        this.f174601f = a5Var;
        this.f174599d = view;
        this.f174600e = view2;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f174601f;
        float[] fArr = a5Var.f174333p;
        View view = this.f174599d;
        fArr[0] = view.getY();
        a5Var.f174333p[1] = view.getY() - this.f174600e.getY();
        float[] fArr2 = a5Var.f174333p;
        a5Var.getClass();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < fArr2.length; i16++) {
            stringBuffer.append(String.format("[%d]: %.2f,", Integer.valueOf(i16), Float.valueOf(fArr2[i16])));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosAnimatorBaseController", "printArray:" + stringBuffer.toString(), null);
    }
}
