package com.tencent.mm.plugin.finder.ui;

import android.app.Activity;
import com.tencent.mm.R;
import wq4.ns0;
import wq4.ta2;

/* loaded from: classes9.dex */
public final class h2 implements pp2.xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m2 f121627d;

    public h2(m2 m2Var) {
        this.f121627d = m2Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ta2 req = (ta2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSettingPrivacyUI", "modInteractCallback, ret " + ret.getInteger(1), null);
        int integer = ret.getInteger(1);
        m2 m2Var = this.f121627d;
        if (integer != 0) {
            Activity activity = m2Var.f121798a;
            tw4.u7.makeText(activity, activity.getString(R.string.f9b), 0).show();
        } else {
            k12.b bVar = k12.b.f285577e;
            q12.c cVar = new q12.c(m2Var.f121801d);
            if (req.getInteger(27) != 0) {
                cVar.D0().set(48, Integer.valueOf(req.getInteger(27)));
            } else if (req.getInteger(28) != 0) {
                cVar.D0().set(49, Integer.valueOf(req.getInteger(28)));
            } else {
                cVar.D0().set(40, Integer.valueOf(req.getInteger(23)));
            }
            bVar.P2(cVar, q12.j.f332234p);
            m2Var.b();
            ((com.tencent.mm.ui.base.preference.h0) m2Var.f121799b).notifyDataSetChanged();
        }
        qp2.f fVar = m2Var.f121802e;
        if (fVar != null) {
            fVar.b();
        }
    }
}
