package r75;

import java.util.Iterator;
import wq4.y37;

/* loaded from: classes11.dex */
public final class c1 implements ph5.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f343019a;

    public c1(Iterable iterable) {
        this.f343019a = iterable;
    }

    @Override // ph5.s0
    public Object a(Object obj) {
        return Integer.valueOf(((y37) obj).f414879d);
    }

    @Override // ph5.s0
    public Iterator b() {
        return this.f343019a.iterator();
    }
}
