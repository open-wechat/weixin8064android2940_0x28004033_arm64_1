package rg;

/* loaded from: classes14.dex */
public final class m3 extends o3 {

    /* renamed from: c */
    public final String f345349c;

    /* renamed from: d */
    public final i3 f345350d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(String pattern, i3 i3Var) {
        super(i3Var);
        kotlin.jvm.internal.o.g(pattern, "pattern");
        this.f345349c = pattern;
        this.f345350d = i3Var;
    }

    @Override // rg.o3
    public String a(String name, int i16) {
        i3 i3Var;
        kotlin.jvm.internal.o.g(name, "name");
        if (!wk5.i0.w(name, this.f345349c, false) || (i3Var = this.f345350d) == null) {
            return null;
        }
        return i3Var.a(this, name);
    }

    public /* synthetic */ m3(String str, i3 i3Var, int i16, kotlin.jvm.internal.i iVar) {
        this(str, (i16 & 2) != 0 ? h3.f345305a : i3Var);
    }
}
