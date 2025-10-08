package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import wq4.sw0;

/* loaded from: classes9.dex */
public final class zq implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ br f105463d;

    public zq(br brVar) {
        this.f105463d = brVar;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        String headUrl;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        c75.n0 n0Var = (c75.n0) adapter;
        if (n0Var.X() <= 0 || i16 != 0) {
            int iX = i16 - n0Var.X();
            br brVar = this.f105463d;
            Object obj = brVar.f100542f.f105065g.get(iX);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
            fk2.f3 f3Var2 = (fk2.f3) bv4.n0.c(fk2.f3.class);
            sw0 sw0Var = ((sf2.v) obj).f355627d;
            String strSa = f3Var2.sa(sw0Var.getLong(0));
            MMActivity context = brVar.f100540d;
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
            f3Var.Qe(1L, "2", 4L, strSa, jzVar != null ? jzVar.J3() : null);
            Intent intent = new Intent();
            com.tencent.mm.sdk.platformtools.m2.j(br.f100539s, "onSelectActivity: eventTopicId:" + sw0Var.getLong(0) + "  eventName:" + sw0Var.getString(2) + " description:" + sw0Var.getString(3) + " cover:" + sw0Var.getString(5), null);
            intent.putExtra("key_activity_id", sw0Var.getLong(0));
            intent.putExtra("key_activity_name", sw0Var.getString(2));
            intent.putExtra("key_activity_desc", sw0Var.getString(3));
            intent.putExtra("key_cover_url", sw0Var.getString(5));
            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
            if (finderContact == null || (headUrl = finderContact.getHeadUrl()) == null) {
                headUrl = "";
            }
            intent.putExtra("key_avatar_url", headUrl);
            intent.putExtra("key_activity_participate_count", sw0Var.getInteger(4));
            intent.putExtra("key_activity_display_mask", sw0Var.getLong(17));
            intent.putExtra("key_feed_ref_id", sw0Var.getLong(6));
            intent.putExtra("key_display_mask", sw0Var.getLong(17));
            intent.putExtra("key_topic_type", 7);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((com.tencent.mm.plugin.finder.assist.j0) mVarC).fa(context, intent, false);
        }
    }
}
