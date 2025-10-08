package cp0;

import android.content.DialogInterface;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import rq0.pb;

/* loaded from: classes6.dex */
public final class l1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f204893d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ClipSegment f204894e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204895f;

    public l1(i1 i1Var, ClipSegment clipSegment, ip0.g gVar) {
        this.f204893d = i1Var;
        this.f204894e = clipSegment;
        this.f204895f = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        pq0.v vVar;
        List list;
        i1 i1Var = this.f204893d;
        pq0.a0 a0VarK4 = i1Var.k4();
        ClipSegment clipSegment = this.f204894e;
        if (a0VarK4 != null && (vVar = a0VarK4.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            int i17 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                Segment segment = ((pq0.r) next).f329847a;
                ClipSegment clipSegment2 = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment2 != null) {
                    float fP1 = clipSegment.p1();
                    Timeline timelineD = clipSegment2.D();
                    if (timelineD != null) {
                        ClipSegment.O0(clipSegment2, fP1, timelineD);
                    }
                    float fR1 = clipSegment.r1();
                    Timeline timelineD2 = clipSegment2.D();
                    if (timelineD2 != null) {
                        ClipSegment.R0(clipSegment2, fR1, timelineD2);
                    }
                    float fT1 = clipSegment.t1();
                    Timeline timelineD3 = clipSegment2.D();
                    if (timelineD3 != null) {
                        ClipSegment.S0(clipSegment2, fT1, timelineD3);
                    }
                    float fW1 = clipSegment.w1();
                    Timeline timelineD4 = clipSegment2.D();
                    if (timelineD4 != null) {
                        ClipSegment.j1(clipSegment2, fW1, timelineD4);
                    }
                    float fY1 = clipSegment.y1();
                    Timeline timelineD5 = clipSegment2.D();
                    if (timelineD5 != null) {
                        ClipSegment.l1(clipSegment2, fY1, timelineD5);
                    }
                    float fU1 = clipSegment.u1();
                    Timeline timelineD6 = clipSegment2.D();
                    if (timelineD6 != null) {
                        ClipSegment.N0(clipSegment2, fU1, timelineD6);
                    }
                }
                i17 = i18;
            }
        }
        i1Var.G3().S3();
        i1Var.E3().S3(clipSegment.p1(), clipSegment.r1(), clipSegment.t1(), clipSegment.w1(), clipSegment.y1(), clipSegment.u1());
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        ip0.g gVar = this.f204895f;
        String string = gVar.getContext().getString(R.string.m1q);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        gVar.D = false;
        gVar.e(true, true);
    }
}
