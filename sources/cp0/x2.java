package cp0;

import android.content.DialogInterface;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import rq0.pb;

/* loaded from: classes6.dex */
public final class x2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f205103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i1 f205104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f7 f205105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f205106g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f205107h;

    public x2(pq0.a0 a0Var, i1 i1Var, f7 f7Var, float f16, boolean z16) {
        this.f205103d = a0Var;
        this.f205104e = i1Var;
        this.f205105f = f7Var;
        this.f205106g = f16;
        this.f205107h = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        pq0.a0 a0Var = this.f205103d;
        Iterator it = ((ArrayList) a0Var.f329777g.f329857e).iterator();
        while (true) {
            if (!it.hasNext()) {
                i1 i1Var = this.f205104e;
                v3.a(a0Var, i1Var);
                i1Var.G3().S3();
                pb pbVarL3 = i1Var.L3();
                kotlin.jvm.internal.o.f(pbVarL3, "<get-timelineUIC>(...)");
                f7 f7Var = this.f205105f;
                String string = f7Var.getContext().getString(R.string.m1v);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                pbVarL3.l4(string, null);
                f7Var.D = false;
                f7Var.e(true, true);
                return;
            }
            pq0.r rVar = (pq0.r) it.next();
            pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
            if (cVar != null) {
                cVar.B(this.f205106g);
                ClipSegment clipSegment = cVar.f329799p;
                clipSegment.getClass();
                Timeline timelineD = clipSegment.D();
                if (timelineD != null) {
                    ClipSegment.I0(clipSegment, this.f205107h, timelineD);
                }
            }
        }
    }
}
