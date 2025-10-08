package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.aj1;
import wq4.go1;
import wq4.m86;
import wq4.ny2;
import wq4.sx2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class z7 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ Intent f97257a;

    /* renamed from: b */
    public final /* synthetic */ String f97258b;

    /* renamed from: c */
    public final /* synthetic */ String f97259c;

    /* renamed from: d */
    public final /* synthetic */ String f97260d;

    /* renamed from: e */
    public final /* synthetic */ int f97261e;

    public z7(Intent intent, String str, int i16, String str2, String str3, int i17) {
        this.f97257a = intent;
        this.f97258b = str;
        this.f97259c = str2;
        this.f97260d = str3;
        this.f97261e = i17;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        ny2 ny2Var;
        String string;
        String string2;
        LinkedList list;
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            a8 a8Var = a8.f96521a;
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderThirdPartyGameLiveUtil", "CgiFinderLiveGetUserGameConfig failed.", null);
            return Boolean.valueOf(xp2.d.f425846a.j(fVar.f66520a, fVar.f66521b, (aj1) ((go1) fVar.f66523d).getCustom(2)));
        }
        go1 go1Var = (go1) fVar.f66523d;
        String str = this.f97258b;
        if (go1Var == null || (list = go1Var.getList(1)) == null) {
            ny2Var = null;
        } else {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                zw2 zw2Var = (zw2) ((ny2) next).getCustom(1);
                if (kotlin.jvm.internal.o.b(zw2Var != null ? zw2Var.getString(0) : null, str)) {
                    break;
                }
            }
            ny2Var = (ny2) next;
        }
        if ((ny2Var != null ? (sx2) ny2Var.getCustom(3) : null) == null) {
            a8 a8Var2 = a8.f96521a;
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderThirdPartyGameLiveUtil", "detail null", null);
        } else {
            sx2 sx2Var = (sx2) ny2Var.getCustom(3);
            String str2 = "";
            if (sx2Var == null || (string = sx2Var.getString(1)) == null) {
                string = "";
            }
            sx2 sx2Var2 = (sx2) ny2Var.getCustom(3);
            if (sx2Var2 != null && (string2 = sx2Var2.getString(0)) != null) {
                str2 = string2;
            }
            Intent intent = this.f97257a;
            intent.putExtra("COVER_URL", string);
            intent.putExtra("DESC", str2);
            intent.putExtra("APPID", str);
            intent.putExtra("POST_FROM_SCENE", 0);
            intent.putExtra("GameUserInfo", ny2Var.toByteArray());
            intent.putExtra("KEY_ANTI_INFO", this.f97259c);
            String str3 = this.f97260d;
            intent.putExtra("GAME_USER_ID", str3);
            int i16 = this.f97261e;
            intent.putExtra("GAME_PLATFROM_ID", i16);
            if (i16 != 0) {
                m86 m86Var = new m86();
                m86Var.set(0, str);
                m86Var.set(2, Integer.valueOf(i16));
                m86Var.set(3, str3);
                intent.putExtra("KEY_FROM_THIRD_PARTY_SHARE", m86Var.toByteArray());
            }
            intent.addFlags(536870912);
            a8 a8Var3 = a8.f96521a;
            intent.addFlags(268435456);
            bv4.m mVarC = bv4.n0.c(pa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            pa.t5((pa) mVarC, context, intent, 0L, null, 0, 0, false, 124, null);
            intent.setClass(com.tencent.mm.sdk.platformtools.a3.f181960a, FinderLivePostPendingUI.class);
            Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/FinderThirdPartyGameLiveUtil", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context2, "com/tencent/mm/plugin/finder/assist/FinderThirdPartyGameLiveUtil", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return oh5.f0.f319900a;
    }
}
