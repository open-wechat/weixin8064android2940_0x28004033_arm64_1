package np0;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u2 f313180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f313181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f313182f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Float f313183g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Float f313184h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(u2 u2Var, j2 j2Var, float f16, Float f17, Float f18) {
        super(1);
        this.f313180d = u2Var;
        this.f313181e = j2Var;
        this.f313182f = f16;
        this.f313183g = f17;
        this.f313184h = f18;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pq0.a0 a0VarT4;
        pq0.o oVarO;
        pq0.a0 a0VarT42;
        pq0.v vVar;
        List list;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        this.f313180d.H();
        j2 j2Var = this.f313181e;
        pq0.a0 a0VarT43 = j2Var.t4();
        List list2 = a0VarT43 != null ? a0VarT43.f329777g.f329859g : null;
        float f16 = this.f313182f;
        if (list2 != null) {
            Iterator it5 = list2.iterator();
            while (it5.hasNext()) {
                ((pq0.q) it5.next()).B(f16);
            }
        }
        j2Var.H = f16;
        Float f17 = this.f313183g;
        if (f17 != null && (a0VarT42 = j2Var.t4()) != null && (vVar = a0VarT42.f329777g) != null && (list = vVar.f329857e) != null) {
            Iterator it6 = ((ArrayList) list).iterator();
            while (it6.hasNext()) {
                pq0.r rVar = (pq0.r) it6.next();
                if (rVar.l()) {
                    pq0.c cVar = rVar instanceof pq0.c ? (pq0.c) rVar : null;
                    if (cVar != null) {
                        cVar.B(f17.floatValue());
                    }
                }
            }
        }
        Float f18 = this.f313184h;
        if (f18 != null && (a0VarT4 = j2Var.t4()) != null && (oVarO = a0VarT4.o()) != null) {
            oVarO.B(f18.floatValue());
        }
        kotlinx.coroutines.l.d(j2Var.getMainScope(), null, null, new o1(j2Var, null), 3, null);
        return Boolean.TRUE;
    }
}
