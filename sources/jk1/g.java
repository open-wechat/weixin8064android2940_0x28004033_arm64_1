package jk1;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.q2;
import wq4.rf3;

/* loaded from: classes3.dex */
public final class g extends qb3.a {

    /* renamed from: d */
    public MvvmList f280506d;

    /* renamed from: e */
    public rf3 f280507e;

    /* renamed from: f */
    public boolean f280508f;

    /* renamed from: g */
    public int f280509g = (int) (System.currentTimeMillis() / 1000);

    /* renamed from: h */
    public final d f280510h = new d();

    /* renamed from: i */
    public final m f280511i = new m();

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        h2 h2VarB = q2.b(0, 0, null, 7, null);
        us4.i.d(scope, null, new f(request, this, h2VarB, null), 1, null);
        return h2VarB;
    }
}
