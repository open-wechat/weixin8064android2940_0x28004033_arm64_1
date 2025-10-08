package bk1;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class q implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f16636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f16637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f16638c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f16639d;

    public q(t tVar, List list, List list2, Runnable runnable) {
        this.f16639d = tVar;
        this.f16636a = list;
        this.f16637b = list2;
        this.f16638c = runnable;
    }

    @Override // a65.a
    public Object call(Object obj) {
        t tVar = this.f16639d;
        ((LinkedList) tVar.f16644e).clear();
        List list = tVar.f16645f;
        ((LinkedList) list).clear();
        ((LinkedList) tVar.f16644e).addAll(this.f16636a);
        ((LinkedList) list).addAll(this.f16637b);
        this.f16638c.run();
        return null;
    }
}
