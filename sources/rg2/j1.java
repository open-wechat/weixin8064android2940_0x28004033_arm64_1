package rg2;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;
import sf2.j5;
import wq4.ac2;
import wq4.d22;

/* loaded from: classes9.dex */
public final class j1 implements y00.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fg2.i0 f345723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f345724b;

    public j1(fg2.i0 i0Var, z1 z1Var) {
        this.f345723a = i0Var;
        this.f345724b = z1Var;
    }

    @Override // y00.j0
    public void a(j5 feed, JSONObject jsonObject, int i16) throws JSONException {
        d22 d22Var;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(jsonObject, "jsonObject");
        bh2.l lVar = bh2.l.f15935a;
        Context context = this.f345723a.f229072a;
        z1 z1Var = this.f345724b;
        int iL = z1Var.l(i16, feed);
        ac2 ac2Var = z1Var.f345901y;
        lVar.a(context, iL, feed, jsonObject, (ac2Var == null || (d22Var = (d22) ac2Var.getCustom(12)) == null) ? 0 : d22Var.getInteger(0), (128 & 32) != 0 ? 0 : 0, (128 & 64) != 0 ? 0 : 0, (128 & 128) != 0 ? true : z1Var.s());
        z1Var.f(jsonObject, feed);
    }
}
