package com.tencent.mm.plugin.scanner;

import com.tencent.mm.sdk.platformtools.m2;
import w80.e2;
import w80.f2;
import wq4.jg3;

/* loaded from: classes6.dex */
public class a1 implements e65.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f149321a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScanCodeSheetItemLogic f149322b;

    public a1(ScanCodeSheetItemLogic scanCodeSheetItemLogic, String str) {
        this.f149322b = scanCodeSheetItemLogic;
        this.f149321a = str;
    }

    @Override // e65.f
    public void a(Object obj) {
        jg3 jg3Var = (jg3) obj;
        if (jg3Var == null) {
            return;
        }
        ScanCodeSheetItemLogic scanCodeSheetItemLogic = this.f149322b;
        if (scanCodeSheetItemLogic.f149310e == scanCodeSheetItemLogic.f149311f) {
            m2.j("MicroMsg.ScanCodeSheetItemLogic", "net call back after 1s", null);
            return;
        }
        if (!scanCodeSheetItemLogic.f149317o) {
            m2.j("MicroMsg.ScanCodeSheetItemLogic", "enableCallback false", null);
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.ScanCodeSheetItemLogic");
        ScanCodeSheetItemLogic scanCodeSheetItemLogic2 = this.f149322b;
        scanCodeSheetItemLogic2.f149310e = jg3Var;
        ScanCodeSheetItemLogic.a(scanCodeSheetItemLogic2, jg3Var);
        this.f149322b.f149315m.put(this.f149321a, jg3Var);
        e2 e2Var = this.f149322b.f149312g;
        if (e2Var != null) {
            e2Var.a();
        }
        ScanCodeSheetItemLogic scanCodeSheetItemLogic3 = this.f149322b;
        f2 f2Var = scanCodeSheetItemLogic3.f149313h;
        if (f2Var != null) {
            f2Var.B(this.f149321a, scanCodeSheetItemLogic3.f149310e);
        }
    }
}
