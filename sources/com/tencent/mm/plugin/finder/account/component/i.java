package com.tencent.mm.plugin.finder.account.component;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import c75.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.PreCheckAffiliateAccountUI;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.plugin.finder.extension.reddot.b1;
import com.tencent.mm.plugin.finder.viewmodel.component.t40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import d05.z;
import dz0.na;
import dz0.w6;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import oh5.f0;
import org.json.JSONException;
import pp2.cb;
import pp2.q9;
import pp2.y7;
import tw4.u7;
import wq4.wb5;
import wq4.xb5;

/* loaded from: classes2.dex */
public final class i implements x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f95999d;

    public i(l lVar, cb cbVar) {
        this.f95999d = lVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        n12.a aVar;
        f0 f0Var;
        String string;
        wb5 wb5Var;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        n12.a aVar2 = (n12.a) holder.f20435i;
        l lVar = this.f95999d;
        if (lVar.f96006i.a(lVar.getContext()) || aVar2.f308194e) {
            return;
        }
        q12.b bVar = aVar2.f308193d;
        String str = bVar.field_nickname;
        if (!(str == null || str.length() == 0)) {
            ArrayList arrayList = lVar.f96004g;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                aVar = null;
                while (it.hasNext()) {
                    n12.a aVar3 = (n12.a) it.next();
                    if (aVar3.f308194e) {
                        aVar = aVar3;
                    }
                }
            } else {
                aVar = null;
            }
            if (aVar != null) {
                aVar.f308194e = false;
            }
            aVar2.f308194e = true;
            adapter.notifyDataSetChanged();
            FinderAccountSwitchDrawer finderAccountSwitchDrawer = lVar.f96002e;
            if (finderAccountSwitchDrawer != null) {
                RecyclerViewDrawer.o(finderAccountSwitchDrawer, false, 1, null);
            }
            lVar.f96002e = null;
            k12.b bVar2 = k12.b.f285577e;
            String field_username = bVar.field_username;
            kotlin.jvm.internal.o.f(field_username, "field_username");
            bVar2.l0(field_username, "selfCenterSwitch");
            String field_username2 = bVar.field_username;
            kotlin.jvm.internal.o.f(field_username2, "field_username");
            lVar.f96008n = field_username2;
            bVar2.Z(lVar.getContext(), field_username2);
            AppCompatActivity activity = lVar.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            t40 t40Var = (t40) ((q9) z.f207384a.a(activity).c(q9.class));
            m2.j("Finder.SelfUIC", "onAccountChanged", null);
            ((b1) ((w6) n0.c(w6.class)).ke().U()).h(np2.c.e(t40Var.getContext()), y7.f329636r);
            t40Var.a4(false);
            u7.m(lVar.getContext(), lVar.getResources().getString(R.string.f6_));
            return;
        }
        if (!aVar2.f308196g) {
            u7.m(lVar.getContext(), lVar.getResources().getString(R.string.f47179ci1, Integer.valueOf(lVar.f96009o)));
            return;
        }
        xb5 xb5Var = aVar2.f308195f;
        if (xb5Var != null) {
            LinkedList list = xb5Var.getList(0);
            if (list == null || (wb5Var = (wb5) ph5.n0.X(list)) == null || (string = wb5Var.getString(0)) == null) {
                string = "";
            }
            Intent intent = new Intent();
            intent.putExtra("key_create_scene", 2);
            intent.putExtra("KEY_OTHER_USER", k12.b.f285577e.m0().length() > 0);
            intent.putExtra("KEY_WX_USERNAME", string);
            ((j0) ((na) n0.c(na.class))).sb(lVar.getActivity(), intent, 11104);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            yz0.e eVar = (yz0.e) n0.c(yz0.e.class);
            AppCompatActivity activity2 = lVar.getActivity();
            ((nz0.i) eVar).getClass();
            Intent intent2 = new Intent(activity2, (Class<?>) PreCheckAffiliateAccountUI.class);
            intent2.putExtra("RegScene", 2);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(702);
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.k(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/account/PluginAccount", "startAffiliateAccount", "(Landroid/app/Activity;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer2 = lVar.f96002e;
        if (finderAccountSwitchDrawer2 != null) {
            RecyclerViewDrawer.o(finderAccountSwitchDrawer2, false, 1, null);
        }
        lVar.f96002e = null;
    }
}
