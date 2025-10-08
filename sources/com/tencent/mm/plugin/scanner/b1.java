package com.tencent.mm.plugin.scanner;

import java.util.HashMap;
import w80.e2;
import w80.f2;
import wq4.jg3;

/* loaded from: classes6.dex */
public class b1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f149340a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanCodeSheetItemLogic f149341b;

    public b1(ScanCodeSheetItemLogic scanCodeSheetItemLogic, String str) {
        this.f149341b = scanCodeSheetItemLogic;
        this.f149340a = str;
    }

    @Override // e65.f
    public void a(Object obj) {
        jg3 jg3Var = (jg3) obj;
        if (jg3Var == null) {
            return;
        }
        ScanCodeSheetItemLogic scanCodeSheetItemLogic = this.f149341b;
        scanCodeSheetItemLogic.f149310e = jg3Var;
        ScanCodeSheetItemLogic.a(scanCodeSheetItemLogic, jg3Var);
        HashMap map = scanCodeSheetItemLogic.f149315m;
        String str = this.f149340a;
        map.put(str, jg3Var);
        e2 e2Var = scanCodeSheetItemLogic.f149312g;
        if (e2Var != null) {
            e2Var.a();
        }
        f2 f2Var = scanCodeSheetItemLogic.f149313h;
        if (f2Var != null) {
            f2Var.B(str, scanCodeSheetItemLogic.f149310e);
        }
    }
}
