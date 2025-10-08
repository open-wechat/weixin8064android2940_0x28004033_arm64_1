package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import wq4.fa0;

/* loaded from: classes7.dex */
public final class j3 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fa0 f62489d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f62490e;

    public j3(int i16, fa0 fa0Var, Context context, int i17) {
        this.f62489d = fa0Var;
        this.f62490e = context;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        int itemId = menuItem.getItemId();
        Context context = this.f62490e;
        fa0 fa0Var = this.f62489d;
        if (itemId == 1001) {
            oz4.a aVar = new oz4.a();
            aVar.o(ds2.v.f215831a.a(fa0Var.f398916f, fa0Var.f398917g, 0, fa0Var.f398915e, null, 0, fa0Var.f398914d));
            ds2.b0 b0Var = (ds2.b0) bv4.n0.c(ds2.b0.class);
            ds2.r rVar = new ds2.r();
            rVar.f215816a = true;
            rVar.f215819d.f215830a = 5;
            ((b45.d0) b0Var).da(context, aVar, rVar);
            return;
        }
        if (itemId == 1000) {
            cu1.k.a(this.f62490e, fa0Var.f398916f + context.getString(R.string.bzp), fa0Var.f398917g, fa0Var.f398915e, ((b0) bv4.n0.c(b0.class)).ma().S(), EmojiLogic.c(0, fa0Var.f398916f, fa0Var.f398917g, fa0Var.f398915e, null, 0, fa0Var.f398914d), 33);
        }
    }
}
