package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class hh implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f97949a;

    public hh(c75.s0 s0Var) {
        this.f97949a = s0Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        String string3;
        Context context = this.f97949a.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[4];
        String str2 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(0)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("behaviour_session_id", string);
        if (al2VarJ3 == null || (string2 = al2VarJ3.getString(1)) == null) {
            string2 = "";
        }
        lVarArr[1] = new oh5.l("finder_context_id", string2);
        if (al2VarJ3 != null && (string3 = al2VarJ3.getString(2)) != null) {
            str2 = string3;
        }
        lVarArr[2] = new oh5.l("finder_tab_context_id", str2);
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        return ph5.c1.j(lVarArr);
    }
}
