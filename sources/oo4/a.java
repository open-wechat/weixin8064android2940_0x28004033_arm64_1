package oo4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.plugin.finder.nearby.NearbyUI;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.x7;
import dc5.g;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import k00.f;
import kotlin.jvm.internal.o;
import l00.e;
import oq4.l;
import pp2.f5;
import qh2.s;
import r53.i3;
import rg0.j1;
import sh2.d;
import v52.p3;
import vf2.k;

/* loaded from: classes9.dex */
public abstract class a {
    public static void a(Context context, Intent intent) {
        if (!b()) {
            m2.j("NearbyHelper", "gotoNearBy", null);
            if (c()) {
                l.h(context, "nearby", ".ui.NearbyFriendsUI");
                return;
            }
            j1.b().c();
            if (((x7) ((u1) ((i3) j1.s(i3.class))).Ca()).e1() > 0) {
                l.h(context, "nearby", ".ui.NearbyFriendShowSayHiUI");
                return;
            } else {
                l.h(context, "nearby", ".ui.NearbyFriendsUI");
                return;
            }
        }
        m2.j("NearbyHelper", "gotoNearByUILiveFriends", null);
        if (intent == null) {
            intent = new Intent();
        }
        ((k) ((g) n0.c(g.class))).getClass();
        o.g(context, "context");
        ((f) ((e) n0.c(e.class))).Ba("", "enterFinderLbsLiveFriendsUI");
        d.f356473a.a("clickEnter");
        mh2.d dVar = mh2.d.f304978a;
        dVar.k(intent);
        s sVar = s.f337091a;
        g12.g gVar = g12.g.f235098a;
        sVar.c(true, gVar.b());
        if (gVar.b()) {
            dVar.l(intent, 88889, 0, "\u540c\u57ce\u76f4\u64ad");
        } else if (!sVar.a()) {
            dVar.l(intent, 88890, 0, "\u63a8\u8350");
        }
        Intent intent2 = context instanceof Activity ? null : intent;
        if (intent2 != null) {
            intent2.addFlags(268435456);
        }
        intent.setClass(context, NearbyUI.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLbsLiveFriendsUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/nearby/FinderNearByActivityRouter", "enterFinderLbsLiveFriendsUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public static boolean b() {
        ((w6) ((f5) n0.c(f5.class))).getClass();
        return p3.f378610a.g();
    }

    public static boolean c() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("EnableStrangerChat");
        if (x8.K0(strD)) {
            strD = "0";
        }
        return "1".equals(strD);
    }
}
