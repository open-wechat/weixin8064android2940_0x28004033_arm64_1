package qe2;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.t4;
import tw4.u7;
import wq4.ur1;

/* loaded from: classes.dex */
public final class x1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f336313d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur1 f336314e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f336315f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f336316g;

    public x1(a2 a2Var, ur1 ur1Var, Context context, int i16) {
        this.f336313d = a2Var;
        this.f336314e = ur1Var;
        this.f336315f = context;
        this.f336316g = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1000) {
            a2 a2Var = this.f336313d;
            a2Var.getPopupMenu().a();
            if (this.f336314e.getInteger(7) != 1) {
                kotlinx.coroutines.l.d(a2Var.getScope(), kotlinx.coroutines.p1.f293216c, null, new w1(this.f336313d, this.f336315f, this.f336314e, this.f336316g, null), 2, null);
            } else {
                Context context = this.f336315f;
                u7.g(context, context.getString(R.string.lij));
            }
        }
    }
}
