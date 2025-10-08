package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class gd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f100938d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f100939e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ hd f100940f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f100941g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(String str, String str2, hd hdVar, FinderThanksUpdateEvent finderThanksUpdateEvent) {
        super(0);
        this.f100938d = str;
        this.f100939e = str2;
        this.f100940f = hdVar;
        this.f100941g = finderThanksUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        StringBuilder sb6 = new StringBuilder("thanksUpdateListener event objectID:");
        String str = this.f100938d;
        sb6.append(str);
        sb6.append(" wxUsername:");
        String str2 = this.f100939e;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", sb6.toString(), null);
        hd hdVar = this.f100940f;
        Iterator it = hdVar.f101040m.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.e1 e1Var = (sf2.e1) next;
            if (wk5.i0.o(e1Var.f355321d.getString(5), str2, false, 2, null) && kotlin.jvm.internal.o.b(e1Var.f355322e, str)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "thanksUpdateListener event index " + i16, null);
                dl.ld ldVar = this.f100941g.f51678g;
                e1Var.f355321d.set(15, Integer.valueOf((ldVar == null || !ldVar.f213500b) ? 0 : 1));
                tn2.f fVar = hdVar.f101043p;
                if (fVar != null && (recyclerView = fVar.o().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyItemChanged(i16, 1);
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
