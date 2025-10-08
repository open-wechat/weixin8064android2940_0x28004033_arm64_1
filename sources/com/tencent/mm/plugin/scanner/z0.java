package com.tencent.mm.plugin.scanner;

import w80.e2;
import wq4.jg3;

/* loaded from: classes6.dex */
public class z0 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f150668a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e2 f150669b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ScanCodeSheetItemLogic f150670c;

    public z0(ScanCodeSheetItemLogic scanCodeSheetItemLogic, String str, e2 e2Var) {
        this.f150670c = scanCodeSheetItemLogic;
        this.f150668a = str;
        this.f150669b = e2Var;
    }

    @Override // e65.f
    public void a(Object obj) {
        jg3 jg3Var = (jg3) obj;
        if (jg3Var == null) {
            return;
        }
        ScanCodeSheetItemLogic scanCodeSheetItemLogic = this.f150670c;
        scanCodeSheetItemLogic.f149310e = jg3Var;
        ScanCodeSheetItemLogic.a(scanCodeSheetItemLogic, jg3Var);
        scanCodeSheetItemLogic.f149315m.put(this.f150668a, jg3Var);
        e2 e2Var = this.f150669b;
        if (e2Var != null) {
            e2Var.a();
        }
    }
}
