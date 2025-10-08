package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class hn extends s65.m0 {

    /* renamed from: a */
    public final HashSet f126578a = new HashSet();

    /* renamed from: b */
    public final /* synthetic */ pn f126579b;

    public hn(pn pnVar) {
        this.f126579b = pnVar;
    }

    @Override // s65.m0
    public boolean a(androidx.recyclerview.widget.h3 h3Var) {
        if (h3Var == null) {
            return false;
        }
        dc5.g gVar = (dc5.g) bv4.n0.c(dc5.g.class);
        View itemView = h3Var.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ((vf2.k) gVar).getClass();
        return !cg2.a.f23645a.b(1, itemView, 0.2f);
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        String string;
        h42.p pVarS3;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        HashSet hashSet = new HashSet();
        Iterator it = exposedHolders.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            HashSet hashSet2 = this.f126578a;
            if (!zHasNext) {
                hashSet2.clear();
                hashSet2.addAll(hashSet);
                return;
            }
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                if (r1Var != null) {
                    hashSet.add(Long.valueOf(r1Var.getItemId()));
                    if (!hashSet2.contains(Long.valueOf(r1Var.getItemId()))) {
                        androidx.recyclerview.widget.c2 c2Var = s0Var.f20432f;
                        c75.n0 n0Var = c2Var instanceof c75.n0 ? (c75.n0) c2Var : null;
                        int adapterPosition = s0Var.getAdapterPosition();
                        int iX = n0Var != null ? adapterPosition - n0Var.X() : adapterPosition - 1;
                        fk2.p5 p5Var = fk2.p5.f230556a;
                        pn pnVar = this.f126579b;
                        Activity context = pnVar.getContext();
                        kotlin.jvm.internal.o.g(context, "context");
                        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("feedid", ah0.v.t(pnVar.f127427d));
                        jSONObject.put("recommend_feedid", ah0.v.t(r1Var.getItemId()));
                        jSONObject.put("recommend_feed_location_id", iX);
                        bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                        if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
                            string = "";
                        }
                        jSONObject.put("recommend_reason", string);
                        jSONObject.put("expose_type", pnVar.f127428e);
                        fk2.p5.e(p5Var, al2VarJ3, "more_recommend_feed", 0, jSONObject, false, 16, null);
                        Activity context2 = pnVar.getContext();
                        kotlin.jvm.internal.o.g(context2, "context");
                        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
                        if (jzVar2 != null && (pVarS3 = jzVar2.S3()) != null) {
                            h42.r rVar = new h42.r(1);
                            rVar.f258962e = r1Var;
                            pVarS3.a(rVar);
                        }
                    }
                }
            }
        }
    }
}
