package q4;

import androidx.gridlayout.widget.GridLayout;

/* loaded from: classes12.dex */
public class r {

    /* renamed from: e */
    public static final r f332926e = GridLayout.l(Integer.MIN_VALUE, 1, GridLayout.f7213w, 0.0f);

    /* renamed from: a */
    public final boolean f332927a;

    /* renamed from: b */
    public final o f332928b;

    /* renamed from: c */
    public final j f332929c;

    /* renamed from: d */
    public final float f332930d;

    public r(boolean z16, o oVar, j jVar, float f16) {
        this.f332927a = z16;
        this.f332928b = oVar;
        this.f332929c = jVar;
        this.f332930d = f16;
    }

    public j a(boolean z16) {
        j jVar = GridLayout.f7213w;
        j jVar2 = this.f332929c;
        return jVar2 != jVar ? jVar2 : this.f332930d == 0.0f ? z16 ? GridLayout.f7216z : GridLayout.E : GridLayout.F;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass()) {
            return false;
        }
        r rVar = (r) obj;
        return this.f332929c.equals(rVar.f332929c) && this.f332928b.equals(rVar.f332928b);
    }

    public int hashCode() {
        return (this.f332928b.hashCode() * 31) + this.f332929c.hashCode();
    }
}
