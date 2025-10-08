package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public class y1 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ z1 f197522d;

    public y1(z1 z1Var) {
        this.f197522d = z1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        z1 z1Var = this.f197522d;
        if (itemId == 0) {
            Intent intent = new Intent();
            intent.putExtra("CropImage_OutputPath", z1Var.f197540d.getIntent().getStringExtra("CropImage_OutputPath"));
            intent.putExtra("OP_CODE", 1);
            z1Var.f197540d.setResult(-1, intent);
            z1Var.f197540d.finish();
            return;
        }
        if (itemId != 1) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.putExtra("CropImage_OutputPath", z1Var.f197540d.getIntent().getStringExtra("CropImage_OutputPath"));
        intent2.putExtra("OP_CODE", 2);
        z1Var.f197540d.setResult(-1, intent2);
        z1Var.f197540d.finish();
    }
}
