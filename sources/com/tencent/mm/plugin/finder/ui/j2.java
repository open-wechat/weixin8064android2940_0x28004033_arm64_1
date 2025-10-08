package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import wq4.mc2;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class j2 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f121710d;

    public j2(m2 m2Var) {
        this.f121710d = m2Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "modNotRecommendInfo, ret " + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        m2 m2Var = this.f121710d;
        if (integer != 0) {
            Activity activity = m2Var.f121798a;
            tw4.u7.makeText(activity, activity.getString(R.string.f9b), 0).show();
        } else {
            if (req.getInteger(15) == 1 || req.getInteger(15) == 4) {
                k12.b bVar = k12.b.f285577e;
                q12.b bVarT = k12.a.T(bVar, m2Var.f121801d, false, 2, null);
                int i16 = bVarT != null ? bVarT.field_extFlag : 0;
                q12.c cVar = new q12.c(m2Var.f121801d);
                cVar.field_extFlag = i16 | 1024;
                cVar.D0().set(38, (mc2) req.getCustom(25));
                bVar.P2(cVar, q12.j.f332234p);
            } else {
                k12.b bVar2 = k12.b.f285577e;
                q12.b bVarT2 = k12.a.T(bVar2, m2Var.f121801d, false, 2, null);
                int i17 = bVarT2 != null ? bVarT2.field_extFlag : 0;
                q12.c cVar2 = new q12.c(m2Var.f121801d);
                cVar2.field_extFlag = i17 & (-1025);
                cVar2.D0().set(38, (mc2) req.getCustom(25));
                bVar2.P2(cVar2, q12.j.f332234p);
            }
            Preference preferenceH = ((com.tencent.mm.ui.base.preference.h0) m2Var.f121799b).h("settings_recommend_info");
            if (preferenceH != null) {
                mc2 mc2Var = (mc2) req.getCustom(25);
                preferenceH.P(m2Var.a(Integer.valueOf(mc2Var != null ? mc2Var.getInteger(0) : 0)));
            }
            ((com.tencent.mm.ui.base.preference.h0) m2Var.f121799b).notifyDataSetChanged();
        }
        qp2.f fVar = m2Var.f121802e;
        if (fVar != null) {
            fVar.b();
        }
    }
}
