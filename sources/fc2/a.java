package fc2;

import c75.c;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a implements c {

    /* renamed from: d, reason: collision with root package name */
    public final hc2.b f227710d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f227711e;

    public a(hc2.b data, boolean z16, int i16, i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        o.g(data, "data");
        this.f227710d = data;
        this.f227711e = z16;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 0;
    }
}
