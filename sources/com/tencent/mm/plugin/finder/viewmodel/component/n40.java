package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.lk2;
import wq4.qy4;

/* loaded from: classes2.dex */
public final class n40 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f127161d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f127162e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f127163f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f127164g;

    public n40(t40 t40Var, int i16, String str, String str2) {
        this.f127161d = t40Var;
        this.f127162e = i16;
        this.f127163f = str;
        this.f127164g = str2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Intent intent = new Intent();
        k12.b bVar = k12.b.f285577e;
        t40 t40Var = this.f127161d;
        q12.b bVarT = k12.a.T(bVar, t40Var.f127839d, false, 2, null);
        int i17 = (!(((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("PersonalCenterActionSheetPost") != null && ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("PersonalCenterActionSheetPost") != null && ((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(true)) || (bVarT != null ? bVarT.F0() : false)) ? 0 : 1;
        fk2.k2 k2Var = fk2.k2.f230402a;
        k2Var.V(k2Var.i(t40Var.getContext(), this.f127162e, false));
        k2Var.Q(this.f127163f);
        if (menuItem.getItemId() == 1001) {
            ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ya("FinderPersonalCenterPageActionSheetShootingButton", t40Var.K3(), 0, this.f127164g, true);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_red_dot", i17);
            intent.putExtra("key_finder_post_router", 2);
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            Activity context = t40Var.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            fk2.f3.Ma(f3Var, 1, "post_acionsheet_camera", string, jzVar != null ? jzVar.J3() : null, null, 16, null);
            if (i17 != 0) {
                kr2 kr2VarG0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().G0("PersonalCenterActionSheetPost");
                com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0("PersonalCenterActionSheetPost");
                if (kr2VarG0 != null && raVarI0 != null) {
                    fk2.q2.f230565a.e("4", raVarI0, kr2VarG0, 3, (192 & 16) != 0 ? "" : null, (192 & 32) != 0 ? 0 : 0, (192 & 64) != 0 ? 0 : 0, (192 & 128) != 0 ? 0 : 0);
                    FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfoC1 = raVarI0.c1();
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(ah0.v.t(raVarI0.c1().getLong(0)));
                    sb6.append(';');
                    sb6.append(finderTipsShowEntranceExtInfoC1.getString(1));
                    sb6.append(';');
                    sb6.append(finderTipsShowEntranceExtInfoC1.getInteger(2));
                    sb6.append(';');
                    sb6.append(finderTipsShowEntranceExtInfoC1.getString(3));
                    sb6.append(';');
                    lk2 lk2Var = raVarI0.field_ctrInfo;
                    sb6.append(lk2Var != null ? lk2Var.f404147t : null);
                    String strT = wk5.i0.t(sb6.toString(), ",", ";", false, 4, null);
                    FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
                    if (finderFeedReportObject != null) {
                        finderFeedReportObject.setSvrEntryExtInfo(strT);
                    }
                }
            }
            k2Var.F("andr_Post_ActionSheet_Camera", null);
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("ProfileActionSheetPublish");
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("PersonalCenterActionSheetPost");
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("ProfilePublish");
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().Q("TLCamera");
        } else if (menuItem.getItemId() == 1002) {
            ((js0.m7) ((zj0.l0) bv4.n0.c(zj0.l0.class))).ya("FinderPersonalCenterPageActionSheetAlbumPickingButton", t40Var.K3(), 0, this.f127164g, false);
            intent.putExtra("key_finder_post_router", 3);
            intent.putExtra("key_maas_entrance", 1);
            bv4.m mVarC2 = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            fk2.f3 f3Var2 = (fk2.f3) mVarC2;
            Activity context2 = t40Var.getContext();
            kotlin.jvm.internal.o.g(context2, "context");
            jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            fk2.f3.Ma(f3Var2, 1, "post_actionsheet_album", "", jzVar2 != null ? jzVar2.J3() : null, null, 16, null);
            k2Var.F("andr_Post_ActionSheet_Album", null);
        } else if (menuItem.getItemId() == 1031) {
            intent.putExtra("key_finder_post_router", 16);
        } else {
            HashMap map = t40Var.f127848n;
            if (map.containsKey(Integer.valueOf(menuItem.getItemId()))) {
                ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
                b32.e1.f11547a.a(t40Var.getActivity(), (qy4) map.get(Integer.valueOf(menuItem.getItemId())));
            }
        }
        intent.putExtra("key_finder_post_from", 5);
        intent.putExtra("key_finder_post_id", this.f127164g);
        intent.putExtra("KEY_FINDER_USERNAME_SELF", t40Var.f127839d);
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Me(t40Var.getActivity(), intent, 132, 9);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(t40Var.getActivity(), intent);
    }
}
