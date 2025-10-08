package cl2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.nt0;
import wq4.ot0;
import wq4.ri2;

/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f24718a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.c0 f24719b = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: c, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.c0 f24720c = new com.tencent.mm.sdk.platformtools.c0(200);

    /* renamed from: d, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.c0 f24721d = new com.tencent.mm.sdk.platformtools.c0(200);

    public final void a(long j16, long j17, List comments) {
        com.tencent.mm.sdk.platformtools.c0 c0Var;
        kotlin.jvm.internal.o.g(comments, "comments");
        synchronized (this) {
            synchronized (f24718a) {
                c0Var = f24719b;
                c0Var.e(new l(j16, j17));
                f24720c.e(new l(j16, j17));
            }
        }
    }

    public final void b(long j16, long j17, int i16, com.tencent.mm.protobuf.g gVar, boolean z16, boolean z17, boolean z18, nt0 nt0Var, ri2 ri2Var, ot0 ot0Var) {
        synchronized (this) {
        }
    }

    public final void c() {
        m2.j("Finder.FinderCommentCache", "clearCache all", null);
        synchronized (this) {
            f24719b.a();
            f24720c.a();
            f24721d.a();
        }
    }

    public final void d(long j16) {
        synchronized (this) {
            Iterator it = f24719b.f181998b.entrySet().iterator();
            while (it.hasNext()) {
                if (((l) ((Map.Entry) it.next()).getKey()).f24706a == j16) {
                    it.remove();
                }
            }
            Iterator it5 = f24720c.f181998b.entrySet().iterator();
            while (it5.hasNext()) {
                if (((l) ((Map.Entry) it5.next()).getKey()).f24706a == j16) {
                    it5.remove();
                }
            }
            f24721d.e(Long.valueOf(j16));
        }
    }

    public final List e(long j16, long j17) {
        List list;
        synchronized (this) {
            list = (List) f24719b.b(new l(j16, j17));
        }
        return list;
    }

    public final m f(long j16, long j17) {
        m mVar;
        synchronized (this) {
            mVar = (m) f24720c.b(new l(j16, j17));
        }
        return mVar;
    }
}
