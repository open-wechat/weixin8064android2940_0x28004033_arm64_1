package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class e1 implements com.tencent.mm.plugin.scanner.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f1 f128665a;

    public e1(f1 f1Var) {
        this.f128665a = f1Var;
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void a(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        f1 f1Var = this.f128665a;
        n1 n1Var = f1Var.f128668d;
        IListener iListener = n1.f128697q;
        n1Var.getClass();
        m2.j("MicroMsg.WebViewLongClickHelper", "showMultiCodeMaskView:" + arrayList2.size(), null);
        MultiCodeMaskView maskView = n1Var.f().getMaskView();
        if (maskView != null) {
            maskView.c(n1Var.d(), arrayList3, arrayList, arrayList2, n1Var.f().getWindow().getDecorView().getMeasuredHeight());
            maskView.setMMultiCodeMaskViewListener(new r0(n1Var));
        }
        com.tencent.mm.plugin.scanner.c0 c0Var = com.tencent.mm.plugin.scanner.c0.f149383a;
        c0Var.d(f1Var.f128668d.f128708k.longValue(), arrayList3.size(), arrayList.size(), 3, ((com.tencent.mm.plugin.webview.core.q0) f1Var.f128668d.f().getWebViewController()).f171928y);
        if (arrayList.size() > 1) {
            c0Var.b(f1Var.f128668d.f128708k.longValue(), 11, arrayList3, null, f1Var.f128668d.f128709l.longValue(), 1, f1Var.f128668d.d());
        }
    }

    @Override // com.tencent.mm.plugin.scanner.a0
    public void b(ImageQBarDataBean imageQBarDataBean, ArrayList arrayList) {
    }
}
