package com.tencent.mm.plugin.fav.ui;

import android.content.DialogInterface;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class t8 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r9 f95786d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95787e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f95788f;

    public t8(r9 r9Var, ArrayList arrayList, boolean z16) {
        this.f95786d = r9Var;
        this.f95787e = arrayList;
        this.f95788f = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        r9 r9Var = this.f95786d;
        ob.a(r9Var.getContext(), this.f95787e, new s8(r9Var), 26);
        r9Var.C3();
        if (this.f95788f) {
            FavSearchUI.V6(r9Var.getContext());
        }
    }
}
