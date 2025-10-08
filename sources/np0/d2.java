package np0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class d2 implements ap0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j2 f313094a;

    public d2(j2 j2Var) {
        this.f313094a = j2Var;
    }

    @Override // ap0.a
    public void a(MJID segmentID, String roleID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        j2 j2Var = this.f313094a;
        pq0.q qVarH4 = j2Var.L3().h4(segmentID);
        if (qVarH4 == null) {
            return;
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new a2(j2Var, qVarH4, segmentID, null), 3, null);
    }

    @Override // ap0.a
    public void b(MJID segmentID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        j2.j4(this.f313094a, segmentID, ho0.w.f263608e);
    }

    @Override // ap0.a
    public void c(op0.c timbreInfo) {
        kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
    }

    @Override // ap0.a
    public void d(op0.c timbreInfo) {
        MJID mjid;
        kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
        Segment segment = timbreInfo.f321276b;
        if (segment == null || (mjid = segment.f29972a) == null) {
            return;
        }
        j2 j2Var = this.f313094a;
        pq0.q qVarH4 = j2Var.L3().h4(mjid);
        if (qVarH4 == null) {
            return;
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new c2(qVarH4, j2Var, null), 3, null);
    }

    @Override // ap0.a
    public void e(do0.e roleResult) {
        r6 r6Var;
        kotlin.jvm.internal.o.g(roleResult, "roleResult");
        j2 j2Var = this.f313094a;
        pq0.q qVarH4 = j2Var.L3().h4(roleResult.f215122a);
        if (qVarH4 == null || (r6Var = roleResult.f215125d) == null) {
            return;
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new b2(this.f313094a, roleResult, qVarH4, r6Var, null), 3, null);
    }

    @Override // ap0.a
    public boolean f(op0.c timbreInfo) {
        List list;
        kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
        boolean zB = timbreInfo.b();
        j2 j2Var = this.f313094a;
        MJMaterialInfo mJMaterialInfo = timbreInfo.f321275a;
        if (zB) {
            j2Var.n4(new x1(j2Var));
        } else {
            j2Var.n4(new y1(op0.f.a(mJMaterialInfo), mJMaterialInfo.f29676d));
            pq0.a0 a0VarT4 = j2Var.t4();
            if (a0VarT4 != null && (list = a0VarT4.f329777g.f329859g) != null) {
                Objects.toString(timbreInfo);
                ap0.a0 a0VarR4 = j2Var.r4();
                bg.m mVar = bg.m.Narration;
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    Segment segment = ((pq0.q) it.next()).f329847a;
                    kotlin.jvm.internal.o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.NarrationSegment");
                    ko0.t tVarF = do0.a.f((NarrationSegment) segment, mJMaterialInfo);
                    if (tVarF != null) {
                        arrayList.add(tVarF);
                    }
                }
                a0VarR4.h4(mVar, arrayList);
            }
        }
        if (!kotlin.jvm.internal.o.b(j2Var.E, mJMaterialInfo)) {
            String string = j2Var.getContext().getString(R.string.f48333hj);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            s65.a1.f(new w1(j2Var, string));
        }
        j2Var.E = mJMaterialInfo;
        d05.e.launchUI$default(j2Var, null, null, new z1(j2Var, null), 3, null);
        return true;
    }

    @Override // ap0.a
    public void g(op0.c timbreInfo) {
        MJID mjid;
        kotlin.jvm.internal.o.g(timbreInfo, "timbreInfo");
        Segment segment = timbreInfo.f321276b;
        if (segment == null || (mjid = segment.f29972a) == null) {
            return;
        }
        j2 j2Var = this.f313094a;
        pq0.q qVarH4 = j2Var.L3().h4(mjid);
        if (qVarH4 != null && timbreInfo.b()) {
            j2.g4(j2Var, qVarH4);
        }
    }
}
