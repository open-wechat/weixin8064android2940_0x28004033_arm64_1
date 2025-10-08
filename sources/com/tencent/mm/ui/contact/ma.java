package com.tencent.mm.ui.contact;

import android.content.Intent;
import com.tencent.mm.ui.contact.SelectContactUI;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public class ma implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f194082d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f194083e;

    public ma(SelectContactUI selectContactUI, ArrayList arrayList, SelectContactUI.AnonymousClass1 anonymousClass1) {
        this.f194082d = new WeakReference(selectContactUI);
        this.f194083e = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        SelectContactUI selectContactUI = (SelectContactUI) this.f194082d.get();
        if (selectContactUI == null) {
            return;
        }
        String strS = nt0.w1.s();
        ArrayList<String> arrayList = this.f194083e;
        Iterator<String> it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            String next = it.next();
            i16 += com.tencent.mm.storage.d3.E4(next) ? 1 : 0;
            d30.o0 o0Var = new d30.o0();
            o0Var.f207679a = 4;
            String stringExtra = selectContactUI.getIntent().getStringExtra("shareImagePath");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            String str = stringExtra == null ? "" : stringExtra;
            String str2 = strS == null ? "" : strS;
            if (next == null) {
                next = "";
            }
            k30.g gVar = new k30.g(str, 0, str2, next, o0Var);
            gVar.f285961i = "select_contact_ui_send_img";
            ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
        }
        selectContactUI.D.dismiss();
        Intent intent = new Intent();
        intent.putStringArrayListExtra("Select_Contact", arrayList);
        selectContactUI.setResult(-1, intent);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11048, 1, Integer.valueOf(arrayList.size() - i16), Integer.valueOf(i16));
        selectContactUI.finish();
    }
}
