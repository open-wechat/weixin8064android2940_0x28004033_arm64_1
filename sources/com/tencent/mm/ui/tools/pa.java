package com.tencent.mm.ui.tools;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class pa implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowVideoUI f197342d;

    public pa(ShowVideoUI showVideoUI) {
        this.f197342d = showVideoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 2) {
            return;
        }
        v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
        ShowVideoUI showVideoUI = this.f197342d;
        ((u40.s) vVar).Ca(showVideoUI, showVideoUI.f196988y, showVideoUI.L, 2, 4, 4);
        v40.v vVar2 = (v40.v) bv4.n0.c(v40.v.class);
        ShowVideoUI showVideoUI2 = this.f197342d;
        ((u40.s) vVar2).Ta(showVideoUI2.f196988y, 3, 4, 2);
        aw0.t2 t2VarG = aw0.b3.g(showVideoUI2.f196979p);
        if (t2VarG == null) {
            showVideoUI2.R6(showVideoUI2.f196973g, showVideoUI2);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteVideoPlayUI", "[recent share]video is null", null);
            return;
        }
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(t2VarG.h(), t2VarG.f9977n);
        if (i8VarCh == null) {
            showVideoUI2.R6(showVideoUI2.f196973g, showVideoUI2);
            return;
        }
        ((dp4.m) bv4.n0.c(dp4.m.class)).getClass();
        v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
        v40.a[] aVarArr = v40.a.f378199d;
        if (((u40.u) wVar).fa(i8VarCh, 2) != 3 || ((u40.u) ((v40.w) bv4.n0.c(v40.w.class))).da(i8VarCh, 2) != 4) {
            v40.w wVar2 = (v40.w) bv4.n0.c(v40.w.class);
            v40.a[] aVarArr2 = v40.a.f378199d;
            if (((u40.u) wVar2).fa(i8VarCh, 5) != 3) {
                showVideoUI2.R6(showVideoUI2.f196973g, showVideoUI2);
                return;
            }
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) showVideoUI2.getContext(), 1, true);
        i1Var.q(showVideoUI2.getString(R.string.o29), 17, 0);
        i1Var.f198461i = new ma(this, i8VarCh);
        i1Var.f198469q = new na(this, i8VarCh);
        i1Var.A = new oa(this, i8VarCh);
        i1Var.u();
    }
}
