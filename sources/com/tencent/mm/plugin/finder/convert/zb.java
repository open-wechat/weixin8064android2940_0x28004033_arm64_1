package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class zb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f99384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99386g;

    public zb(od odVar, b32.s1 s1Var, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f99383d = odVar;
        this.f99384e = s1Var;
        this.f99385f = s0Var;
        this.f99386g = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String str;
        int i16;
        b32.s1 s1Var;
        String str2;
        od odVar;
        Object obj;
        Intent intent;
        boolean z16;
        oh5.f0 f0Var;
        Intent intent2;
        String str3;
        al2 al2VarJ3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshOriginView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c75.s0 s0Var = this.f99385f;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        BaseFinderFeed baseFinderFeed = this.f99386g;
        long itemId = baseFinderFeed.getItemId();
        od odVar2 = this.f99383d;
        odVar2.getClass();
        Intent intent3 = new Intent();
        b32.s1 s1Var2 = this.f99384e;
        wq4.mj mjVarA = b32.d.a(s1Var2, false);
        fz fzVar = jz.f126821y1;
        if (mjVarA != null) {
            String string = mjVarA.getString(0);
            if (string == null) {
                string = "";
            }
            intent3.putExtra("Contact_User", string);
            intent3.putExtra("Contact_Scene", 213);
            str = "";
            s1Var = s1Var2;
            odVar = odVar2;
            fz.e(fzVar, context, intent3, itemId, null, 0, 23, false, 0, 192, null);
            intent = intent3;
            z16 = true;
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            str2 = "key_entrance_type";
            i16 = 14;
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Me(context, intent, 119, intent.getIntExtra(str2, 14));
            obj = null;
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = oh5.f0.f319900a;
        } else {
            str = "";
            i16 = 14;
            s1Var = s1Var2;
            str2 = "key_entrance_type";
            odVar = odVar2;
            obj = null;
            intent = intent3;
            z16 = true;
            f0Var = null;
        }
        if (f0Var == null) {
            intent.putExtra("finder_username", s1Var.O0());
            intent.putExtra("KEY_DO_NOT_CHECK_ENTER_BIZ_PROFILE", z16);
            intent.putExtra("key_enter_profile_type", 39);
            String str4 = str;
            intent.putExtra("key_udf_kv", str4);
            intent.putExtra(str2, i16);
            intent.putExtra("key_to_comment_scene", y42.t2.f429717a.r(context, s1Var.O0(), false));
            str3 = str4;
            intent2 = intent;
            fz.e(fzVar, context, intent, itemId, null, 0, 39, false, 14, 64, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent2);
        } else {
            intent2 = intent;
            str3 = str;
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        long itemId2 = baseFinderFeed.getItemId();
        odVar.getClass();
        fk2.p5 p5Var = fk2.p5.f230556a;
        jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
        if (jzVar != null) {
            al2VarJ3 = jzVar.J3();
            String stringExtra = intent2.getStringExtra("key_jump_id");
            al2VarJ3.set(16, stringExtra != null ? wk5.i0.r(stringExtra, ",", ";", false) : str3);
        } else {
            al2VarJ3 = null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedid", ah0.v.t(itemId2));
        p5Var.d(al2VarJ3, "link_original_author_profile", true, jSONObject);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshOriginView$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
