package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import wq4.al2;
import wq4.cu2;

/* loaded from: classes2.dex */
public final class lf extends s65.m0 {

    /* renamed from: a */
    public final HashSet f117097a = new HashSet();

    /* renamed from: b */
    public final /* synthetic */ rf f117098b;

    public lf(rf rfVar) {
        this.f117098b = rfVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) throws JSONException {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            if (s0Var != null) {
                Object obj = s0Var.f20435i;
                sf2.b5 b5Var = obj instanceof sf2.b5 ? (sf2.b5) obj : null;
                if (b5Var != null) {
                    rf rfVar = this.f117098b;
                    long fromFeedId = rfVar.getFromFeedId();
                    cu2 cu2Var = b5Var.f355273d;
                    if (fromFeedId != 0) {
                        Set set = rfVar.f117296u;
                        if (!set.contains(Long.valueOf(cu2Var.getLong(0)))) {
                            set.add(Long.valueOf(cu2Var.getLong(0)));
                            HashMap map = new HashMap();
                            map.put("feedActionType", 73);
                            map.put("strValue", ah0.v.t(cu2Var.getLong(0)));
                            rfVar.E3(j42.j.a(map));
                        }
                    }
                    HashSet hashSet = this.f117097a;
                    if (!hashSet.contains(Long.valueOf(cu2Var.getLong(0)))) {
                        hashSet.add(Long.valueOf(cu2Var.getLong(0)));
                        fk2.p5 p5Var = fk2.p5.f230556a;
                        al2 contextObj = rfVar.getContextObj();
                        lf0.g gVar = new lf0.g();
                        gVar.h("finderusername", rfVar.getUsername());
                        gVar.h("productid", ah0.v.t(cu2Var.getLong(0)));
                        gVar.o("from_commentscene", ((Number) ((oh5.n) rfVar.f117289n).getValue()).intValue());
                        gVar.h("from_feedid", ah0.v.t(rfVar.getFromFeedId()));
                        String string = cu2Var.getString(17);
                        if (string == null) {
                            string = "";
                        }
                        gVar.h("request_id", string);
                        p5Var.d(contextObj, "poster_prod", false, gVar);
                    }
                }
            }
        }
    }
}
