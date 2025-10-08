package h9;

import android.content.Context;

/* loaded from: classes8.dex */
public final class r implements j {

    /* renamed from: a */
    public final Context f260020a;

    /* renamed from: b */
    public final m0 f260021b;

    /* renamed from: c */
    public final j f260022c;

    public r(Context context, m0 m0Var, j jVar) {
        this.f260020a = context.getApplicationContext();
        this.f260021b = m0Var;
        this.f260022c = jVar;
    }

    @Override // h9.j
    public k createDataSource() {
        return new q(this.f260020a, this.f260021b, this.f260022c.createDataSource());
    }
}
