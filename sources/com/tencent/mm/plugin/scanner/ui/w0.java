package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class w0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ go3.e3 f150322d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProductUI f150323e;

    public w0(ProductUI productUI, go3.e3 e3Var) {
        this.f150323e = productUI;
        this.f150322d = e3Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ProductUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        go3.e3 e3Var = this.f150322d;
        String str = e3Var.field_introlink;
        int i16 = ProductUI.T;
        ProductUI productUI = this.f150323e;
        productUI.O6(CodecError.CONFIG_SURFACE_NULL, str);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", e3Var.field_introlink);
        int i17 = productUI.f149976t;
        intent.putExtra("geta8key_scene", i17 == 4 ? 11 : i17 == 3 ? 12 : 0);
        oq4.l.j(productUI.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ProductUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
