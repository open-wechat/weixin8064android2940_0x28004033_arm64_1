package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.plugin.fav.ui.FavSearchUI;
import com.tencent.mm.plugin.fav.ui.ob;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class t implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95451d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f95452e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f95453f;

    public t(i0 i0Var, ArrayList arrayList, boolean z16) {
        this.f95453f = i0Var;
        this.f95451d = arrayList;
        this.f95452e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        i0 i0Var = this.f95453f;
        Activity activity = i0Var.f95385l;
        s sVar = new s(this);
        ArrayList arrayList = this.f95451d;
        ob.a(activity, arrayList, sVar, 27);
        if (this.f95452e) {
            FavSearchUI.V6(i0Var.f95385l);
        }
        h0 h0Var = i0Var.f95388o;
        if (h0Var != null) {
            h0Var.p4(0, arrayList.size());
        }
    }
}
