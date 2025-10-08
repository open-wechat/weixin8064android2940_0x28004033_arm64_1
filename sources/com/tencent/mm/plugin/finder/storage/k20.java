package com.tencent.mm.plugin.finder.storage;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class k20 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m20 f119900d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k20(m20 m20Var) {
        super(2);
        this.f119900d = m20Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        oh5.f0 f0Var;
        String sessionBuffer;
        BaseFinderFeed feed = (BaseFinderFeed) obj;
        String username = (String) obj2;
        kotlin.jvm.internal.o.g(feed, "feed");
        kotlin.jvm.internal.o.g(username, "username");
        Context context = this.f119900d.f120012d;
        wq4.mj bizInfo = feed.getFeedObject().getBizInfo();
        com.tencent.mm.plugin.finder.viewmodel.component.fz fzVar = com.tencent.mm.plugin.finder.viewmodel.component.jz.f126821y1;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (bizInfo != null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderConfigForNewLiveCardStyle", "jumpBizProfile: bizUsername = " + bizInfo.getString(0), null);
            String string = bizInfo.getString(0);
            if (string == null) {
                string = "";
            }
            Intent intent = new Intent();
            com.tencent.mm.plugin.finder.viewmodel.component.fz.e(fzVar, context, intent, feed.getItemId(), null, 0, 5, false, 0, 192, null);
            intent.putExtra("Contact_User", string);
            intent.putExtra("Contact_Scene", 213);
            boolean z16 = true;
            intent.putExtra("biz_profile_enter_from_finder", true);
            intent.putExtra("force_get_contact", true);
            intent.putExtra("key_use_new_contact_profile", true);
            intent.putExtra("biz_profile_tab_type", 1);
            String sessionBuffer2 = feed.getFeedObject().getFeedObject().getSessionBuffer();
            if (sessionBuffer2 != null && sessionBuffer2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                long itemId = feed.getItemId();
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVarF = fzVar.f(context);
                sessionBuffer = f3Var.Md(itemId, jzVarF != null ? jzVarF.f126830m : 0);
            } else {
                sessionBuffer = feed.getFeedObject().getFeedObject().getSessionBuffer();
            }
            intent.putExtra("Contact_Scene_Note", sessionBuffer);
            oq4.l.j(context, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
            f0Var = f0Var2;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            Intent intent2 = new Intent();
            intent2.putExtra("finder_username", username);
            com.tencent.mm.plugin.finder.viewmodel.component.fz.e(fzVar, context, intent2, feed.getItemId(), null, 0, 1, false, 0, 192, null);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent2);
        }
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
        if (jzVar != null) {
            ((fk2.f3) bv4.n0.c(fk2.f3.class)).ya(4, feed.getItemId(), jzVar.J3(), 1, username);
        }
        return f0Var2;
    }
}
