package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONObject;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes3.dex */
public final class rz extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i00 f108191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd2.y f108192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rz(i00 i00Var, qd2.y yVar) {
        super(2);
        this.f108191d = i00Var;
        this.f108192e = yVar;
    }

    public static final void a(i00 i00Var, qd2.y yVar, String str, rv1 rv1Var, int i16, JSONObject jSONObject) throws Resources.NotFoundException {
        rv1 rv1Var2;
        int i17;
        com.tencent.mm.sdk.platformtools.m2.j(i00Var.f106932i, "reserve notice, id:" + yVar.f335646v.getString(4) + ", optype:" + i16, null);
        com.tencent.mm.plugin.finder.feed.model.j1 j1Var = com.tencent.mm.plugin.finder.feed.model.j1.f102216a;
        String string = rv1Var.getString(4);
        if (string == null) {
            string = "";
        }
        rv1 rv1VarE = j1Var.e(str, string);
        if (rv1VarE != null) {
            rv1VarE.set(1, Integer.valueOf(rv1Var.getInteger(1)));
        } else {
            String string2 = rv1Var.getString(4);
            if (string2 != null) {
                j1Var.a(str, string2, rv1Var);
            }
        }
        String string3 = rv1Var.getString(4);
        if (string3 == null) {
            string3 = "";
        }
        Integer num = i00Var.f106942v;
        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 101);
        tb2.e eVar = i00Var.f106928e;
        FinderObject finderObject = ((zd2.v0) eVar.a(zd2.v0.class)).f444180m;
        g32.s4 s4Var = new g32.s4(str, string3, i16, null, null, numValueOf, Long.valueOf(finderObject != null ? finderObject.getId() : -1L), null, jSONObject != null ? new JSONObject().put("ActionResult", jSONObject).toString() : null, null, com.tencent.mm.protobuf.g.b(((zd2.x0) eVar.a(zd2.x0.class)).f444314n), null, null, 6800, null);
        rg0.j1.d().a(6276, i00Var.f106939s);
        rg0.j1.d().g(s4Var);
        di5.p pVar = i00Var.f106941u;
        if (pVar != null) {
            i17 = 1;
            rv1Var2 = rv1Var;
            pVar.invoke(Boolean.valueOf(i16 == 1), rv1Var2);
        } else {
            rv1Var2 = rv1Var;
            i17 = 1;
        }
        rv1Var2.set(i17, Integer.valueOf(rv1Var2.getInteger(i17)));
        i00Var.b(yVar);
    }

    public static final void d(i00 i00Var, rv1 rv1Var, qd2.y yVar, int i16, String str) {
        JSONObject jSONObjectC;
        kotlinx.coroutines.q2 q2Var = i00Var.f106937q;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        rv1Var.set(1, 1);
        if (i00Var.f106940t) {
            w62.c cVar = w62.c.f389175a;
            tb2.e eVar = i00Var.f106928e;
            String string = yVar.f335646v.getString(4);
            if (string == null) {
                string = "";
            }
            String str2 = string;
            ym2 ym2VarA = md2.o.a(rv1Var);
            jSONObjectC = w62.c.c(cVar, eVar, 4, 1, str2, 0, ym2VarA != null ? ym2VarA.getString(1) : null, i16 != 1 ? 0 : 1, 0, null, 0, o41.a.CTRL_INDEX, null);
        } else {
            jSONObjectC = null;
        }
        a(i00Var, yVar, str, rv1Var, 2, jSONObjectC);
        ViewGroup viewGroup = i00Var.f106933m;
        tw4.u7.i(viewGroup.getContext(), viewGroup.getContext().getString(R.string.cn8), R.raw.icons_filled_done);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x018d  */
    @Override // di5.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r45, java.lang.Object r46) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.rz.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
