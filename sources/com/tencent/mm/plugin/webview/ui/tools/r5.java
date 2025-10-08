package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class r5 implements com.tencent.mm.plugin.scanner.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z4 f176657a;

    public r5(z4 z4Var) {
        this.f176657a = z4Var;
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void a(ArrayList arrayList, ImageQBarDataBean imageQBarDataBean, boolean z16) {
        z4 z4Var = this.f176657a;
        z4.e(z4Var, imageQBarDataBean);
        com.tencent.mm.plugin.scanner.c0.f149383a.b(z4Var.f177523k.longValue(), z16 ? 1 : 2, arrayList, imageQBarDataBean, z4Var.f177524l.longValue(), 1, z4Var.i());
        z4.b(z4Var, 4, imageQBarDataBean);
        z4Var.f177513a.clear();
    }

    @Override // com.tencent.mm.plugin.scanner.e0
    public void b(ArrayList arrayList) {
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        z4 z4Var = this.f176657a;
        c0Var.b(z4Var.f177523k.longValue(), 3, arrayList, null, z4Var.f177524l.longValue(), 1, z4Var.i());
        z4Var.f177513a.clear();
        z4.f177507t = false;
    }
}
