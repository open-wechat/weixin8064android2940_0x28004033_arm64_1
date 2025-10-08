package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class e0 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ r0 f126170d;

    public e0(r0 r0Var) {
        this.f126170d = r0Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        Intent intent = new Intent();
        intent.putExtra("key_entrance_type", 26);
        fz fzVar = jz.f126821y1;
        r0 r0Var = this.f126170d;
        fzVar.c(r0Var.getContext(), intent);
        Object obj = holder.f20435i;
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.viewmodel.component.FinderAccountRecommendListItem");
        x xVar = (x) obj;
        intent.putExtra("finder_username", xVar.f128233d.getUsername());
        intent.putExtra("KEY_FROM_TIMELINE", false);
        com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
        Context context = holder.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.pe(context, intent);
        JSONObject jSONObject = new JSONObject();
        FinderContact finderContact = xVar.f128233d;
        jSONObject.put("finder_nickname", finderContact.getNickname());
        jSONObject.put("click_item", 1);
        jSONObject.put("recommend_source_finder_username", r0Var.C3());
        jSONObject.put("finderusername", finderContact.getUsername());
        jSONObject.put("finder_index", i16 + 1);
        jSONObject.put("click_item", 1);
        fk2.p5 p5Var = fk2.p5.f230556a;
        jz jzVarF = fzVar.f(context);
        fk2.p5.e(p5Var, jzVarF != null ? jzVarF.J3() : null, "channel_profile_otherfrdfollow_authorcard", 1, jSONObject, false, 16, null);
    }
}
