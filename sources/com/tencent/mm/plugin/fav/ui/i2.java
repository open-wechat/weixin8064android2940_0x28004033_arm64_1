package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f95508d;

    /* renamed from: e */
    public final /* synthetic */ boolean f95509e;

    /* renamed from: f */
    public final /* synthetic */ j2 f95510f;

    public i2(j2 j2Var, ArrayList arrayList, boolean z16) {
        this.f95510f = j2Var;
        this.f95508d = arrayList;
        this.f95509e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        j2 j2Var = this.f95510f;
        ob.a(j2Var.f95525a.getContext(), this.f95508d, new h2(this), 25);
        FavFilterUI favFilterUI = j2Var.f95525a;
        int i17 = FavFilterUI.G;
        favFilterUI.O6();
        if (this.f95509e) {
            FavFilterUI.L6(j2Var.f95525a);
        }
    }
}
