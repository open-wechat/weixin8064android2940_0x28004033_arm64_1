package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f150453d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.plugin.scanner.model.a f150454e;

    /* renamed from: f */
    public final /* synthetic */ c0 f150455f;

    public z(c0 c0Var, String str, com.tencent.mm.plugin.scanner.model.a aVar) {
        this.f150455f = c0Var;
        this.f150453d = str;
        this.f150454e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/ProductGridPreference$ProductGridAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f150453d;
        com.tencent.mm.plugin.scanner.model.a aVar = this.f150454e;
        String str2 = aVar.f149466n;
        int i16 = aVar.f149453a;
        c0 c0Var = this.f150455f;
        rg0.j1.d().g(new com.tencent.mm.plugin.scanner.model.m0(str, str2, i16, str, c0Var.getCount(), 11294, aVar.f149460h, null));
        String str3 = this.f150453d;
        if (!x8.K0(str3)) {
            Intent intent = new Intent();
            intent.putExtra("key_Product_ID", str3);
            oq4.l.j(c0Var.f150184h.f186180d, "scanner", ".ui.ProductUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/ProductGridPreference$ProductGridAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
