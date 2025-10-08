package cp0;

import android.content.DialogInterface;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.AdjustSeekBar;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class n1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f204926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ip0.g f204927e;

    public n1(i1 i1Var, ip0.g gVar) {
        this.f204926d = i1Var;
        this.f204927e = gVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        pq0.v vVar;
        List list;
        i1 i1Var = this.f204926d;
        pq0.a0 a0VarK4 = i1Var.k4();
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
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null) {
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        ClipSegment.O0(clipSegment, 0.0f, timelineD);
                    }
                    Timeline timelineD2 = clipSegment.D();
                    if (timelineD2 != null) {
                        ClipSegment.R0(clipSegment, 0.0f, timelineD2);
                    }
                    Timeline timelineD3 = clipSegment.D();
                    if (timelineD3 != null) {
                        ClipSegment.S0(clipSegment, 0.0f, timelineD3);
                    }
                    Timeline timelineD4 = clipSegment.D();
                    if (timelineD4 != null) {
                        ClipSegment.j1(clipSegment, 0.0f, timelineD4);
                    }
                    Timeline timelineD5 = clipSegment.D();
                    if (timelineD5 != null) {
                        ClipSegment.l1(clipSegment, 0.0f, timelineD5);
                    }
                    Timeline timelineD6 = clipSegment.D();
                    if (timelineD6 != null) {
                        ClipSegment.N0(clipSegment, 0.0f, timelineD6);
                    }
                }
                i17 = i18;
            }
        }
        i1Var.G3().S3();
        ip0.g gVar = this.f204927e;
        List list2 = gVar.U;
        if (list2 == null) {
            kotlin.jvm.internal.o.o("colorAdjItems");
            throw null;
        }
        Iterator it5 = ((ArrayList) list2).iterator();
        while (it5.hasNext()) {
            ((ip0.a) it5.next()).a(0.0f);
        }
        AdjustSeekBar adjustSeekBar = gVar.N;
        if (adjustSeekBar == null) {
            kotlin.jvm.internal.o.o("seekbar");
            throw null;
        }
        adjustSeekBar.setProgress(0.0f);
        gVar.L(0.0f);
    }
}
