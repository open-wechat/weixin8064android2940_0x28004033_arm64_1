package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class k4 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f95541d;

    /* renamed from: e */
    public final /* synthetic */ boolean f95542e;

    /* renamed from: f */
    public final /* synthetic */ l4 f95543f;

    public k4(l4 l4Var, ArrayList arrayList, boolean z16) {
        this.f95543f = l4Var;
        this.f95541d = arrayList;
        this.f95542e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l4 l4Var = this.f95543f;
        ob.a(l4Var.f95566a.getContext(), this.f95541d, new j4(this), 26);
        FavSearchUI favSearchUI = l4Var.f95566a;
        int i17 = FavSearchUI.P;
        favSearchUI.R6();
        if (this.f95542e) {
            FavSearchUI.V6(l4Var.f95566a.getContext());
        }
    }
}
