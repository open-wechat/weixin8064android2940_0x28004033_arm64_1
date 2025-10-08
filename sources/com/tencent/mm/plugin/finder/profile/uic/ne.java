package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import com.google.android.gms.common.Scopes;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ne extends s65.m0 {

    /* renamed from: a */
    public final HashSet f117173a = new HashSet();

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
                sf2.o2 o2Var = obj instanceof sf2.o2 ? (sf2.o2) obj : null;
                if (o2Var != null) {
                    HashSet hashSet = this.f117173a;
                    if (!hashSet.contains(Long.valueOf(o2Var.Q1()))) {
                        hashSet.add(Long.valueOf(o2Var.Q1()));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("object_id", ah0.v.t(o2Var.Q1()));
                        jSONObject.put("page_type", Scopes.PROFILE);
                        if (o2Var.U1()) {
                            jSONObject.put("object_type", 1);
                        } else {
                            jSONObject.put("object_type", 2);
                        }
                        pp2.qa qaVar = (pp2.qa) bv4.n0.c(pp2.qa.class);
                        yc2.f3[] f3VarArr = yc2.f3.f433863d;
                        String string = jSONObject.toString();
                        kotlin.jvm.internal.o.f(string, "toString(...)");
                        ((yc2.h0) qaVar).sd("watch_live_expose", string);
                    }
                }
            }
        }
    }
}
