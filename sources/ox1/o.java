package ox1;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import iw1.j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.pm6;

/* loaded from: classes14.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public f f323038a;

    /* renamed from: c, reason: collision with root package name */
    public WeakReference f323040c;

    /* renamed from: d, reason: collision with root package name */
    public Pair f323041d;

    /* renamed from: f, reason: collision with root package name */
    public boolean f323043f;

    /* renamed from: h, reason: collision with root package name */
    public int f323045h;

    /* renamed from: i, reason: collision with root package name */
    public long f323046i;

    /* renamed from: b, reason: collision with root package name */
    public final List f323039b = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public final n f323042e = new n(this);

    /* renamed from: g, reason: collision with root package name */
    public final m f323044g = new m(this);

    public static final void a(o oVar, View view, String str, Object obj, g gVar) {
        f fVar;
        oVar.getClass();
        int id6 = view.getId();
        p pVar = q.f323047a;
        String strC = id6 == -1 ? pVar.c(view) : pVar.b(view);
        String strT = view.getId() == -1 ? strC : fx1.b.t(view.getId());
        pm6 pm6Var = new pm6();
        pm6Var.f407503e = strC;
        pm6Var.f407502d = strT;
        pm6Var.f407510o = System.currentTimeMillis();
        pm6Var.f407508m = view.hashCode();
        pm6Var.f407504f = fx1.b.h(view.getClass().getName());
        if (obj != null) {
            str = obj.getClass().getName();
        }
        pm6Var.f407506h = fx1.b.h(str);
        pm6Var.f407507i = gVar.f323027d;
        pm6Var.f407516u = view instanceof ViewGroup ? 1 : 0;
        if (gVar != g.f323015e && (fVar = oVar.f323038a) != null) {
            ((j) fVar).a(view, pm6Var);
        }
        int iHashCode = view.hashCode();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iHashCode != oVar.f323045h || jCurrentTimeMillis - oVar.f323046i >= 500) {
            oVar.f323045h = iHashCode;
            oVar.f323046i = jCurrentTimeMillis;
            Iterator it = ((ArrayList) oVar.f323039b).iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) it.next();
                if (gVar == g.f323016f) {
                    j0Var.Q(view);
                } else if (gVar == g.f323015e) {
                    j0Var.U(view);
                } else if (gVar == g.f323017g) {
                    j0Var.E(view);
                } else if (gVar == g.f323018h) {
                    j0Var.a0(view);
                } else if (gVar == g.f323019i) {
                    j0Var.D(view);
                } else if (gVar == g.f323020m) {
                    j0Var.y(view);
                } else if (gVar == g.f323021n) {
                    j0Var.A(view);
                } else if (gVar == g.f323023p) {
                    j0Var.F(view);
                } else {
                    j0Var.V(view);
                }
            }
        }
    }
}
