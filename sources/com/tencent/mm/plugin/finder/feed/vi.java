package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.bm2;

/* loaded from: classes2.dex */
public final class vi extends s65.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f105042a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ dj f105043b;

    public vi(dj djVar) {
        this.f105043b = djVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        HashSet hashSet;
        dj djVar;
        String string;
        h42.p pVarS3;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        HashSet hashSet2 = new HashSet();
        Iterator it = exposedHolders.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.f105042a;
            djVar = this.f105043b;
            if (!zHasNext) {
                break;
            }
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                sf2.r1 r1Var = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                if (r1Var != null) {
                    hashSet2.add(Long.valueOf(r1Var.getItemId()));
                    if (!hashSet.contains(Long.valueOf(r1Var.getItemId()))) {
                        androidx.recyclerview.widget.c2 c2Var = s0Var.f20432f;
                        c75.n0 n0Var = c2Var instanceof c75.n0 ? (c75.n0) c2Var : null;
                        int adapterPosition = s0Var.getAdapterPosition();
                        int iX = n0Var != null ? adapterPosition - n0Var.X() : adapterPosition - 1;
                        if (i16 < iX) {
                            i16 = iX;
                        }
                        fk2.p5 p5Var = fk2.p5.f230556a;
                        MMActivity context = djVar.f100708a;
                        kotlin.jvm.internal.o.g(context, "context");
                        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("feedid", ah0.v.t(djVar.f100709b.f105450v));
                        jSONObject.put("feed_location_id", iX);
                        bm2 flow_card_recommand_reason = r1Var.getFeedObject().getFeedObject().getFlow_card_recommand_reason();
                        if (flow_card_recommand_reason == null || (string = flow_card_recommand_reason.getString(0)) == null) {
                            string = "";
                        }
                        jSONObject.put("recommend_reason", string);
                        fk2.p5.e(p5Var, al2VarJ3, "more_recommend_feed", 0, jSONObject, false, 16, null);
                        MMActivity context2 = djVar.f100708a;
                        kotlin.jvm.internal.o.g(context2, "context");
                        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar2 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context2).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                        if (jzVar2 != null && (pVarS3 = jzVar2.S3()) != null) {
                            h42.r rVar = new h42.r(1);
                            rVar.f258962e = r1Var;
                            pVarS3.a(rVar);
                        }
                    }
                }
            }
        }
        bf2.a aVar = djVar.f100709b.f105436e;
        if (aVar != null) {
            aVar.f("ViewIdRelatedFeed", i16);
        }
        hashSet.clear();
        hashSet.addAll(hashSet2);
    }
}
