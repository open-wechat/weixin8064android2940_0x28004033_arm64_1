package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class vb implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f190257e;

    public vb(com.tencent.mm.storage.i8 i8Var, Context context) {
        this.f190256d = i8Var;
        this.f190257e = context;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        String str = ((Object) menuItem.getTitle()) + "";
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        com.tencent.mm.storage.i8 i8Var = this.f190256d;
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LongClickBrandServiceHelper", "connector click[video]: to[%s] imgPath[%s]", str, i8Var.I0());
        b45.e2 e2Var = new b45.e2();
        Context context = this.f190257e;
        String string = context.getResources().getString(R.string.f46545yv);
        Context context2 = this.f190257e;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, string, context2.getResources().getString(R.string.f46524yb), true, true, new ub(this, e2Var));
        e2Var.f12041b = context2;
        e2Var.f12045f = i8Var.I0();
        e2Var.f12040a = r3VarP;
        e2Var.f12047h = str;
        e2Var.f12043d = t2VarG.f9983t;
        e2Var.f12044e = t2VarG.f9976m;
        e2Var.execute(new Object[0]);
        nt0.ub.d().a(nt0.ub.f314498d, null);
        tw4.e1.S(context2, context2.getString(R.string.f46520y7));
    }
}
