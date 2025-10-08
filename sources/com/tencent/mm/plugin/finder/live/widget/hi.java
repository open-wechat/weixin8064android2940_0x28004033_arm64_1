package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class hi implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ ji f111987a;

    /* renamed from: b */
    public final /* synthetic */ ArrayList f111988b;

    /* renamed from: c */
    public final /* synthetic */ JSONObject f111989c;

    public hi(ji jiVar, ArrayList arrayList, JSONObject jSONObject) {
        this.f111987a = jiVar;
        this.f111988b = arrayList;
        this.f111989c = jSONObject;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        LinkedList list = ((dt1) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getRet_list(...)");
        ns0 ns0Var = (ns0) ph5.n0.X(list);
        String string = ns0Var != null ? ns0Var.getString(2) : null;
        int i16 = fVar.f66520a;
        ji jiVar = this.f111987a;
        if (i16 != 0 || fVar.f66521b != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLivecommentListWidget", "errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
            tw4.u7.g(jiVar.f112203i.getContext(), jiVar.f112203i.getContext().getString(R.string.d33));
        } else if (string != null) {
            jiVar.getClass();
            ah0.v.V(new ii(string, jiVar));
            od2.z3 z3Var = jiVar.f112209r;
            ArrayList arrayList = z3Var.f318752e;
            arrayList.clear();
            int i17 = z3Var.f318753f - 1;
            if (i17 >= 0) {
                int i18 = 0;
                while (true) {
                    arrayList.add("");
                    if (i18 == i17) {
                        break;
                    }
                    i18++;
                }
            }
            z3Var.notifyDataSetChanged();
        } else {
            jiVar.c(this.f111988b);
            JSONObject jSONObject = this.f111989c;
            jSONObject.put("anchor_status", "2");
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.f434007l1, jSONObject.toString(), null, 4, null);
            boolean z16 = jiVar.f112208q;
            View view = jiVar.f112203i;
            if (z16) {
                tw4.u7.h(view.getContext(), view.getContext().getString(R.string.d32));
            } else {
                tw4.u7.h(view.getContext(), view.getContext().getString(R.string.d31));
            }
            jiVar.b();
        }
        return oh5.f0.f319900a;
    }
}
