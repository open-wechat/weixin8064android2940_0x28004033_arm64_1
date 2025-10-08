package kk2;

import java.util.HashSet;
import java.util.Iterator;
import oh5.f0;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f290868d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f290869e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(HashSet hashSet, di5.l lVar) {
        super(0);
        this.f290868d = hashSet;
        this.f290869e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        Iterator it = this.f290868d.iterator();
        while (it.hasNext()) {
            this.f290869e.invoke(it.next());
        }
        return f0.f319900a;
    }
}
