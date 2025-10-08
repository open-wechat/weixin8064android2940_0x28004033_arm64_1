package rg;

/* loaded from: classes14.dex */
public final class k3 extends o3 {

    /* renamed from: c */
    public final String f345323c;

    /* renamed from: d */
    public final i3 f345324d;

    /* JADX WARN: Illegal instructions before constructor call */
    public k3(String pattern, i3 i3Var, int i16, kotlin.jvm.internal.i iVar) {
        i3Var = (i16 & 2) != 0 ? h3.f345305a : i3Var;
        kotlin.jvm.internal.o.g(pattern, "pattern");
        super(i3Var);
        this.f345323c = pattern;
        this.f345324d = i3Var;
    }

    @Override // rg.o3
    public String a(String name, int i16) {
        i3 i3Var;
        kotlin.jvm.internal.o.g(name, "name");
        if (!wk5.i0.l(name, this.f345323c, false) || (i3Var = this.f345324d) == null) {
            return null;
        }
        return i3Var.a(this, name);
    }
}
