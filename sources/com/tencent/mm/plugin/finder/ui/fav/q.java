package com.tencent.mm.plugin.finder.ui.fav;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.feed.model.s9;
import com.tencent.mm.plugin.finder.feed.ui.OccupyFinderUI25;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.pd;
import dz0.w6;
import fk2.f3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import pp2.f5;
import sf2.j5;
import wq4.al2;

/* loaded from: classes2.dex */
public final class q implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ u f121517d;

    public q(u uVar) {
        this.f121517d = uVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException {
        boolean z16;
        Activity activity;
        fz fzVar;
        Context context;
        boolean z17;
        q00.h hVar;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        u uVar = this.f121517d;
        FinderGlobalFavFeedFragment fragment = uVar.f121522b;
        kotlin.jvm.internal.o.g(fragment, "fragment");
        d05.z zVar = d05.z.f207384a;
        jz jzVar = (jz) zVar.b(fragment).e(jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        Object obj = holder.f20435i;
        kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
        if (uVar.h(al2VarJ3, view, i16, (j5) obj)) {
            return;
        }
        Object obj2 = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
        if (baseFinderFeed == null) {
            return;
        }
        a aVar = uVar.f121523c;
        boolean zF = aVar.f();
        fz fzVar2 = jz.f126821y1;
        Activity context2 = uVar.f121521a;
        if (!zF) {
            if (al2VarJ3 != null) {
                bv4.m mVarC = n0.c(f3.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                z16 = true;
                f3.vb((f3) mVarC, al2VarJ3, baseFinderFeed.getItemId(), uVar.d(), 0, null, 0L, null, 120, null);
            } else {
                z16 = true;
            }
            Intent intent = new Intent();
            intent.putExtra("KEY_COLLECTION", z16);
            o oVar = aVar instanceof o ? (o) aVar : null;
            if (oVar != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(oVar.c());
                activity = context2;
                fzVar = fzVar2;
                oVar.f121511g.b(new s9(arrayList, oVar.x().getLastBuffer(), i16, null, null, 16, null), intent);
            } else {
                activity = context2;
                fzVar = fzVar2;
            }
            fzVar.c(activity, intent);
            z22.x.e(intent, view, 0L, false, false, null, 30, null);
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Na(activity, intent, 10001);
            return;
        }
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context2).a(pd.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        pd pdVar = (pd) c1VarA;
        if (pdVar.f127382d) {
            boolean z18 = !pdVar.B3(baseFinderFeed.getItemId());
            pdVar.f127383e.put(Long.valueOf(baseFinderFeed.getItemId()), Boolean.valueOf(z18));
            ((t) uVar.f121532l).E(holder, baseFinderFeed, Integer.valueOf(i16), Boolean.valueOf(z18));
            c2 adapter2 = uVar.d().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemChanged(i16);
                return;
            }
            return;
        }
        boolean z19 = aVar instanceof g;
        g gVar = z19 ? (g) aVar : null;
        if ((gVar == null || (hVar = gVar.f121490g) == null) ? false : hVar.J5(i16)) {
            return;
        }
        if (al2VarJ3 != null) {
            bv4.m mVarC2 = n0.c(f3.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            context = context2;
            z17 = true;
            f3.vb((f3) mVarC2, al2VarJ3, baseFinderFeed.getItemId(), uVar.d(), 0, null, 0L, null, 120, null);
        } else {
            context = context2;
            z17 = true;
        }
        Context context3 = context;
        Intent intent2 = new Intent(context3, (Class<?>) OccupyFinderUI25.class);
        ((w6) ((f5) n0.c(f5.class))).Rb(43, 34, 189, intent2);
        ArrayList arrayListC = aVar.c();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayListC, 10));
        Iterator it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((j5) it.next()).getItemId()));
        }
        long[] jArrR0 = ph5.n0.R0(arrayList2);
        fzVar2.c(context3, intent2);
        intent2.putExtra("KEY_FEED_ID_LIST", jArrR0);
        intent2.putExtra("KEY_CENTER_FEED_ID", baseFinderFeed.getItemId());
        intent2.putExtra("KEY_CENTER_FEED_POS", i16);
        g gVar2 = z19 ? (g) aVar : null;
        intent2.putExtra("KEY_HAS_MORE", gVar2 != null ? Boolean.valueOf(gVar2.f121491h) : null);
        intent2.putExtra("KEY_IS_GLOBAL_FAV", z17);
        z22.x.e(intent2, view, 0L, false, false, null, 30, null);
        Activity activity2 = uVar.f121521a;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(z17 ? 1 : 0));
        arrayList3.add(intent2);
        Collections.reverse(arrayList3);
        ie0.a.k(activity2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/fav/FinderGlobalFavViewCallback$initCenter$2", "onItemClick", "(Landroidx/recyclerview/widget/RecyclerView$Adapter;Landroid/view/View;ILcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
