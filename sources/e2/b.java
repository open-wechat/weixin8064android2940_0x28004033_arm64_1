package e2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class b extends d0 {

    /* renamed from: b, reason: collision with root package name */
    public float[] f217742b;

    /* renamed from: c, reason: collision with root package name */
    public final List f217743c;

    /* renamed from: d, reason: collision with root package name */
    public List f217744d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f217745e;

    /* renamed from: f, reason: collision with root package name */
    public a2.p0 f217746f;

    /* renamed from: g, reason: collision with root package name */
    public c0 f217747g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f217748h;

    /* renamed from: i, reason: collision with root package name */
    public String f217749i;

    /* renamed from: j, reason: collision with root package name */
    public float f217750j;

    /* renamed from: k, reason: collision with root package name */
    public float f217751k;

    /* renamed from: l, reason: collision with root package name */
    public float f217752l;

    /* renamed from: m, reason: collision with root package name */
    public float f217753m;

    /* renamed from: n, reason: collision with root package name */
    public float f217754n;

    /* renamed from: o, reason: collision with root package name */
    public float f217755o;

    /* renamed from: p, reason: collision with root package name */
    public float f217756p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f217757q;

    public b() {
        super(null);
        this.f217743c = new ArrayList();
        int i16 = p1.f217927a;
        this.f217744d = ph5.p0.f327427d;
        this.f217745e = true;
        this.f217749i = "";
        this.f217753m = 1.0f;
        this.f217754n = 1.0f;
        this.f217757q = true;
    }

    @Override // e2.d0
    public void a(c2.i iVar) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        if (this.f217757q) {
            float[] fArrA = this.f217742b;
            if (fArrA == null) {
                fArrA = a2.j0.a(null, 1, null);
                this.f217742b = fArrA;
            } else {
                a2.j0.d(fArrA);
            }
            a2.j0.e(fArrA, this.f217751k + this.f217755o, this.f217752l + this.f217756p, 0.0f, 4, null);
            double d16 = (this.f217750j * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d16);
            float fSin = (float) Math.sin(d16);
            float f16 = fArrA[0];
            float f17 = fArrA[4];
            float f18 = (fCos * f16) + (fSin * f17);
            float f19 = -fSin;
            float f26 = (f16 * f19) + (f17 * fCos);
            float f27 = fArrA[1];
            float f28 = fArrA[5];
            float f29 = (fCos * f27) + (fSin * f28);
            float f36 = (f27 * f19) + (f28 * fCos);
            float f37 = fArrA[2];
            float f38 = fArrA[6];
            float f39 = (fCos * f37) + (fSin * f38);
            float f46 = (f37 * f19) + (f38 * fCos);
            float f47 = fArrA[3];
            float f48 = fArrA[7];
            float f49 = (fCos * f47) + (fSin * f48);
            float f56 = (f19 * f47) + (fCos * f48);
            fArrA[0] = f18;
            fArrA[1] = f29;
            fArrA[2] = f39;
            fArrA[3] = f49;
            fArrA[4] = f26;
            fArrA[5] = f36;
            fArrA[6] = f46;
            fArrA[7] = f56;
            float f57 = this.f217753m;
            float f58 = this.f217754n;
            fArrA[0] = f18 * f57;
            fArrA[1] = f29 * f57;
            fArrA[2] = f39 * f57;
            fArrA[3] = f49 * f57;
            fArrA[4] = f26 * f58;
            fArrA[5] = f36 * f58;
            fArrA[6] = f46 * f58;
            fArrA[7] = f56 * f58;
            fArrA[8] = fArrA[8] * 1.0f;
            fArrA[9] = fArrA[9] * 1.0f;
            fArrA[10] = fArrA[10] * 1.0f;
            fArrA[11] = fArrA[11] * 1.0f;
            a2.j0.e(fArrA, -this.f217751k, -this.f217752l, 0.0f, 4, null);
            this.f217757q = false;
        }
        if (this.f217745e) {
            if (!this.f217744d.isEmpty()) {
                c0 c0Var = this.f217747g;
                if (c0Var == null) {
                    c0Var = new c0();
                    this.f217747g = c0Var;
                } else {
                    ((ArrayList) c0Var.f217772a).clear();
                }
                a2.p0 p0VarA = this.f217746f;
                if (p0VarA == null) {
                    p0VarA = a2.k.a();
                    this.f217746f = p0VarA;
                } else {
                    ((a2.i) p0VarA).c();
                }
                List nodes = this.f217744d;
                kotlin.jvm.internal.o.g(nodes, "nodes");
                ((ArrayList) c0Var.f217772a).addAll(nodes);
                c0Var.c(p0VarA);
            }
            this.f217745e = false;
        }
        c2.b bVar = (c2.b) iVar.u();
        long jB = bVar.b();
        bVar.a().c();
        c2.k kVar = bVar.f19071a;
        float[] fArr = this.f217742b;
        if (fArr != null) {
            c2.d dVar = (c2.d) kVar;
            dVar.getClass();
            ((c2.b) dVar.f19077a).a().v(fArr);
        }
        a2.p0 p0Var = this.f217746f;
        if ((!this.f217744d.isEmpty()) && p0Var != null) {
            c2.d dVar2 = (c2.d) kVar;
            dVar2.getClass();
            ((c2.b) dVar2.f19077a).a().o(p0Var, 1);
        }
        ArrayList arrayList = (ArrayList) this.f217743c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((d0) arrayList.get(i16)).a(iVar);
        }
        bVar.a().b();
        bVar.c(jB);
    }

    @Override // e2.d0
    public di5.a b() {
        return this.f217748h;
    }

    @Override // e2.d0
    public void d(di5.a aVar) {
        this.f217748h = aVar;
        ArrayList arrayList = (ArrayList) this.f217743c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            ((d0) arrayList.get(i16)).d(aVar);
        }
    }

    public final void e(int i16, int i17) {
        for (int i18 = 0; i18 < i17; i18++) {
            List list = this.f217743c;
            if (i16 < ((ArrayList) list).size()) {
                ((d0) ((ArrayList) list).get(i16)).d(null);
                ((ArrayList) list).remove(i16);
            }
        }
        c();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("VGroup: ");
        sb6.append(this.f217749i);
        ArrayList arrayList = (ArrayList) this.f217743c;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            d0 d0Var = (d0) arrayList.get(i16);
            sb6.append("\t");
            sb6.append(d0Var.toString());
            sb6.append("\n");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "sb.toString()");
        return string;
    }
}
