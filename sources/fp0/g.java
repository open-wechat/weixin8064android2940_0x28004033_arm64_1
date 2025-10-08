package fp0;

import android.content.DialogInterface;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import cp0.i1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import pq0.a0;
import rq0.pb;

/* loaded from: classes6.dex */
public final class g implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f232532d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f232533e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gp0.k f232534f;

    public g(u uVar, h hVar, gp0.k kVar) {
        this.f232532d = uVar;
        this.f232533e = hVar;
        this.f232534f = kVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        pq0.v vVar;
        List list;
        u uVar = this.f232532d;
        uVar.J();
        h hVar = this.f232533e;
        a0 a0VarK4 = hVar.f232536b.k4();
        if (a0VarK4 != null && (vVar = a0VarK4.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                pq0.r rVar = (pq0.r) it.next();
                Segment segment = rVar.f329847a;
                ClipSegment clipSegment = segment instanceof ClipSegment ? (ClipSegment) segment : null;
                if (clipSegment != null) {
                    String str = this.f232534f.f255113a;
                    Timeline timelineD = clipSegment.D();
                    if (timelineD != null) {
                        ClipSegment.k1(clipSegment, str, timelineD);
                    }
                }
                Segment segment2 = rVar.f329847a;
                ClipSegment clipSegment2 = segment2 instanceof ClipSegment ? (ClipSegment) segment2 : null;
                if (clipSegment2 != null) {
                    float filterIntensity = uVar.getFilterIntensity();
                    Timeline timelineD2 = clipSegment2.D();
                    if (timelineD2 != null) {
                        ClipSegment.G0(clipSegment2, filterIntensity, timelineD2);
                    }
                }
            }
        }
        i1 i1Var = hVar.f232536b;
        i1Var.G3().S3();
        pb pbVarL3 = i1Var.L3();
        kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
        String string = hVar.f232535a.getString(R.string.m1r);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        pbVarL3.l4(string, null);
        uVar.D = false;
        uVar.e(true, true);
    }
}
