package cc2;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class x5 implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ p8 f22783a;

    public x5(p8 p8Var) {
        this.f22783a = p8Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        c7.d(c7.f22139a, 4, 0, 4, z16 ? 2 : 3, null, 16, null);
        ((kotlinx.coroutines.flow.g3) ((zd2.b2) this.f22783a.c(zd2.b2.class)).f443595q).i(Boolean.valueOf(z16));
    }
}
