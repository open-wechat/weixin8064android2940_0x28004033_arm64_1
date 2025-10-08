package jz4;

import android.content.Context;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.ui.widget.dialog.i1;
import hm.s;
import r53.w2;
import r53.y2;
import tw4.t4;

/* loaded from: classes4.dex */
public class m implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f285238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f285239e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f285240f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i1 f285241g;

    public m(n nVar, String str, String str2, Context context, i1 i1Var) {
        this.f285238d = str;
        this.f285239e = str2;
        this.f285240f = context;
        this.f285241g = i1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 101) {
            w2 w2Var = new w2();
            w2Var.f342445d = this.f285238d;
            w2Var.f342451m = this.f285239e;
            w2Var.f342453o = 2;
            y2 y2Var = (y2) n0.c(y2.class);
            ((s) y2Var).aa(this.f285240f, w2Var, new l(this));
            this.f285241g.t();
        }
    }
}
