package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveImageUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderImmersiveVideoUIC;
import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes2.dex */
public final class y5 extends w5 {
    public c75.s0 A;

    /* JADX WARN: Illegal instructions before constructor call */
    public y5(com.tencent.mm.plugin.finder.feed.b7 presenter, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(presenter, "presenter");
        super(presenter, z16);
    }

    @Override // com.tencent.mm.plugin.finder.convert.w5, c75.r
    public int e() {
        return R.layout.f43932b;
    }

    @Override // com.tencent.mm.plugin.finder.convert.w5, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.view.FinderFeedBubbleTipsLayout");
        ((FinderFeedBubbleTipsLayout) view).setOnDoubleClickListener(new x5(holder));
    }

    @Override // com.tencent.mm.plugin.finder.convert.w5, c75.r
    /* renamed from: t */
    public void h(c75.s0 h16, sf2.z0 item, int i16, int i17, boolean z16, List list) throws Exception {
        Object objX;
        kotlin.jvm.internal.o.g(h16, "h");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(h16, item, i16, i17, z16, list);
        if (list == null || (objX = ph5.n0.X(list)) == null) {
            objX = 0;
        }
        c75.s0 s0Var = this.A;
        Context context = h16.f20431e;
        FinderItem finderItem = item.E;
        if (s0Var == null) {
            BaseFinderFeed c1Var = finderItem.getMediaType() == 2 ? new sf2.c1(finderItem) : new sf2.r1(finderItem);
            c1Var.getFeedObject().getTopicClickExtra().f97027c = new WeakReference(context);
            c75.s0 s0Var2 = new c75.s0(h16.itemView);
            s0Var2.f20435i = c1Var;
            this.A = s0Var2;
        }
        c75.s0 s0Var3 = this.A;
        kotlin.jvm.internal.o.d(s0Var3);
        if (kotlin.jvm.internal.o.b(objX, 3)) {
            if (finderItem.getMediaType() == 4) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context).a(FinderImmersiveVideoUIC.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                hk hkVarC3 = ((FinderImmersiveVideoUIC) c1VarA).C3();
                Object obj = s0Var3.f20435i;
                kotlin.jvm.internal.o.f(obj, "getAssociatedObject(...)");
                hkVarC3.m1((BaseFinderFeed) obj, s0Var3, true, 0);
                return;
            }
            if (finderItem.getMediaType() == 2) {
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar2 = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                androidx.lifecycle.c1 c1VarA2 = zVar2.a((AppCompatActivity) context).a(FinderImmersiveImageUIC.class);
                kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
                dk dkVarC3 = ((FinderImmersiveImageUIC) c1VarA2).C3();
                Object obj2 = s0Var3.f20435i;
                kotlin.jvm.internal.o.f(obj2, "getAssociatedObject(...)");
                dkVarC3.m1((BaseFinderFeed) obj2, s0Var3, true, 0);
                return;
            }
            return;
        }
        if (finderItem.getMediaType() == 4) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar3 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA3 = zVar3.a((AppCompatActivity) context).a(FinderImmersiveVideoUIC.class);
            kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
            FinderImmersiveVideoUIC finderImmersiveVideoUIC = (FinderImmersiveVideoUIC) c1VarA3;
            hk hkVarC32 = finderImmersiveVideoUIC.C3();
            Object obj3 = s0Var3.f20435i;
            kotlin.jvm.internal.o.f(obj3, "getAssociatedObject(...)");
            hkVarC32.o1((BaseFinderFeed) obj3, s0Var3);
            hk hkVarC33 = finderImmersiveVideoUIC.C3();
            Object obj4 = s0Var3.f20435i;
            kotlin.jvm.internal.o.f(obj4, "getAssociatedObject(...)");
            hkVarC33.m1((BaseFinderFeed) obj4, s0Var3, false, 0);
            return;
        }
        if (finderItem.getMediaType() == 2) {
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            d05.z zVar4 = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            androidx.lifecycle.c1 c1VarA4 = zVar4.a((AppCompatActivity) context).a(FinderImmersiveImageUIC.class);
            kotlin.jvm.internal.o.f(c1VarA4, "get(...)");
            FinderImmersiveImageUIC finderImmersiveImageUIC = (FinderImmersiveImageUIC) c1VarA4;
            dk dkVarC32 = finderImmersiveImageUIC.C3();
            Object obj5 = s0Var3.f20435i;
            kotlin.jvm.internal.o.f(obj5, "getAssociatedObject(...)");
            dkVarC32.o1((BaseFinderFeed) obj5, s0Var3);
            dk dkVarC33 = finderImmersiveImageUIC.C3();
            Object obj6 = s0Var3.f20435i;
            kotlin.jvm.internal.o.f(obj6, "getAssociatedObject(...)");
            dkVarC33.m1((BaseFinderFeed) obj6, s0Var3, false, 0);
        }
    }
}
