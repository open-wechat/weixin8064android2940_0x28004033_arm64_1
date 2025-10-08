package d52;

import kotlin.jvm.internal.o;
import sf2.j5;

/* loaded from: classes3.dex */
public abstract class b implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final c f208196d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f208197e;

    public b(c mention) {
        o.g(mention, "mention");
        this.f208196d = mention;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f208196d.i();
    }
}
