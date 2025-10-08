package com.tencent.mm.plugin.textstatus.ui;

import android.content.DialogInterface;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class cc implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusLikeListFragment f163858d;

    public cc(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f163858d = textStatusLikeListFragment;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        String str;
        f64.o oVar = f64.o.f226133a;
        int i17 = TextStatusLikeListFragment.f163706y;
        r44.f0 f0Var = r44.f0.f341985a;
        b64.f fVarE = f0Var.E();
        if (fVarE == null || (str = fVarE.field_StatusID) == null) {
            str = "";
        }
        f64.o.f(oVar, 24L, null, null, 0L, str, 0L, 46, null);
        TextStatusLikeListFragment textStatusLikeListFragment = this.f163858d;
        textStatusLikeListFragment.f163710q.clear();
        WxRecyclerView wxRecyclerView = textStatusLikeListFragment.f163708o;
        if (wxRecyclerView == null) {
            kotlin.jvm.internal.o.o("rvLikeList");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
        f0Var.i();
    }
}
