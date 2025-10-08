package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.plugin.fav.ui.ob;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ArrayList f95334d;

    /* renamed from: e */
    public final /* synthetic */ boolean f95335e;

    /* renamed from: f */
    public final /* synthetic */ c0 f95336f;

    public b0(c0 c0Var, ArrayList arrayList, boolean z16) {
        this.f95336f = c0Var;
        this.f95334d = arrayList;
        this.f95335e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        c0 c0Var = this.f95336f;
        Activity activity = c0Var.f95338a.f95385l;
        a0 a0Var = new a0(this);
        ArrayList arrayList = this.f95334d;
        ob.a(activity, arrayList, a0Var, 27);
        if (this.f95335e) {
            FavSearchUI.V6(c0Var.f95338a.f95385l);
        }
        h0 h0Var = c0Var.f95338a.f95388o;
        if (h0Var != null) {
            h0Var.p4(0, arrayList.size());
        }
    }
}
