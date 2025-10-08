package ph5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class w implements Iterable, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f327449d;

    public w(Object[] objArr) {
        this.f327449d = objArr;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return kotlin.jvm.internal.c.a(this.f327449d);
    }
}
