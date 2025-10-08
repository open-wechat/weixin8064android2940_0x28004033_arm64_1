package wp0;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.ReplaceStyleView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.WhenPickerView;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.MJSlidingTabLayout;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Iterator;
import rq0.k9;

/* loaded from: classes6.dex */
public final class q extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k implements xp0.h {
    public d A;
    public final o B;
    public final p C;

    /* renamed from: y */
    public final oh5.g f394150y;

    /* renamed from: z */
    public xo0.d f394151z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f394150y = oh5.h.a(new n(this));
        this.f394151z = xo0.d.f425696d;
        this.B = new o(this);
        this.C = new p();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new c(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /* renamed from: T3 */
    public void q4(BaseComposingPanel baseComposingPanel) throws Resources.NotFoundException {
        c panel = (c) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new xo0.e(getString(R.string.lln), xo0.d.f425696d, new WhenPickerView(getActivity(), null, 0, 6, null)));
        arrayList.add(new xo0.e(getString(R.string.llo), xo0.d.f425697e, new ReplaceStyleView(getActivity(), null, 0, 6, null)));
        o tabChangeListener = this.B;
        kotlin.jvm.internal.o.g(tabChangeListener, "tabChangeListener");
        p whenWhereCallback = this.C;
        kotlin.jvm.internal.o.g(whenWhereCallback, "whenWhereCallback");
        ro0.d dVar = new ro0.d(arrayList);
        MJSlidingTabLayout toolbarTabLayout = panel.getToolbarTabLayout();
        if (toolbarTabLayout != null) {
            panel.L = tabChangeListener;
            ArrayList arrayList2 = panel.f394126J;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            ViewPager viewPager = panel.I;
            if (viewPager == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            viewPager.setAdapter(dVar);
            ViewPager viewPager2 = panel.I;
            if (viewPager2 == null) {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
            toolbarTabLayout.setViewPager(viewPager2);
            toolbarTabLayout.setOnTabSelectListener(panel.K);
        }
        panel.setSelectedCallback(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.maas.moviecomposing.segments.Segment] */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) throws Resources.NotFoundException {
        c panel = (c) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        ?? destSegment$plugin_mj_template_release = panel.getDestSegment$plugin_mj_template_release();
        WhenWhereSegment whenWhereSegment = destSegment$plugin_mj_template_release;
        if (destSegment$plugin_mj_template_release == 0) {
            String str = z.f182616a;
            whenWhereSegment = null;
        }
        if (whenWhereSegment == null) {
            return;
        }
        xo0.d dVar = this.f394151z;
        xo0.d dVar2 = xo0.d.f425696d;
        if (dVar == dVar2) {
            g4();
        }
        if (whenWhereSegment instanceof WhenWhereSegment) {
            this.A = f4(whenWhereSegment);
            yp0.h hVarE4 = e4();
            d dVar3 = this.A;
            kotlinx.coroutines.l.d(hVarE4.f438292b, null, null, new yp0.d(hVarE4, dVar3 != null ? dVar3.f394127a : null, null), 3, null);
        }
        e4().f438295e.observe(Q3(), new j(this, whenWhereSegment, panel));
        I3().f347884f.observe(Q3(), new k(this));
        Iterator it = panel.f394126J.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else {
                if (((xo0.e) it.next()).f425700b == dVar2) {
                    break;
                } else {
                    i16++;
                }
            }
        }
        MJSlidingTabLayout toolbarTabLayout = panel.getToolbarTabLayout();
        if (toolbarTabLayout != null) {
            toolbarTabLayout.e(i16, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0086  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 262
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp0.q.V3():void");
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        k9 k9VarJ3 = J3();
        c cVar = (c) this.f65158w;
        if (cVar == null || (panelLevel = cVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void a4(BaseComposingPanel baseComposingPanel) {
        c panel = (c) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new l(this, null), 3, null);
    }

    public final yp0.h e4() {
        return (yp0.h) ((oh5.n) this.f394150y).getValue();
    }

    public final d f4(WhenWhereSegment whenWhereSegment) {
        whenWhereSegment.getClass();
        Timeline timelineD = whenWhereSegment.D();
        String strG0 = timelineD != null ? WhenWhereSegment.G0(whenWhereSegment, timelineD) : "";
        long jI0 = whenWhereSegment.I0();
        GeographicInfo geographicInfoH0 = whenWhereSegment.H0();
        return new d(strG0, jI0, geographicInfoH0 != null ? geographicInfoH0.getName() : null);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0297  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g4() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp0.q.g4():void");
    }

    @Override // xp0.h
    public void k1(vp0.a stickerData) {
        kotlin.jvm.internal.o.g(stickerData, "stickerData");
        yp0.h hVarE4 = e4();
        hVarE4.getClass();
        kotlinx.coroutines.l.d(hVarE4.f438292b, null, null, new yp0.e(stickerData, hVarE4, vp0.b.f385289f, null), 3, null);
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        e4().d();
    }
}
