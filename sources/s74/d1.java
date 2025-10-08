package s74;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.f4;
import com.tencent.mm.sdk.platformtools.w1;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final d1 f353575a = new d1();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f353576b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f353577c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f353578d = oh5.h.a(u0.f353669d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f353579e = oh5.h.a(q0.f353650d);

    public static final void a(d1 d1Var, long j16, String str, String str2, wu0.g gVar, w1 w1Var, xu0.k kVar) throws Throwable {
        d1Var.getClass();
        HashMap map = f353577c;
        Object arrayList = map.get(str2);
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList;
            if (!arrayList2.isEmpty()) {
                if (kVar != null) {
                    arrayList2.add(kVar);
                    return;
                }
                return;
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (kVar != null) {
            ((ArrayList) arrayList).add(kVar);
        }
        map.put(str2, arrayList);
        vu0.a.b().k(str, null, gVar, new o0(j16, str, str2, gVar, w1Var), new p0(j16, str2, gVar, w1Var));
    }

    public static final void b(d1 d1Var, long j16, String str, String str2, wu0.g gVar, xu0.d dVar) {
        d1Var.getClass();
        HashMap map = f353576b;
        Object arrayList = map.get(str);
        if (arrayList != null) {
            ArrayList arrayList2 = (ArrayList) arrayList;
            if (!arrayList2.isEmpty()) {
                arrayList2.add(dVar);
                return;
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        ((ArrayList) arrayList).add(dVar);
        map.put(str, arrayList);
        vu0.a.b().d(str, gVar, new t0(j16, str));
    }

    public static final void c(d1 d1Var, long j16, Bitmap bitmap, String str, String str2, wu0.g gVar, w1 w1Var) {
        d1Var.getClass();
        final a1 a1Var = new a1(str2, j16, bitmap, str, gVar);
        if (w1Var == null) {
            ah0.v.V(a1Var);
        } else {
            ((f4) w1Var).a(new Runnable(a1Var) { // from class: s74.c1

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f353570d;

                {
                    kotlin.jvm.internal.o.g(a1Var, "function");
                    this.f353570d = a1Var;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f353570d.invoke();
                }
            });
        }
    }
}
