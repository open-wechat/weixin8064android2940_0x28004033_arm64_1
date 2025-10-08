package l0;

import android.content.Context;
import android.view.LayoutInflater;

/* loaded from: classes12.dex */
public abstract class d implements g0 {

    /* renamed from: d */
    public final Context f294856d;

    /* renamed from: e */
    public Context f294857e;

    /* renamed from: f */
    public r f294858f;

    /* renamed from: g */
    public final LayoutInflater f294859g;

    /* renamed from: h */
    public f0 f294860h;

    /* renamed from: i */
    public final int f294861i;

    /* renamed from: m */
    public final int f294862m;

    /* renamed from: n */
    public i0 f294863n;

    /* renamed from: o */
    public int f294864o;

    public d(Context context, int i16, int i17) {
        this.f294856d = context;
        this.f294859g = LayoutInflater.from(context);
        this.f294861i = i16;
        this.f294862m = i17;
    }

    @Override // l0.g0
    public void g(f0 f0Var) {
        this.f294860h = f0Var;
    }

    @Override // l0.g0
    public int getId() {
        return this.f294864o;
    }

    @Override // l0.g0
    public boolean i(r rVar, u uVar) {
        return false;
    }

    @Override // l0.g0
    public boolean j(r rVar, u uVar) {
        return false;
    }
}
