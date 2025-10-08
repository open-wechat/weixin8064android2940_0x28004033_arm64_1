package jp0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import ph5.z;
import pq0.a0;

/* loaded from: classes12.dex */
public class h extends c2 {

    /* renamed from: d */
    public final a0 f281657d;

    /* renamed from: e */
    public final mq0.h f281658e;

    /* renamed from: f */
    public final oq0.n f281659f;

    /* renamed from: g */
    public final int f281660g;

    /* renamed from: h */
    public final boolean f281661h;

    /* renamed from: i */
    public final x0 f281662i;

    /* renamed from: m */
    public List f281663m;

    /* renamed from: n */
    public a f281664n;

    public h(a0 timelineVM, mq0.h timelineCalc, oq0.n thumbnailProviderManager, int i16, boolean z16, x0 mainScope, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 16) != 0 ? true : z16;
        kotlin.jvm.internal.o.g(timelineVM, "timelineVM");
        kotlin.jvm.internal.o.g(timelineCalc, "timelineCalc");
        kotlin.jvm.internal.o.g(thumbnailProviderManager, "thumbnailProviderManager");
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        this.f281657d = timelineVM;
        this.f281658e = timelineCalc;
        this.f281659f = thumbnailProviderManager;
        this.f281660g = i16;
        this.f281661h = z16;
        this.f281662i = mainScope;
        timelineCalc.f306222d.b();
        this.f281663m = w();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        List list = this.f281663m;
        if (list != null) {
            return list.size();
        }
        kotlin.jvm.internal.o.o("storylineSegmentInfos");
        throw null;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfh, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new f(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(h3 h3Var) {
        f holder = (f) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        MJID mjid = holder.f281654e;
        if (mjid != null) {
            holder.f281655f.f281659f.a(mjid);
        }
        TimelineAdapterInnerContainer timelineAdapterInnerContainerH = holder.h();
        if (timelineAdapterInnerContainerH.f65210h) {
            timelineAdapterInnerContainerH.f65210h = false;
        }
    }

    public final void v(nq0.c cVar) {
        int i16;
        Object next;
        Rect rect;
        int i17;
        Object next2;
        Rect rect2;
        boolean z16;
        boolean z17 = false;
        if (cVar != null) {
            List list = this.f281663m;
            if (list == null) {
                kotlin.jvm.internal.o.o("storylineSegmentInfos");
                throw null;
            }
            if (list.isEmpty()) {
                z16 = false;
                boolean z18 = !cVar.f313311a.isEmpty();
                if (!z16 && !z18) {
                    return;
                }
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    MJID mjid = ((p) it.next()).f281677a;
                    if (mjid != null && cVar.a() && (cVar.f313316f.contains(mjid) || cVar.f313317g.contains(mjid) || cVar.f313318h.contains(mjid))) {
                        z16 = true;
                        break;
                    }
                }
                z16 = false;
                boolean z182 = !cVar.f313311a.isEmpty();
                if (!z16) {
                    return;
                }
            }
        }
        List listW = w();
        a0 a0Var = this.f281657d;
        pq0.r rVarN = a0Var.n();
        if (rVarN == null) {
            return;
        }
        nq0.e eVar = cVar != null ? cVar.f313315e : null;
        int i18 = eVar == null ? -1 : g.f281656a[eVar.ordinal()];
        mq0.h hVar = this.f281658e;
        bg.m mVar = bg.m.MovieClip;
        bg.m mVar2 = bg.m.VideoClip;
        bg.m mVar3 = bg.m.ImageClip;
        if (i18 == 1) {
            if (z.E(new bg.m[]{mVar3, mVar2, mVar}, rVarN.f329849c) && (i16 = hVar.f306230l) != 0) {
                Iterator it5 = ((ArrayList) listW).iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it5.next();
                        if (kotlin.jvm.internal.o.b(((p) next).f281677a, rVarN.f329848b)) {
                            break;
                        }
                    }
                }
                p pVar = (p) next;
                hVar.f306229k = i16 - ((pVar == null || (rect = pVar.f281681e) == null) ? i16 : rect.width());
            }
            if (rVarN instanceof pq0.f) {
                if (a0Var.r() == lq0.e.f299258g && ((pq0.f) rVarN).f329814j == lq0.a.f299241e) {
                    z17 = true;
                }
                if (z17) {
                    y(rVarN, listW);
                } else {
                    a aVar = this.f281664n;
                    if (aVar != null) {
                        aVar.b(hVar.f306224f, true);
                    }
                }
            }
        } else if (i18 == 2) {
            pq0.r rVarN2 = a0Var.n();
            if (rVarN2 != null) {
                if (z.E(new bg.m[]{mVar3, mVar2, mVar}, rVarN2.f329849c) && (i17 = hVar.f306230l) != 0) {
                    Iterator it6 = ((ArrayList) listW).iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next2 = null;
                            break;
                        } else {
                            next2 = it6.next();
                            if (kotlin.jvm.internal.o.b(((p) next2).f281677a, rVarN2.f329848b)) {
                                break;
                            }
                        }
                    }
                    p pVar2 = (p) next2;
                    hVar.f306229k = i17 - ((pVar2 == null || (rect2 = pVar2.f281681e) == null) ? i17 : rect2.width());
                }
                if (rVarN2 instanceof pq0.f) {
                    if (a0Var.r() == lq0.e.f299258g && ((pq0.f) rVarN2).f329814j == lq0.a.f299242f) {
                        z17 = true;
                    }
                    if (z17) {
                        y(rVarN2, listW);
                    } else {
                        a aVar2 = this.f281664n;
                        if (aVar2 != null) {
                            aVar2.b(hVar.f306224f, true);
                        }
                    }
                }
            }
        } else if (i18 == 3) {
            pq0.r rVarN3 = a0Var.n();
            MJTime mJTimeH = rVarN3 != null ? rVarN3.h() : MJTime.InvalidTime;
            a aVar3 = this.f281664n;
            if (aVar3 != null) {
                kotlin.jvm.internal.o.d(mJTimeH);
                aVar3.a(mJTimeH);
            }
        }
        List list2 = this.f281663m;
        if (list2 == null) {
            kotlin.jvm.internal.o.o("storylineSegmentInfos");
            throw null;
        }
        c0 c0VarA = h0.a(new n(list2, listW), true);
        this.f281663m = listW;
        c0VarA.b(this);
    }

    public final List w() {
        mq0.h hVar = this.f281658e;
        hVar.f306222d.b();
        a0 a0Var = this.f281657d;
        List list = a0Var.f329777g.f329857e;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            pq0.r segmentViewModel = (pq0.r) next;
            kotlin.jvm.internal.o.g(segmentViewModel, "segmentViewModel");
            bg.m mVar = segmentViewModel.f329849c;
            MJID mjid = segmentViewModel.f329848b;
            arrayList.add(new p(mjid, mVar, hVar.b(mjid, false), i16 == 0, i16 == ((ArrayList) a0Var.f329777g.f329857e).size() - 1));
            i16 = i17;
        }
        return arrayList;
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: x */
    public void onBindViewHolder(f holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        List list = this.f281663m;
        if (list == null) {
            kotlin.jvm.internal.o.o("storylineSegmentInfos");
            throw null;
        }
        p data = (p) list.get(i16);
        kotlin.jvm.internal.o.g(data, "data");
        holder.k(data.f281681e);
        bg.m mVar = data.f281678b;
        Objects.toString(mVar);
        MJID mjid = data.f281677a;
        Objects.toString(mjid);
        if (mVar == bg.m.Transition) {
            return;
        }
        holder.f281654e = mjid;
        h hVar = holder.f281655f;
        if (!hVar.f281661h) {
            TimelineAdapterInnerContainer timelineAdapterInnerContainerH = holder.h();
            timelineAdapterInnerContainerH.f65207e = data.f281679c;
            timelineAdapterInnerContainerH.f65208f = data.f281680d;
        }
        kotlinx.coroutines.l.d(hVar.f281662i, p1.f293216c, null, new b(hVar, data, null), 2, null);
        TimelineAdapterInnerContainer timelineAdapterInnerContainerH2 = holder.h();
        MJID mjid2 = data.f281677a;
        a0 a0Var = hVar.f281657d;
        mq0.h hVar2 = hVar.f281658e;
        oq0.n nVar = hVar.f281659f;
        timelineAdapterInnerContainerH2.a(nVar, mjid2, a0Var, hVar2, nVar.b(), mVar == bg.m.ImageClip);
        holder.h().setGapWidth(hVar.f281660g);
    }

    public final boolean y(pq0.r rVar, List list) {
        Object next;
        Object next2;
        Rect rect;
        Rect rect2;
        List list2 = this.f281663m;
        Integer numValueOf = null;
        if (list2 == null) {
            kotlin.jvm.internal.o.o("storylineSegmentInfos");
            throw null;
        }
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((p) next).f281677a, rVar.f329848b)) {
                break;
            }
        }
        p pVar = (p) next;
        Integer numValueOf2 = (pVar == null || (rect2 = pVar.f281681e) == null) ? null : Integer.valueOf(rect2.width());
        Iterator it5 = list.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (kotlin.jvm.internal.o.b(((p) next2).f281677a, rVar.f329848b)) {
                break;
            }
        }
        p pVar2 = (p) next2;
        if (pVar2 != null && (rect = pVar2.f281681e) != null) {
            numValueOf = Integer.valueOf(rect.width());
        }
        if (numValueOf2 == null || numValueOf == null) {
            return false;
        }
        double dIntValue = this.f281658e.f306224f + (numValueOf.intValue() - numValueOf2.intValue());
        if (dIntValue < 0.0d) {
            dIntValue = 0.0d;
        }
        a aVar = this.f281664n;
        if (aVar != null) {
            aVar.b(dIntValue, false);
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16, List payloads) {
        f holder = (f) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i16);
            return;
        }
        Object obj = payloads.get(0);
        if (obj == o.f281674d || obj == o.f281675e) {
            List list = this.f281663m;
            if (list != null) {
                holder.k(((p) list.get(i16)).f281681e);
            } else {
                kotlin.jvm.internal.o.o("storylineSegmentInfos");
                throw null;
            }
        }
    }
}
