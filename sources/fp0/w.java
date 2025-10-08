package fp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialPack;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import cp0.i1;
import java.util.List;
import java.util.Map;
import pq0.a0;
import rq0.y8;

/* loaded from: classes6.dex */
public final class w implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final u f232557d;

    /* renamed from: e, reason: collision with root package name */
    public final i1 f232558e;

    public w(u filterPanel, i1 clipPanelUIC) {
        kotlin.jvm.internal.o.g(filterPanel, "filterPanel");
        kotlin.jvm.internal.o.g(clipPanelUIC, "clipPanelUIC");
        this.f232557d = filterPanel;
        this.f232558e = clipPanelUIC;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        i1 i1Var;
        pq0.r rVarH4;
        pq0.r rVarK;
        gp0.c cVar = (gp0.c) obj;
        if (cVar == null || (rVarH4 = (i1Var = this.f232558e).h4()) == null) {
            return;
        }
        gp0.i iVar = cVar.f255103c;
        boolean z16 = iVar instanceof gp0.g;
        String strV0 = null;
        u uVar = this.f232557d;
        Segment segment = rVarH4.f329847a;
        if (z16) {
            MJMaterialPack mJMaterialPack = cVar.f255101a;
            List listA = mJMaterialPack != null ? mJMaterialPack.a() : null;
            if (listA == null) {
                return;
            }
            ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment != null) {
                Timeline timelineD = clipSegment.D();
                strV0 = timelineD != null ? ClipSegment.v0(clipSegment, timelineD) : "";
            }
            uVar.Q(listA, strV0);
            return;
        }
        if (iVar instanceof gp0.e) {
            gp0.e eVar = (gp0.e) iVar;
            y8 y8VarG3 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
            uVar.R(eVar.f255105a, true);
            gp0.a aVar = eVar.f255105a;
            if (aVar.f255098b == lo0.i.f298887f) {
                ClipSegment clipSegment2 = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment2 != null) {
                    String str = aVar.f255097a.f29674b;
                    Timeline timelineD2 = clipSegment2.D();
                    if (timelineD2 != null) {
                        ClipSegment.k1(clipSegment2, str, timelineD2);
                    }
                }
                y8VarG3.S3();
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.o.b(iVar, gp0.d.f255104a)) {
            return;
        }
        if (iVar instanceof gp0.h) {
            gp0.h hVar = (gp0.h) iVar;
            y8 y8VarG32 = i1Var.G3();
            kotlin.jvm.internal.o.f(y8VarG32, "<get-playbackControlUIC>(...)");
            uVar.R(hVar.f255108a, true);
            ClipSegment clipSegment3 = segment instanceof ClipSegment ? (ClipSegment) segment : null;
            if (clipSegment3 != null) {
                String str2 = hVar.f255108a.f255097a.f29674b;
                Timeline timelineD3 = clipSegment3.D();
                if (timelineD3 != null) {
                    ClipSegment.k1(clipSegment3, str2, timelineD3);
                }
            }
            y8VarG32.S3();
            return;
        }
        if (iVar instanceof gp0.f) {
            for (Map.Entry entry : ((gp0.f) iVar).f255106a.entrySet()) {
                MJID mjid = (MJID) entry.getKey();
                gp0.m mVar = (gp0.m) entry.getValue();
                a0 a0Var = i1Var.L3().f348262w;
                Segment segment2 = (a0Var == null || (rVarK = a0Var.K(mjid)) == null) ? null : rVarK.f329847a;
                ClipSegment clipSegment4 = segment2 instanceof ClipSegment ? (ClipSegment) segment2 : null;
                if (clipSegment4 != null) {
                    String str3 = mVar.f255124a;
                    Timeline timelineD4 = clipSegment4.D();
                    if (timelineD4 != null) {
                        ClipSegment.k1(clipSegment4, str3, timelineD4);
                    }
                }
                if (clipSegment4 != null) {
                    float f16 = mVar.f255125b;
                    Timeline timelineD5 = clipSegment4.D();
                    if (timelineD5 != null) {
                        ClipSegment.G0(clipSegment4, f16, timelineD5);
                    }
                }
            }
            kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new v(this, null), 3, null);
        }
    }
}
