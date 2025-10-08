package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class ct extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final int f97568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ct(View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f97568d = i16;
    }

    public static final void h(ct ctVar, Context context, BaseFinderFeed baseFinderFeed, String str) {
        ctVar.getClass();
        wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
        oh5.f0 f0Var = null;
        if (bizInfo != null) {
            Intent intent = new Intent();
            String string = bizInfo.getString(0);
            if (string == null) {
                string = "";
            }
            intent.putExtra("Contact_User", string);
            intent.putExtra("Contact_Scene", 213);
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            Intent intent2 = new Intent();
            intent2.putExtra("finder_username", str);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
            ((dz0.w6) f5Var).Zb(qh2.x.f337127b, intent2);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent2);
        }
    }
}
