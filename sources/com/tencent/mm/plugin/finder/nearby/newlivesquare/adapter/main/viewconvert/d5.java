package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.o22;
import wq4.p22;

/* loaded from: classes9.dex */
public final class d5 extends rg2.w2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ug2.j0 f114706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tg2.o f114707b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m5 f114708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x4 f114709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114710e;

    public d5(ug2.j0 j0Var, tg2.o oVar, m5 m5Var, x4 x4Var, c75.s0 s0Var) {
        this.f114706a = j0Var;
        this.f114707b = oVar;
        this.f114708c = m5Var;
        this.f114709d = x4Var;
        this.f114710e = s0Var;
    }

    @Override // rg2.w2, rg2.x2
    public void a(sf2.j5 whichContainer) throws JSONException {
        kotlin.jvm.internal.o.g(whichContainer, "whichContainer");
        boolean z16 = whichContainer instanceof ug2.j0;
        x4 x4Var = this.f114709d;
        if (z16 && ((ug2.j0) whichContainer).f372855d.f406996d == this.f114706a.f372855d.f406996d) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "caller.checkPlayer is me! turn on check", null);
            fg2.i0 i0Var = x4Var.f115077d;
            if (i0Var == null) {
                return;
            }
            i0Var.H(true);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SpecialColumnListConvert", "caller.checkPlayer isn't me! turn off check", null);
        fg2.i0 i0Var2 = x4Var.f115077d;
        if (i0Var2 != null) {
            i0Var2.H(false);
        }
        Context context = this.f114710e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((rg2.t2) zVar.a((AppCompatActivity) context).a(rg2.t2.class)).M3();
    }

    @Override // rg2.w2, rg2.x2
    public void b(long j16) {
        ug2.j0 j0Var = this.f114706a;
        int i16 = 0;
        int i17 = -1;
        for (Object obj : j0Var.f372856e) {
            int i18 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.j5 j5Var = (sf2.j5) obj;
            if ((j5Var instanceof BaseFinderFeed) && ((BaseFinderFeed) j5Var).getFeedObject().getFeedObject().getId() == j16) {
                i17 = i16;
            }
            i16 = i18;
        }
        if (i17 != -1) {
            j0Var.f372856e.remove(i17);
            this.f114707b.notifyItemRemoved(i17);
        }
    }

    @Override // rg2.w2, rg2.x2
    public void c(int i16, long j16) {
        LinkedList linkedList;
        WxRecyclerView wxRecyclerView;
        p22 p22Var = this.f114706a.f372855d;
        if (p22Var.f406996d == i16 && (linkedList = p22Var.f407000h) != null) {
            int i17 = 0;
            for (Object obj : linkedList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                FinderObject finderObject = (FinderObject) ((o22) obj).getCustom(2);
                if ((finderObject != null && finderObject.getId() == j16) && (wxRecyclerView = this.f114708c.f114886p) != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$6", "scrollToLiveIdPosition", "(IJ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/SpecialColumnListConvert$onBindViewHolder$6", "scrollToLiveIdPosition", "(IJ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
                i17 = i18;
            }
        }
    }

    @Override // rg2.w2, rg2.x2
    public void d(int i16, List cards) {
        kotlin.jvm.internal.o.g(cards, "cards");
        ug2.j0 j0Var = this.f114706a;
        if (i16 != j0Var.f372855d.f406996d) {
            return;
        }
        ArrayList feeds = j0Var.f372856e;
        kotlin.jvm.internal.o.g(feeds, "feeds");
        tg2.o adapter = this.f114707b;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        sf2.j5 j5Var = (sf2.j5) ph5.n0.i0(feeds);
        if (j5Var != null && (j5Var instanceof ug2.a0)) {
            ph5.h0.D(feeds);
            adapter.notifyItemRemoved(feeds.size());
        }
        j0Var.f372855d.f407000h.addAll(cards);
        Iterator it = cards.iterator();
        while (it.hasNext()) {
            if (rg2.v2.f345840a.b(j0Var.f372856e, (o22) it.next(), j0Var, this.f114708c.f114884n, true) && adapter != null) {
                adapter.notifyItemInserted(j0Var.f372856e.size() - 1);
            }
        }
        ArrayList feeds2 = j0Var.f372856e;
        int i17 = j0Var.f372855d.f407001i;
        kotlin.jvm.internal.o.g(feeds2, "feeds");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        if (i17 > 0 && !(!ph5.j0.G(feeds2, ug2.a0.class).isEmpty())) {
            feeds2.add(new ug2.a0());
            adapter.notifyItemInserted(feeds2.size() - 1);
        }
    }

    @Override // rg2.x2
    public void e() throws JSONException {
        fg2.i0 i0Var = this.f114709d.f115077d;
        if (i0Var != null) {
            i0Var.j();
        }
    }
}
