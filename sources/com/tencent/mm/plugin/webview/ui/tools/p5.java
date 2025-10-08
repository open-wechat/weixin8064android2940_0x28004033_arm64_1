package com.tencent.mm.plugin.webview.ui.tools;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class p5 implements com.tencent.mm.plugin.scanner.a0 {

    /* renamed from: a */
    public final /* synthetic */ q5 f176581a;

    public p5(q5 q5Var) {
        this.f176581a = q5Var;
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        q5 q5Var = this.f176581a;
        z4 z4Var = q5Var.f176618d;
        byte[] bArr = z4.f177505r;
        z4Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewLongClickHelper", "showMultiCodeMaskView:" + arrayList2.size(), null);
        MultiCodeMaskView multiCodeMaskViewD = z4Var.f177527o.d();
        if (multiCodeMaskViewD != null) {
            multiCodeMaskViewD.c(z4Var.i(), arrayList3, arrayList, arrayList2, z4Var.l().getWindow().getDecorView().getMeasuredHeight());
            multiCodeMaskViewD.setMMultiCodeMaskViewListener(new r5(z4Var));
        }
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        c0Var.d(q5Var.f176618d.f177523k.longValue(), arrayList3.size(), arrayList.size(), 3, q5Var.f176618d.f177527o.getController().f171928y);
        if (arrayList.size() > 1) {
            c0Var.b(q5Var.f176618d.f177523k.longValue(), 11, arrayList3, null, q5Var.f176618d.f177524l.longValue(), 1, q5Var.f176618d.i());
        }
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
        q5 q5Var = this.f176581a;
        z4.e(q5Var.f176618d, imageQBarDataBean);
        com.tencent.mm.plugin.scanner.c0.f149383a.b(q5Var.f176618d.f177523k.longValue(), 1, arrayList, imageQBarDataBean, q5Var.f176618d.f177524l.longValue(), 1, q5Var.f176618d.i());
        z4.b(q5Var.f176618d, 4, imageQBarDataBean);
        q5Var.f176618d.f177513a.clear();
    }
}
