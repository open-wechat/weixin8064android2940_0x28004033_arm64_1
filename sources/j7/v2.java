package j7;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public class v2 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f278009a;

    /* renamed from: b, reason: collision with root package name */
    public float f278010b;

    /* renamed from: c, reason: collision with root package name */
    public float f278011c;

    /* renamed from: d, reason: collision with root package name */
    public w2 f278012d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f278013e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f278014f;

    /* renamed from: g, reason: collision with root package name */
    public int f278015g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f278016h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f3 f278017i;

    public v2(f3 f3Var, a1 a1Var) {
        this.f278017i = f3Var;
        ArrayList arrayList = new ArrayList();
        this.f278009a = arrayList;
        this.f278012d = null;
        this.f278013e = false;
        this.f278014f = true;
        this.f278015g = -1;
        if (a1Var == null) {
            return;
        }
        a1Var.h(this);
        if (this.f278016h) {
            this.f278012d.b((w2) arrayList.get(this.f278015g));
            arrayList.set(this.f278015g, this.f278012d);
            this.f278016h = false;
        }
        w2 w2Var = this.f278012d;
        if (w2Var != null) {
            arrayList.add(w2Var);
        }
    }

    @Override // j7.b1
    public void a(float f16, float f17) {
        boolean z16 = this.f278016h;
        List list = this.f278009a;
        if (z16) {
            this.f278012d.b((w2) list.get(this.f278015g));
            list.set(this.f278015g, this.f278012d);
            this.f278016h = false;
        }
        w2 w2Var = this.f278012d;
        if (w2Var != null) {
            list.add(w2Var);
        }
        this.f278010b = f16;
        this.f278011c = f17;
        this.f278012d = new w2(this.f278017i, f16, f17, 0.0f, 0.0f);
        this.f278015g = list.size();
    }

    @Override // j7.b1
    public void b(float f16, float f17) {
        this.f278012d.a(f16, f17);
        this.f278009a.add(this.f278012d);
        f3 f3Var = this.f278017i;
        w2 w2Var = this.f278012d;
        this.f278012d = new w2(f3Var, f16, f17, f16 - w2Var.f278025a, f17 - w2Var.f278026b);
        this.f278016h = false;
    }

    @Override // j7.b1
    public void c(float f16, float f17, float f18, float f19) {
        this.f278012d.a(f16, f17);
        this.f278009a.add(this.f278012d);
        this.f278012d = new w2(this.f278017i, f18, f19, f18 - f16, f19 - f17);
        this.f278016h = false;
    }

    @Override // j7.b1
    public void close() {
        this.f278009a.add(this.f278012d);
        b(this.f278010b, this.f278011c);
        this.f278016h = true;
    }

    @Override // j7.b1
    public void d(float f16, float f17, float f18, float f19, float f26, float f27) {
        if (this.f278014f || this.f278013e) {
            this.f278012d.a(f16, f17);
            this.f278009a.add(this.f278012d);
            this.f278013e = false;
        }
        this.f278012d = new w2(this.f278017i, f26, f27, f26 - f18, f27 - f19);
        this.f278016h = false;
    }

    @Override // j7.b1
    public void e(float f16, float f17, float f18, boolean z16, boolean z17, float f19, float f26) {
        this.f278013e = true;
        this.f278014f = false;
        w2 w2Var = this.f278012d;
        f3.a(w2Var.f278025a, w2Var.f278026b, f16, f17, f18, z16, z17, f19, f26, this);
        this.f278014f = true;
        this.f278016h = false;
    }
}
