package l1;

import java.util.List;
import kotlin.jvm.internal.o;
import ph5.h;

/* loaded from: classes12.dex */
public final class a extends h implements b {

    /* renamed from: e, reason: collision with root package name */
    public final b f295077e;

    /* renamed from: f, reason: collision with root package name */
    public final int f295078f;

    /* renamed from: g, reason: collision with root package name */
    public final int f295079g;

    /* JADX WARN: Multi-variable type inference failed */
    public a(b source, int i16, int i17) {
        o.g(source, "source");
        this.f295077e = source;
        this.f295078f = i16;
        p1.c.c(i16, i17, ((ph5.b) source).d());
        this.f295079g = i17 - i16;
    }

    @Override // ph5.b
    public int d() {
        return this.f295079g;
    }

    @Override // java.util.List
    public Object get(int i16) {
        p1.c.a(i16, this.f295079g);
        return this.f295077e.get(this.f295078f + i16);
    }

    @Override // ph5.h, java.util.List
    public List subList(int i16, int i17) {
        p1.c.c(i16, i17, this.f295079g);
        int i18 = this.f295078f;
        return new a(this.f295077e, i16 + i18, i18 + i17);
    }
}
