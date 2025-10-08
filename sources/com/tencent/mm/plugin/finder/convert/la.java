package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.ui.MMActivity;
import wq4.tb2;
import wq4.xe2;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class la implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f98255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98257f;

    public la(od odVar, c75.s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f98255d = odVar;
        this.f98256e = s0Var;
        this.f98257f = baseFinderFeed;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zd2 object_extend;
        xe2 xe2Var;
        tb2 tb2Var;
        od odVar = this.f98255d;
        MMActivity activity = odVar.f98484f.getF115726d();
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.finder.playlist.x1 x1Var = (com.tencent.mm.plugin.finder.playlist.x1) d05.z.f207384a.a(activity).e(com.tencent.mm.plugin.finder.playlist.x1.class);
        BaseFinderFeed item = this.f98257f;
        c75.s0 holder = this.f98256e;
        if (x1Var != null) {
            com.tencent.mm.plugin.finder.feed.j8 j8Var = odVar.f98484f;
            kotlin.jvm.internal.o.f(item, "$item");
            x1Var.B3(j8Var, holder, item);
        }
        MMActivity activity2 = odVar.f98484f.getF115726d();
        kotlin.jvm.internal.o.g(activity2, "activity");
        com.tencent.mm.plugin.finder.drama.detail.s sVar = (com.tencent.mm.plugin.finder.drama.detail.s) d05.z.f207384a.a(activity2).e(com.tencent.mm.plugin.finder.drama.detail.s.class);
        if (sVar != null) {
            com.tencent.mm.plugin.finder.feed.j8 contract = odVar.f98484f;
            kotlin.jvm.internal.o.f(item, "$item");
            kotlin.jvm.internal.o.g(contract, "contract");
            kotlin.jvm.internal.o.g(holder, "holder");
            if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode() || (object_extend = item.getFeedObject().getFeedObject().getObject_extend()) == null || (xe2Var = (xe2) object_extend.getCustom(51)) == null || (tb2Var = (tb2) xe2Var.getCustom(0)) == null) {
                return;
            }
            int integer = xe2Var.getInteger(2);
            if (sVar.f99499i) {
                sVar.f99499i = false;
                Context context = holder.f20431e;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                com.tencent.mm.plugin.finder.viewmodel.component.f4 f4Var = (com.tencent.mm.plugin.finder.viewmodel.component.f4) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.f4.class);
                yx yxVar = contract instanceof yx ? (yx) contract : null;
                f4Var.J3(yxVar != null ? yxVar.f105315h : null, item, holder, sVar);
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ld(sVar.getContext(), tb2Var, item.getFeedObject().getId(), true, Integer.valueOf(integer), -1);
            }
        }
    }
}
