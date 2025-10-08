package lt1;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class g0 extends c1 {

    /* renamed from: d, reason: collision with root package name */
    public final String f300326d;

    /* renamed from: e, reason: collision with root package name */
    public final String f300327e;

    /* renamed from: f, reason: collision with root package name */
    public String f300328f;

    /* renamed from: g, reason: collision with root package name */
    public String f300329g;

    /* renamed from: h, reason: collision with root package name */
    public final x0 f300330h;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300331i;

    /* renamed from: m, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300332m;

    /* renamed from: n, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300333n;

    /* renamed from: o, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300334o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300335p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300336q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300337r;

    /* renamed from: s, reason: collision with root package name */
    public final androidx.lifecycle.j0 f300338s;

    /* renamed from: t, reason: collision with root package name */
    public final long f300339t;

    public g0(String eggName, String keyword, String str, String str2, String str3) {
        kotlin.jvm.internal.o.g(eggName, "eggName");
        kotlin.jvm.internal.o.g(keyword, "keyword");
        this.f300326d = eggName;
        this.f300327e = keyword;
        this.f300328f = str;
        this.f300329g = str2;
        x0 x0VarB = y0.b();
        this.f300330h = x0VarB;
        androidx.lifecycle.j0 j0Var = new androidx.lifecycle.j0();
        this.f300331i = j0Var;
        this.f300332m = new androidx.lifecycle.j0();
        androidx.lifecycle.j0 j0Var2 = new androidx.lifecycle.j0();
        this.f300333n = j0Var2;
        this.f300334o = new androidx.lifecycle.j0();
        this.f300335p = new androidx.lifecycle.j0();
        this.f300336q = new androidx.lifecycle.j0();
        this.f300337r = new androidx.lifecycle.j0();
        this.f300338s = new androidx.lifecycle.j0();
        boolean z16 = x8.f182599a;
        this.f300339t = System.currentTimeMillis();
        j0Var2.setValue(str3);
        j0Var.setValue(Boolean.TRUE);
        kotlinx.coroutines.l.d(x0VarB, null, null, new d0(this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object A3(lt1.g0 r13, kotlin.coroutines.Continuation r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lt1.g0.A3(lt1.g0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object B3(int i16, pp.p pVar) {
        switch (i16) {
            case 1:
                return pVar.f329336d;
            case 2:
                return pVar.f329337e;
            case 3:
                return pVar.f329338f;
            case 4:
            case 5:
                return pVar.f329339g;
            case 6:
            default:
                return null;
            case 7:
                return pVar.f329340h;
            case 8:
                return pVar.f329341i;
        }
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        m2.j("MicroMsg.SpringLuckyEggViewModel", "onCleared()", null);
        y0.e(this.f300330h, null, 1, null);
    }
}
