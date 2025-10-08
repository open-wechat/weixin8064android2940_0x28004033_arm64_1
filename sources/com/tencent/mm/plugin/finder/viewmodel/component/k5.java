package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;

/* loaded from: classes2.dex */
public final class k5 implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ s5 f126870a;

    public k5(s5 s5Var) {
        this.f126870a = s5Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        oh5.l[] lVarArr = new oh5.l[5];
        s5 s5Var = this.f126870a;
        Activity context = s5Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVar != null ? jzVar.f126833p : null);
        d05.u uVar = d05.u.f207372a;
        lVarArr[1] = new oh5.l("finder_context_id", String.valueOf(((jz) uVar.b(s5Var.getContext()).a(jz.class)).f126832o));
        lVarArr[2] = new oh5.l("finder_tab_context_id", String.valueOf(((jz) uVar.b(s5Var.getContext()).a(jz.class)).f126836q));
        AppCompatActivity activity = s5Var.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        lVarArr[3] = new oh5.l("comment_scene", Integer.valueOf(mMFinderUI != null ? mMFinderUI.getA() : 74));
        lVarArr[4] = new oh5.l("ref_commentscene", Integer.valueOf(((jz) uVar.b(s5Var.getContext()).a(jz.class)).f126828i));
        return ph5.c1.j(lVarArr);
    }
}
