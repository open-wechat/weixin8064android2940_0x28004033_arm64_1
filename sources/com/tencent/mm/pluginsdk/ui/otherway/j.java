package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.res.Resources;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.i1;
import tw4.s4;

/* loaded from: classes6.dex */
public final class j implements s4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f180536a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i1 f180537b;

    public j(t tVar, i1 i1Var) {
        this.f180536a = tVar;
        this.f180537b = i1Var;
    }

    @Override // tw4.s4
    public final void a(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        u uVar = (u) this.f180536a.f180576l.get(Integer.valueOf(menuItem.getItemId()));
        if (uVar != null) {
            t tVar = this.f180536a;
            String strB = uVar.b();
            i1 i1Var = this.f180537b;
            RecyclerView recyclerView = i1Var.f198485x1;
            if (recyclerView != null) {
                tVar.j(recyclerView, i16, R.id.f41748h62, strB, new i(tVar, i1Var, recyclerView));
            }
        }
    }
}
