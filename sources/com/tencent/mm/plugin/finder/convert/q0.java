package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FeedMegaVideoAnimPlayEvent;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.af2;

/* loaded from: classes2.dex */
public class q0 extends j0 {

    /* renamed from: r, reason: collision with root package name */
    public final xm2.k9 f98606r;

    /* renamed from: s, reason: collision with root package name */
    public final int f98607s;

    /* renamed from: t, reason: collision with root package name */
    public final FinderColumnCardVideoConvert$videoFinishListener$1$1 f98608t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r11v1, types: [com.tencent.mm.plugin.finder.convert.FinderColumnCardVideoConvert$videoFinishListener$1$1] */
    public q0(xm2.k9 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract, int i16, d0 d0Var, int i17, af2 af2Var) {
        super(contract, false, d0Var, i17, af2Var, 2, null);
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98606r = videoCore;
        this.f98607s = i16;
        final MMActivity f115726d = contract.getF115726d();
        this.f98608t = new IListener<FeedMegaVideoAnimPlayEvent>(f115726d) { // from class: com.tencent.mm.plugin.finder.convert.FinderColumnCardVideoConvert$videoFinishListener$1$1
            {
                this.__eventId = -1291074182;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedMegaVideoAnimPlayEvent event = (FeedMegaVideoAnimPlayEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                boolean z16 = event.f51596g.f212920d;
                return true;
            }
        };
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2c;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        FinderColumnCardVideoConvert$videoFinishListener$1$1 finderColumnCardVideoConvert$videoFinishListener$1$1 = this.f98608t;
        if (finderColumnCardVideoConvert$videoFinishListener$1$1 != null) {
            finderColumnCardVideoConvert$videoFinishListener$1$1.alive();
        }
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ArrayList arrayList;
        sf2.r1 item = (sf2.r1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o(holder, item, i16, i17, z16, list);
        StringBuilder sb6 = new StringBuilder("Finder.FinderColumnCardVideoConvert-onBindViewHolder position=");
        sb6.append(i16);
        sb6.append(" type=");
        sb6.append(i17);
        sb6.append(" isHotPatch=");
        sb6.append(z16);
        sb6.append(' ');
        sb6.append(j42.w.c(item, i16));
        sb6.append(" payloads:");
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof oh5.l) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                oh5.l lVar = (oh5.l) it.next();
                arrayList.add(((Number) lVar.f319907d).intValue() + " - " + lVar.f319908e);
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderColumnCardVideoConvert", sb6.toString(), null);
        if (z16) {
            return;
        }
        q(holder, item, i16, i17);
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        WeImageView weImageView = (WeImageView) holder.n(R.id.g99);
        if (weImageView != null) {
            weImageView.setFocusable(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.b7, c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        FinderColumnCardVideoConvert$videoFinishListener$1$1 finderColumnCardVideoConvert$videoFinishListener$1$1 = this.f98608t;
        if (finderColumnCardVideoConvert$videoFinishListener$1$1 != null) {
            finderColumnCardVideoConvert$videoFinishListener$1$1.dead();
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0, c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.l(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0
    public com.tencent.mm.plugin.finder.view.fq r() {
        return com.tencent.mm.plugin.finder.view.fq.f124217f;
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public void q(c75.s0 holder, sf2.r1 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.t tVar = new com.tencent.mm.plugin.finder.view.t();
        tVar.f125034b = true;
        tVar.f125037e = this.f98606r;
        tVar.f125035c = this.f98607s;
        tVar.f125039g = new p0(holder);
        finderMediaLayout.a(item, tVar);
    }
}
