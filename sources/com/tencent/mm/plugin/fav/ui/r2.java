package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import dl.uz;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.qm2;
import wq4.sm2;
import wq4.tl0;
import wq4.um2;

/* loaded from: classes4.dex */
public final class r2 {

    /* renamed from: a */
    public static final r2 f95705a = new r2();

    public final void a(Context context, um2 finderItem) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderItem, "finderItem");
        Intent intent = new Intent();
        intent.putExtra("report_scene", 4);
        intent.putExtra("from_user", nt0.w1.s());
        intent.putExtra("feed_object_id", ah0.v.Y(finderItem.getString(0)));
        intent.putExtra("feed_object_nonceId", finderItem.getString(8));
        rn0.q qVar = new rn0.q();
        pp2.i iVar = new pp2.i();
        iVar.f329481b = finderItem;
        qVar.f(iVar);
        qVar.f347435i = 51;
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        intent.putExtra("KEY_AUTHORIZATION_CONTENT", rn0.q.t(qVar, null, null));
        intent.putExtra("key_finder_teen_mode_check", true);
        intent.putExtra("key_finder_teen_mode_scene", 3);
        intent.putExtra("key_finder_teen_mode_user_name", finderItem.getString(2));
        intent.putExtra("key_finder_teen_mode_user_id", finderItem.getString(1));
        intent.putExtra("business_type", 0);
        intent.putExtra("finder_user_name", finderItem.getString(1));
        intent.putExtra("KEY_FROM_SOURCE", "GlobalFav");
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(43, 2, 4, intent);
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.m9.c(b32.a1.f11528a, context, intent, false, 4, null);
    }

    public final void b(String toUser, vz1.d2 d2Var, boolean z16) {
        um2 um2Var;
        kotlin.jvm.internal.o.g(toUser, "toUser");
        if (d2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavFinderLogic", "item info is null, send fav url fail, return", null);
            return;
        }
        tl0 tl0Var = d2Var.field_favProto;
        if (tl0Var == null || (um2Var = tl0Var.M) == null) {
            return;
        }
        rn0.q qVar = new rn0.q();
        pp2.i iVar = new pp2.i();
        iVar.f329481b.set(0, um2Var.getString(0));
        iVar.f329481b.set(8, um2Var.getString(8));
        iVar.f329481b.set(5, Integer.valueOf(um2Var.getInteger(5)));
        um2 um2Var2 = iVar.f329481b;
        String string = um2Var.getString(3);
        if (string == null) {
            string = "";
        }
        um2Var2.set(3, string);
        iVar.f329481b.set(2, um2Var.getString(2));
        iVar.f329481b.set(4, um2Var.getString(4));
        iVar.f329481b.set(6, Integer.valueOf(um2Var.getInteger(6)));
        LinkedList list = iVar.f329481b.getList(7);
        LinkedList<sm2> list2 = um2Var.getList(7);
        kotlin.jvm.internal.o.f(list2, "getMediaList(...)");
        ArrayList arrayList = new ArrayList(ph5.d0.q(list2, 10));
        for (sm2 sm2Var : list2) {
            sm2 sm2Var2 = new sm2();
            sm2Var2.set(0, Integer.valueOf(sm2Var.getInteger(0)));
            sm2Var2.set(1, sm2Var.getString(1));
            sm2Var2.set(2, sm2Var.getString(2));
            sm2Var2.set(3, Float.valueOf(sm2Var.getFloat(3)));
            sm2Var2.set(4, Float.valueOf(sm2Var.getFloat(4)));
            arrayList.add(sm2Var2);
        }
        list.addAll(arrayList);
        iVar.f329481b.set(15, um2Var.getString(15));
        iVar.f329481b.set(16, um2Var.getString(16));
        iVar.f329481b.set(12, um2Var.getString(12));
        iVar.f329481b.set(17, um2Var.getString(17));
        iVar.f329481b.set(23, um2Var.getString(23));
        iVar.f329481b.set(25, Integer.valueOf(um2Var.getInteger(25)));
        iVar.f329481b.set(31, Integer.valueOf(um2Var.getInteger(31)));
        qm2 qm2Var = new qm2();
        qm2Var.set(0, Boolean.valueOf(z16));
        qm2Var.set(3, 5);
        iVar.f329481b.set(30, qm2Var);
        qVar.f(iVar);
        if (iVar.f329481b.getInteger(31) == 2) {
            qVar.f347435i = 129;
        } else if ((iVar.f329481b.getInteger(25) & 4) > 0) {
            iVar.f329481b.set(1, um2Var.getString(1));
            qVar.f347435i = 106;
        } else {
            qVar.f347435i = 51;
        }
        qVar.f347423f = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.giz);
        qVar.f347439j = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.gj0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavFinderLogic", "share finderObject %s to %s", um2Var.getString(0), toUser);
        ((ww.w0) rn0.d1.a()).getClass();
        Object second = com.tencent.mm.pluginsdk.model.app.t0.I(qVar, "", "", toUser, "", null).second;
        kotlin.jvm.internal.o.f(second, "second");
        long jLongValue = ((Number) second).longValue();
        UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
        uz uzVar = updateForwardMsgIdEvent.f52257g;
        uzVar.f214304a = jLongValue;
        uzVar.f214305b = 0;
        uzVar.f214306c = toUser;
        updateForwardMsgIdEvent.e();
    }
}
