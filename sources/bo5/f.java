package bo5;

import java.util.ArrayList;
import java.util.List;
import rn5.m;
import rn5.r;
import un5.j;

/* loaded from: classes14.dex */
public final class f implements m {

    /* renamed from: d, reason: collision with root package name */
    public final r f17264d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17265e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f17266f;

    /* renamed from: g, reason: collision with root package name */
    public List f17267g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f17268h;

    public f(r rVar) {
        this.f17264d = rVar;
    }

    @Override // rn5.m
    public void a(Object obj) {
        this.f17264d.a(obj);
    }

    public void b(Object obj, j jVar) {
        if (!this.f17268h) {
            synchronized (this) {
                this.f17265e = false;
                if (this.f17266f) {
                    if (this.f17267g == null) {
                        this.f17267g = new ArrayList();
                    }
                    this.f17267g.add(obj);
                    return;
                }
                this.f17268h = true;
            }
        }
        jVar.a(this.f17264d, obj);
    }

    @Override // rn5.m
    public void d() {
        this.f17264d.d();
    }

    @Override // rn5.m
    public void onError(Throwable th6) {
        this.f17264d.onError(th6);
    }
}
