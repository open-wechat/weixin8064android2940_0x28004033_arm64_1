package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.view.View;

/* loaded from: classes3.dex */
public class r4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f174580d;

    /* renamed from: e */
    public final /* synthetic */ a5 f174581e;

    public r4(a5 a5Var, View view) {
        this.f174581e = a5Var;
        this.f174580d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        a5 a5Var = this.f174581e;
        float[] fArr = a5Var.f174332o[0];
        View view = this.f174580d;
        fArr[0] = view.getY();
        float[][] fArr2 = a5Var.f174332o;
        fArr2[0][1] = 0.0f;
        fArr2[1][0] = view.getX();
        float[][] fArr3 = a5Var.f174332o;
        fArr3[1][1] = 0.0f;
        fArr3[2][0] = view.getMeasuredWidth();
        a5Var.f174332o[2][1] = view.getMeasuredWidth() + (a5Var.f174318a * 2);
        float[][] fArr4 = a5Var.f174332o;
        a5Var.getClass();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 0; i16 < fArr4.length; i16++) {
            for (int i17 = 0; i17 < fArr4[i16].length; i17++) {
                stringBuffer.append(String.format("[%d,%d]: %.2f,", Integer.valueOf(i16), Integer.valueOf(i17), Float.valueOf(fArr4[i16][i17])));
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.SosAnimatorBaseController", "printArray:" + stringBuffer.toString(), null);
    }
}
