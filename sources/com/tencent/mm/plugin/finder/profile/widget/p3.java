package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import dz0.qa;
import java.util.ArrayList;
import java.util.LinkedList;
import tw4.u7;
import wq4.sv1;

/* loaded from: classes3.dex */
public final class p3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f117807a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b4 f117808b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v2 f117809c;

    public p3(com.tencent.mm.ui.widget.dialog.r3 r3Var, b4 b4Var, v2 v2Var) {
        this.f117807a = r3Var;
        this.f117808b = b4Var;
        this.f117809c = v2Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        sv1 sv1Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        this.f117807a.dismiss();
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b4 b4Var = this.f117808b;
            Context context = b4Var.f117629b;
            u7.h(context, ((MMActivity) context).getResources().getString(R.string.do6));
            com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) b4Var.f117635h.get(b4Var.f117628a);
            v2 v2Var = this.f117809c;
            if (j2Var != null && (sv1Var = j2Var.f116969l) != null) {
                LinkedList list = sv1Var.getList(0);
                if (list != null) {
                    ph5.h0.A(list, new o3(v2Var));
                }
                sv1Var.set(2, Integer.valueOf(sv1Var.getList(0).size()));
            }
            ((ArrayList) b4Var.f117641n).remove(v2Var);
            b4Var.e();
            qa qaVar = (qa) bv4.n0.c(qa.class);
            String string = v2Var.f117910a.getString(4);
            if (string == null) {
                string = "";
            }
            ((f12.a1) qaVar).cb(string);
        }
        return oh5.f0.f319900a;
    }
}
