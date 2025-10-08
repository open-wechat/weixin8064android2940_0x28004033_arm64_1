package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class m40 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127079d;

    public m40(t40 t40Var) {
        this.f127079d = t40Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(tw4.g4 g4Var) throws JSONException {
        boolean z16;
        k12.b bVar = k12.b.f285577e;
        t40 t40Var = this.f127079d;
        q12.b bVarT = k12.a.T(bVar, t40Var.f127839d, false, 2, null);
        int i16 = (!(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("PersonalCenterActionSheetPost") != null && ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("PersonalCenterActionSheetPost") != null && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) || (bVarT != null ? bVarT.F0() : false)) ? 0 : 1;
        if (g4Var.z()) {
            tw4.h4 h4Var = (tw4.h4) g4Var.a(1001, R.string.f46378u4);
            if (i16 != 0) {
                kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("PersonalCenterActionSheetPost");
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("PersonalCenterActionSheetPost");
                if (kr2VarG0 != null && kr2VarG0.f403372d == 6) {
                    h4Var.f367651d = true;
                } else {
                    if (kr2VarG0 != null && kr2VarG0.f403372d == 17) {
                        h4Var.f367660p = kr2VarG0.f403374f;
                        h4Var.f367661q = R.color.Orange_100;
                    } else {
                        z16 = true;
                        if (kr2VarG0 != null && raVarI0 != null) {
                            fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 1, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                        }
                    }
                }
                z16 = false;
                if (kr2VarG0 != null) {
                    fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 1, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                }
            } else {
                z16 = true;
            }
            if (z16) {
                String strBa = ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).Ba();
                com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
                boolean z17 = ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119134n0).getValue()).p()).intValue() == 1;
                boolean z18 = !(strBa == null || wk5.n0.K(strBa));
                boolean z19 = (wk5.n0.K(t40Var.f127839d) ^ true) && bVar.H1(t40Var.f127839d);
                if (z17 && z18 && z19) {
                    h4Var.f367660p = strBa;
                    h4Var.f367661q = R.color.Orange_100;
                }
            }
            g4Var.a(1002, R.string.f46386uc);
            ((fs0.g) bv4.n0.c(fs0.g.class)).getClass();
            boolean z26 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_show_post_entry, v55.y.RepairerConfig_Maas_ShowMainEntry_Int, 0) == 1;
            com.tencent.mm.sdk.platformtools.m2.j("FinderMaasXConfigImpl", "showMainPostEntry: " + z26, null);
            if (as0.b.f8844a.a() & z26) {
                g4Var.a(1031, R.string.f9t);
            }
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.e1.f11547a.b(1010, t40Var.f127848n, g4Var, t40Var.getContext());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_red_dot", i16);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Activity context = t40Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 0, "post_acionsheet_camera", string, jzVar != null ? jzVar.J3() : null, null, 16, null);
        bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        fk2.f3 f3Var2 = (fk2.f3) mVarC2;
        Activity context2 = t40Var.getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        fk2.f3.Ma(f3Var2, 0, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
    }
}
