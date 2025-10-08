package cp0;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.TimelineAdapterInnerContainer;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class f5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f204802d;

    /* renamed from: e */
    public final pq0.a0 f204803e;

    /* renamed from: f */
    public final mq0.h f204804f;

    /* renamed from: g */
    public final oq0.n f204805g;

    /* renamed from: h */
    public final oh5.g f204806h;

    /* renamed from: i */
    public final oh5.g f204807i;

    /* renamed from: m */
    public final oh5.g f204808m;

    /* renamed from: n */
    public final ArrayList f204809n;

    /* renamed from: o */
    public b5 f204810o;

    public f5(Context context, pq0.a0 timelineVM, mq0.h timelineCalc, oq0.n thumbnailProviderManager) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(timelineVM, "timelineVM");
        kotlin.jvm.internal.o.g(timelineCalc, "timelineCalc");
        kotlin.jvm.internal.o.g(thumbnailProviderManager, "thumbnailProviderManager");
        this.f204802d = context;
        this.f204803e = timelineVM;
        this.f204804f = timelineCalc;
        this.f204805g = thumbnailProviderManager;
        this.f204806h = oh5.h.a(new d5(this));
        this.f204807i = oh5.h.a(new e5(this));
        this.f204808m = oh5.h.a(new c5(this));
        this.f204809n = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f204809n.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        a5 holder = (a5) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f204809n.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        jp0.p pVar = (jp0.p) obj;
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        Rect rect = pVar.f281681e;
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        itemView.setLayoutParams(layoutParams);
        holder.f204723e.getClass();
        bg.m mVar = pVar.f281678b;
        Objects.toString(mVar);
        Objects.toString(pVar.f281677a);
        if (mVar == bg.m.Transition) {
            return;
        }
        MJID mjid = pVar.f281677a;
        holder.f204724f = mjid;
        TimelineAdapterInnerContainer timelineAdapterInnerContainer = holder.f204723e;
        f5 f5Var = holder.f204725g;
        pq0.a0 a0Var = f5Var.f204803e;
        mq0.h hVar = f5Var.f204804f;
        oq0.n nVar = holder.f204722d;
        timelineAdapterInnerContainer.a(nVar, mjid, a0Var, hVar, nVar.b(), mVar == bg.m.ImageClip);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfh, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a5(this, viewInflate, this.f204805g);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewRecycled(androidx.recyclerview.widget.h3 h3Var) {
        a5 holder = (a5) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewRecycled(holder);
        MJID mjid = holder.f204724f;
        if (mjid != null) {
            holder.f204722d.a(mjid);
        }
        TimelineAdapterInnerContainer timelineAdapterInnerContainer = holder.f204723e;
        if (timelineAdapterInnerContainer.f65210h) {
            timelineAdapterInnerContainer.f65210h = false;
        }
    }

    public final void v(MJID segmentID, MJTime mJTime) {
        float fIntValue;
        MJTime startTime;
        MJTime ZeroTime;
        MJTime duration;
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        ArrayList arrayList = this.f204809n;
        arrayList.clear();
        mq0.h hVar = this.f204804f;
        hVar.a();
        pq0.a0 a0Var = this.f204803e;
        pq0.r rVarK = a0Var.K(segmentID);
        if (rVarK == null) {
            return;
        }
        bg.m mVar = bg.m.ImageClip;
        bg.m mVar2 = rVarK.f329849c;
        oh5.g gVar = this.f204808m;
        if (mVar2 != mVar) {
            MJTimeRange mJTimeRangeJ = rVarK.j();
            if (mJTimeRangeJ == null || (duration = mJTimeRangeJ.getDuration()) == null) {
                return;
            } else {
                fIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue() / ((float) duration.toSeconds());
            }
        } else {
            fIntValue = ((Number) ((oh5.n) gVar).getValue()).intValue() / ((float) rVarK.g().toSeconds());
        }
        androidx.lifecycle.j0 j0Var = a0Var.f329793w;
        if (!kotlin.jvm.internal.o.a((Float) j0Var.getValue(), fIntValue)) {
            j0Var.setValue(Float.valueOf(fIntValue));
        }
        hVar.a();
        hVar.f306222d.b();
        bg.m mVar3 = rVarK.f329849c;
        MJID mjid = rVarK.f329848b;
        arrayList.add(new jp0.p(mjid, mVar3, hVar.b(mjid, false), true, true));
        notifyDataSetChanged();
        b5 b5Var = this.f204810o;
        if (b5Var != null) {
            if (mJTime == null) {
                mJTime = rVarK.h();
            }
            pq0.r rVarK2 = a0Var.K(segmentID);
            if (rVarK2 == null) {
                ZeroTime = MJTime.ZeroTime;
                kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            } else if (rVarK2.i().containsTime(mJTime)) {
                MJTimeRange mJTimeRangeJ2 = rVarK2.j();
                if (mJTimeRangeJ2 == null || (startTime = mJTimeRangeJ2.getStartTime()) == null) {
                    startTime = MJTime.ZeroTime;
                }
                ZeroTime = startTime.add(mJTime.sub(rVarK2.h()));
                kotlin.jvm.internal.o.f(ZeroTime, "add(...)");
            } else {
                ZeroTime = MJTime.ZeroTime;
                kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
            }
            b5Var.a(ZeroTime, rVarK.f329847a);
        }
    }
}
