package androidx.fragment.app;

import android.content.Context;

/* loaded from: classes12.dex */
public class m extends n {

    /* renamed from: c */
    public final boolean f7063c;

    /* renamed from: d */
    public boolean f7064d;

    /* renamed from: e */
    public p0 f7065e;

    public m(m3 m3Var, c4.h hVar, boolean z16) {
        super(m3Var, hVar);
        this.f7064d = false;
        this.f7063c = z16;
    }

    public p0 c(Context context) {
        if (this.f7064d) {
            return this.f7065e;
        }
        m3 m3Var = this.f7082a;
        p0 p0VarA = r0.a(context, m3Var.f7077c, m3Var.f7075a == l3.VISIBLE, this.f7063c);
        this.f7065e = p0VarA;
        this.f7064d = true;
        return p0VarA;
    }
}
