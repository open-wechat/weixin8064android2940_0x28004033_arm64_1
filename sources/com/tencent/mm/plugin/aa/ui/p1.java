package com.tencent.mm.plugin.aa.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class p1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ r1 f68554d;

    public p1(r1 r1Var) {
        this.f68554d = r1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        r1 r1Var = this.f68554d;
        long size = r1Var.f68569d.f68290J.size();
        AASelectContactUI aASelectContactUI = r1Var.f68569d;
        if (size > aASelectContactUI.K) {
            AppCompatActivity context = aASelectContactUI.getContext();
            AASelectContactUI aASelectContactUI2 = r1Var.f68569d;
            tw4.e1.r(context, aASelectContactUI2.getString(R.string.g_s, Long.valueOf(aASelectContactUI2.K)), "");
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 3);
            return;
        }
        LinkedList linkedList = new LinkedList();
        if (r1Var.f68569d.r7()) {
            linkedList.addAll(AASelectContactUI.n7(r1Var.f68569d));
        } else {
            linkedList.addAll(r1Var.f68569d.f68290J);
        }
        String strC1 = x8.c1(linkedList, ",");
        AASelectContactUI aASelectContactUI3 = r1Var.f68569d;
        aASelectContactUI3.setResult(-1, aASelectContactUI3.getIntent().putExtra("Select_Contact", strC1));
        r1Var.f68569d.finish();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 11);
    }
}
