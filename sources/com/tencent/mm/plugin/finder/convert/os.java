package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class os implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f98517a;

    /* renamed from: b */
    public final /* synthetic */ nj2.b f98518b;

    public os(c75.s0 s0Var, nj2.b bVar) {
        this.f98517a = s0Var;
        this.f98518b = bVar;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        c75.s0 s0Var = this.f98517a;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[6];
        String str2 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("finder_tab_context_id", string);
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(1)) != null) {
            str2 = string2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str2);
        Context context2 = s0Var.itemView.getContext();
        FinderProfileUI finderProfileUI = context2 instanceof FinderProfileUI ? (FinderProfileUI) context2 : null;
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(finderProfileUI != null ? finderProfileUI.getA() : al2VarJ3 != null ? al2VarJ3.getInteger(5) : 0));
        lVarArr[3] = new oh5.l("audio_collection_id", ah0.v.t(this.f98518b.f311858d.getLong(0)));
        lVarArr[4] = new oh5.l("profile_tab_name", s0Var.f20431e.getResources().getString(R.string.f0d));
        lVarArr[5] = new oh5.l("profile_tab_type", 3);
        return ph5.c1.j(lVarArr);
    }
}
