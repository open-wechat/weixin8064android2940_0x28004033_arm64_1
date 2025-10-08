package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes10.dex */
public final class ic implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ TextStatusLikeListFragment f164066d;

    public ic(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f164066d = textStatusLikeListFragment;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String str;
        if (menuItem.getItemId() == 0) {
            f64.o oVar = f64.o.f226133a;
            int i17 = TextStatusLikeListFragment.f163706y;
            r44.f0 f0Var = r44.f0.f341985a;
            b64.f fVarE = f0Var.E();
            if (fVarE == null || (str = fVarE.field_StatusID) == null) {
                str = "";
            }
            f64.o.f(oVar, 23L, null, null, 0L, str, 0L, 46, null);
            TextStatusLikeListFragment textStatusLikeListFragment = this.f164066d;
            c75.c cVar = (c75.c) ph5.n0.Y(textStatusLikeListFragment.f163710q, textStatusLikeListFragment.f163715v);
            StringBuilder sb6 = new StringBuilder("menu delete: ");
            sb6.append(cVar != null);
            sb6.append(", ");
            sb6.append(textStatusLikeListFragment.f163715v);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusLikeListActivity", sb6.toString(), null);
            if (cVar == null) {
                return;
            }
            textStatusLikeListFragment.f163710q.remove(textStatusLikeListFragment.f163715v);
            WxRecyclerView wxRecyclerView = textStatusLikeListFragment.f163708o;
            if (wxRecyclerView == null) {
                kotlin.jvm.internal.o.o("rvLikeList");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = wxRecyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemRemoved(textStatusLikeListFragment.f163715v);
            }
            if (cVar instanceof z54.c) {
                b64.g gVar = ((z54.c) cVar).f442005d;
                gVar.field_DeleteInMsgList = 1;
                f0Var.g(gVar);
            } else if (cVar instanceof z54.a) {
                b64.d dVar = ((z54.a) cVar).f442002d;
                dVar.field_DeleteInMsgList = 1;
                f0Var.w(dVar);
            }
        }
    }
}
