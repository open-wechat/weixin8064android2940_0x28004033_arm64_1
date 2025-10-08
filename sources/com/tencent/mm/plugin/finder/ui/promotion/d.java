package com.tencent.mm.plugin.finder.ui.promotion;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.plugin.finder.viewmodel.component.xa;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import d05.z;
import j45.o0;

/* loaded from: classes2.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final void a(Context context, FinderObject feed, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(feed, "feed");
        z zVar = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(ki.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ki kiVar = (ki) c1VarA;
        Intent intent = new Intent();
        intent.putExtra("promotion_feed_id", feed.getId());
        intent.putExtra("promotion_update_switch", z16);
        intent.putExtra("promotion_update_switch_value", z17);
        FinderContact contact = feed.getContact();
        intent.putExtra("promotion_author_finder_username", contact != null ? contact.getUsername() : null);
        bo2.q qVarE3 = ki.E3(kiVar, o0.b("com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUI", intent, false, 4, null), null, new c(kiVar), 2, null);
        if (qVarE3 != null) {
            qVarE3.getHeaderComponent();
        }
        if (qVarE3 != null) {
            qVarE3.setContentReachTop(new a(qVarE3));
        }
        z zVar2 = z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(xa.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        kiVar.B3(xa.C3((xa) c1VarA2, 11, null, null, 4, null));
    }
}
