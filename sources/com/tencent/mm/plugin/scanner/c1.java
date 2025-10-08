package com.tencent.mm.plugin.scanner;

import w80.e2;
import w80.f2;
import wq4.jg3;

/* loaded from: classes6.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ d1 f149384d;

    public c1(d1 d1Var) {
        this.f149384d = d1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        d1 d1Var = this.f149384d;
        ScanCodeSheetItemLogic scanCodeSheetItemLogic = d1Var.f149386e;
        jg3 jg3Var = scanCodeSheetItemLogic.f149310e;
        if (jg3Var == null || jg3Var == scanCodeSheetItemLogic.f149311f) {
            jg3 jg3Var2 = scanCodeSheetItemLogic.f149311f;
            scanCodeSheetItemLogic.f149310e = jg3Var2;
            ScanCodeSheetItemLogic.a(scanCodeSheetItemLogic, jg3Var2);
            e2 e2Var = d1Var.f149386e.f149312g;
            if (e2Var != null) {
                e2Var.a();
            }
            ScanCodeSheetItemLogic scanCodeSheetItemLogic2 = d1Var.f149386e;
            f2 f2Var = scanCodeSheetItemLogic2.f149313h;
            if (f2Var != null) {
                f2Var.B(d1Var.f149385d, scanCodeSheetItemLogic2.f149310e);
            }
        }
    }
}
