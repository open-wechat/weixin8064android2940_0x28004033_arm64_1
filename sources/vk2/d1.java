package vk2;

import android.view.MenuItem;
import org.json.JSONException;
import tw4.t4;
import wk2.b4;

/* loaded from: classes3.dex */
public final class d1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f383740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b4 f383741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f383742f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qd2.m0 f383743g;

    public d1(l1 l1Var, b4 b4Var, int i16, qd2.m0 m0Var) {
        this.f383740d = l1Var;
        this.f383741e = b4Var;
        this.f383742f = i16;
        this.f383743g = m0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        int itemId = menuItem.getItemId();
        qd2.m0 m0Var = this.f383743g;
        l1 l1Var = this.f383740d;
        if (itemId == 1) {
            l1.S(this.f383740d, this.f383741e, this.f383742f, 1, 0, 2, null, 32, null);
            l1.F(l1Var, m0Var, 1);
        } else if (menuItem.getItemId() == 2) {
            l1.S(this.f383740d, this.f383741e, this.f383742f, 1, 1, 2, null, 32, null);
            l1.F(l1Var, m0Var, 2);
        }
    }
}
