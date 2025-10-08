package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vas.VASActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class t6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117346e;

    public t6(lb lbVar, b32.s1 s1Var) {
        this.f117345d = lbVar;
        this.f117346e = s1Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        g42.d dVarR;
        if (menuItem.getItemId() == 10021) {
            b32.s1 s1Var = this.f117346e;
            lb lbVar = this.f117345d;
            lb.B3(lbVar, s1Var);
            if (j45.t.b(lbVar.getActivity())) {
                AppCompatActivity activity = lbVar.getActivity();
                VASActivity vASActivity = activity instanceof VASActivity ? (VASActivity) activity : null;
                if (vASActivity != null && vASActivity.getParentActivity() != null) {
                    Activity context = lbVar.getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
                    if (jzVar != null && (dVarR = pp2.k9.R(jzVar, 0, 1, null)) != null) {
                        dVarR.a(new g42.a(26, lbVar.G1));
                    }
                }
            }
            lbVar.H1 = null;
            lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            oh5.l[] lVarArr = new oh5.l[4];
            fz fzVar = jz.f126821y1;
            jz jzVarF = fzVar.f(lbVar.getActivity());
            lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
            jz jzVarF2 = fzVar.f(lbVar.getActivity());
            lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
            jz jzVarF3 = fzVar.f(lbVar.getActivity());
            lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
            jz jzVarF4 = fzVar.f(lbVar.getActivity());
            lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
            ((kq1.a) vVar).hc("un_follow_click", null, ph5.c1.j(lVarArr), 24617);
        }
    }
}
