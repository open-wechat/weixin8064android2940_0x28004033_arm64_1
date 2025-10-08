package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.ay2;
import wq4.t04;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class sf0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ uf0 f108261a;

    /* renamed from: b */
    public final /* synthetic */ boolean f108262b;

    /* renamed from: c */
    public final /* synthetic */ zx2 f108263c;

    public sf0(uf0 uf0Var, boolean z16, zx2 zx2Var) {
        this.f108261a = uf0Var;
        this.f108262b = z16;
        this.f108263c = zx2Var;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        LinkedList<zx2> list;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        uf0 uf0Var = this.f108261a;
        uf0Var.t1();
        int i16 = fVar.f66520a;
        String str = uf0Var.f108538p;
        zx2 zx2Var = this.f108263c;
        if (i16 == 0 && fVar.f66521b == 0) {
            ay2 ay2Var = uf0Var.f108544v;
            boolean z16 = this.f108262b;
            if (ay2Var != null && (list = ay2Var.getList(0)) != null) {
                for (zx2 zx2Var2 : list) {
                    if (kotlin.jvm.internal.o.b(zx2Var2.getString(0), zx2Var.getString(0))) {
                        zx2Var2.set(2, Integer.valueOf(z16 ? 1 : 0));
                        String TAG = str + "_set";
                        kotlin.jvm.internal.o.g(TAG, "TAG");
                        com.tencent.mm.sdk.platformtools.m2.j(TAG, "GameRankSwitch appid:" + zx2Var2.getString(0) + ", name:" + zx2Var2.getString(1) + ", enable:" + zx2Var2.getInteger(2), null);
                        k12.b bVar = k12.b.f285577e;
                        q12.f fVar2 = new q12.f();
                        t04 t04VarE = fVar2.e();
                        ay2 ay2Var2 = new ay2();
                        ay2 ay2Var3 = uf0Var.f108544v;
                        ay2Var2.parseFrom(ay2Var3 != null ? ay2Var3.toByteArray() : null);
                        t04VarE.set(11, ay2Var2);
                        bVar.B0(fVar2, q12.j.f332237s);
                    }
                }
            }
            if (z16) {
                ViewGroup viewGroup = uf0Var.f3734d;
                tw4.u7.h(viewGroup.getContext(), viewGroup.getContext().getString(R.string.ehs));
            }
            qb2.dd ddVarV0 = uf0Var.V0();
            if (ddVarV0 != null) {
                ((qb2.e4) ddVarV0).p(null);
            }
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            String string = zx2Var.getString(0);
            yc2.p0.jd(p0Var, 5, string == null ? "" : string, 0, 4, null);
        } else {
            StringBuilder sb6 = new StringBuilder("CgiFinderLiveModBasicInfo failed, reset ");
            String string2 = zx2Var.getString(0);
            if (string2 == null) {
                string2 = "";
            }
            sb6.append(string2);
            sb6.append(", ");
            sb6.append(zx2Var.getInteger(2));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            yc2.p0 p0Var2 = (yc2.p0) bv4.n0.c(yc2.p0.class);
            String string3 = zx2Var.getString(0);
            p0Var2.dd(6, string3 != null ? string3 : "", fVar.f66521b);
        }
        return oh5.f0.f319900a;
    }
}
