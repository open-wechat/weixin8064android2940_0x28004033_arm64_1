package com.tencent.mm.plugin.webview.luggage;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public class w3 {

    /* renamed from: a */
    public String f172628a;

    /* renamed from: b */
    public byte[] f172629b;

    /* renamed from: c */
    public int f172630c;

    /* renamed from: d */
    public int f172631d;

    /* renamed from: e */
    public com.tencent.xweb.d1 f172632e;

    /* renamed from: f */
    public com.tencent.xweb.d1 f172633f;

    /* renamed from: g */
    public vk4.s f172634g;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.i1 f172635h;

    /* renamed from: i */
    public final w80.g2 f172636i;

    /* renamed from: j */
    public e0 f172637j;

    /* renamed from: k */
    public final vk4.r f172638k = new g3(this);

    /* renamed from: l */
    public final com.tencent.mm.ui.widget.snackbar.g f172639l = new i3(this);

    public w3(e0 e0Var) {
        this.f172637j = e0Var;
        e0Var.f172146p.setOnLongClickListener(new m3(this));
        w80.n2 n2Var = (w80.n2) bv4.n0.c(w80.n2.class);
        Context context = e0Var.f443406d;
        j3 j3Var = new j3(this);
        ((v80.q2) n2Var).getClass();
        this.f172636i = new ScanCodeSheetItemLogic(context, j3Var);
    }

    public final boolean a() {
        IPCBoolean iPCBoolean;
        e0 e0Var = this.f172637j;
        return e0Var.f172144J.e(e0Var.u()).a() && (iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.d0.f(z9.f182649a, null, q3.class)) != null && iPCBoolean.f64400d;
    }

    public final boolean b(String str) {
        if (this.f172635h == null) {
            this.f172635h = new com.tencent.mm.ui.widget.dialog.i1(this.f172637j.f443406d, 1, false);
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f172635h;
        i1Var.f198461i = new n3(this);
        i1Var.f198469q = new o3(this, str);
        i1Var.p(new a3(this));
        if (!((Activity) this.f172637j.f443406d).isFinishing()) {
            this.f172635h.u();
        }
        return this.f172635h.i();
    }

    public final boolean c(com.tencent.xweb.d1 d1Var) {
        boolean zB = b(d1Var.f204229b);
        if (x8.K0(this.f172628a) && a()) {
            this.f172633f = d1Var;
            vk4.s sVar = new vk4.s();
            this.f172634g = sVar;
            sVar.a(this.f172637j.f172146p, this.f172638k);
        }
        return zB;
    }

    public final boolean d(com.tencent.xweb.d1 d1Var) {
        boolean zB = b(d1Var.f204229b);
        if (x8.K0(this.f172628a) && a()) {
            this.f172632e = d1Var;
            vk4.s sVar = new vk4.s();
            this.f172634g = sVar;
            sVar.a(this.f172637j.f172146p, this.f172638k);
        }
        return zB;
    }
}
