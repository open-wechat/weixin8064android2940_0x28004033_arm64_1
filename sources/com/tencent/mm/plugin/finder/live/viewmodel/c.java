package com.tencent.mm.plugin.finder.live.viewmodel;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLivePostPendingUI;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.go1;
import wq4.m86;
import wq4.ny2;
import wq4.sx2;
import wq4.zw2;

/* loaded from: classes.dex */
public final class c implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f110517a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f110518b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f110519c;

    public c(g gVar, int i16, String str) {
        this.f110517a = gVar;
        this.f110518b = i16;
        this.f110519c = str;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        ny2 ny2Var;
        String string;
        String string2;
        String string3;
        LinkedList list;
        Object next;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        g gVar = this.f110517a;
        if (i16 == 0 && fVar.f66521b == 0) {
            go1 go1Var = (go1) fVar.f66523d;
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
                    if (kotlin.jvm.internal.o.b(zw2Var != null ? zw2Var.getString(0) : null, gVar.f110652f)) {
                        break;
                    }
                }
                ny2Var = (ny2) next;
            }
            if ((ny2Var != null ? (sx2) ny2Var.getCustom(3) : null) == null) {
                com.tencent.mm.sdk.platformtools.m2.s(gVar.f110650d, "detail null", null);
                ah0.z.a(np2.b.f313277b, "AUTH_ERROR_USERCONFIG_NULL", false, null, null, false, false, null, 124, null);
                tw4.u7.makeText(gVar.getContext(), R.string.dgq, 0).show();
            } else {
                sx2 sx2Var = (sx2) ny2Var.getCustom(3);
                String str = "";
                if (sx2Var == null || (string = sx2Var.getString(1)) == null) {
                    string = "";
                }
                sx2 sx2Var2 = (sx2) ny2Var.getCustom(3);
                if (sx2Var2 == null || (string2 = sx2Var2.getString(0)) == null) {
                    string2 = "";
                }
                Intent intent = new Intent();
                intent.putExtra("COVER_URL", string);
                intent.putExtra("DESC", string2);
                intent.putExtra("TICKET", gVar.f110653g);
                intent.putExtra("APPID", gVar.f110652f);
                intent.putExtra("POST_FROM_SCENE", this.f110518b);
                intent.putExtra("GameUserInfo", ny2Var.toByteArray());
                intent.putExtra("KEY_ANTI_INFO", this.f110519c);
                m86 m86Var = gVar.f110656m;
                if (m86Var != null && (string3 = m86Var.getString(3)) != null) {
                    str = string3;
                }
                intent.putExtra("GAME_USER_ID", str);
                m86 m86Var2 = gVar.f110656m;
                intent.putExtra("GAME_PLATFROM_ID", m86Var2 != null ? m86Var2.getInteger(2) : 0);
                m86 m86Var3 = gVar.f110656m;
                if (m86Var3 != null) {
                    intent.putExtra("KEY_FROM_THIRD_PARTY_SHARE", m86Var3.toByteArray());
                }
                bv4.m mVarC = bv4.n0.c(pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pa.t5((pa) mVarC, gVar.getContext(), intent, 0L, null, 0, 0, false, 124, null);
                intent.setClass(gVar.getContext(), FinderLivePostPendingUI.class);
                Activity context = gVar.getContext();
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "goToLivePostUI", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                gVar.getActivity().finish();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.s(gVar.f110650d, "CgiFinderLiveGetUserGameConfig failed.", null);
            ah0.z.a(np2.b.f313277b, "AUTH_ERROR_USERCONFIG_FAILED", false, null, null, false, false, null, 124, null);
            tw4.u7.makeText(gVar.getContext(), R.string.dgq, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
