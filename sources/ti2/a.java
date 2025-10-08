package ti2;

import c75.w;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a extends w {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f364752d;

    public a(ArrayList collection) {
        o.g(collection, "collection");
        this.f364752d = collection;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f364752d.hashCode();
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
