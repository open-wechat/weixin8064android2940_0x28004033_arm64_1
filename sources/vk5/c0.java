package vk5;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public final class c0 implements l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f384108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparator f384109b;

    public c0(l lVar, Comparator comparator) {
        this.f384108a = lVar;
        this.f384109b = comparator;
    }

    @Override // vk5.l
    public Iterator iterator() {
        List listW = d0.w(this.f384108a);
        ph5.g0.t(listW, this.f384109b);
        return ((ArrayList) listW).iterator();
    }
}
