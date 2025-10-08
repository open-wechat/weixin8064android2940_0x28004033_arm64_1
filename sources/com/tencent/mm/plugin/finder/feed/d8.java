package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.autogen.events.FinderThanksUpdateEvent;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f100683d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f100684e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e8 f100685f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderThanksUpdateEvent f100686g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(String str, String str2, e8 e8Var, FinderThanksUpdateEvent finderThanksUpdateEvent) {
        super(0);
        this.f100683d = str;
        this.f100684e = str2;
        this.f100685f = e8Var;
        this.f100686g = finderThanksUpdateEvent;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        StringBuilder sb6 = new StringBuilder("favInfoUpdateListener event objectID:");
        String str = this.f100683d;
        sb6.append(str);
        sb6.append(" wxUsername:");
        String str2 = this.f100684e;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", sb6.toString(), null);
        e8 e8Var = this.f100685f;
        Iterator it = e8Var.f100778p.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.b1 b1Var = (sf2.b1) next;
            if (wk5.i0.o(b1Var.f355268d.f401937g, str2, false, 2, null) && b1Var.f355269e.equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FavListDrawerPresenter", "favInfoUpdateListener event index " + i16, null);
                dl.ld ldVar = this.f100686g.f51678g;
                b1Var.f355268d.f401944q = (ldVar == null || !ldVar.f213500b) ? 0 : 1;
                tn2.c cVar = e8Var.f100779q;
                if (cVar != null && (recyclerView = cVar.n().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                    adapter.notifyItemChanged(i16, 1);
                }
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
