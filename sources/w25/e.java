package w25;

import c75.s0;
import com.tencent.mm.R;
import fs2.q;
import fs2.w;
import hl.j1;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s25.h;
import s25.j;

/* loaded from: classes.dex */
public class e implements t25.c {

    /* renamed from: h, reason: collision with root package name */
    public static final d f388676h = new d(null);

    /* renamed from: a, reason: collision with root package name */
    public final long f388677a;

    /* renamed from: b, reason: collision with root package name */
    public final long f388678b;

    /* renamed from: c, reason: collision with root package name */
    public final w f388679c;

    /* renamed from: d, reason: collision with root package name */
    public final q f388680d;

    /* renamed from: e, reason: collision with root package name */
    public final int f388681e;

    /* renamed from: f, reason: collision with root package name */
    public final int f388682f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f388683g;

    public e(long j16, long j17, w wVar, q qVar, int i16, int i17, boolean z16) {
        this.f388677a = j16;
        this.f388678b = j17;
        this.f388679c = wVar;
        this.f388680d = qVar;
        this.f388681e = i16;
        this.f388682f = i17;
        this.f388683g = z16;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof e)) {
            return false;
        }
        e eVar = (e) other;
        return this.f388677a == eVar.f388677a && this.f388678b == eVar.f388678b && o.b(this.f388679c, eVar.f388679c) && o.b(this.f388680d, eVar.f388680d) && this.f388681e == eVar.f388681e && this.f388682f == eVar.f388682f;
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, t25.c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof e)) {
            return 0;
        }
        h hVar = j.G;
        int i16 = j.T;
        int i17 = thisItem.f351533i;
        int i18 = otherItem.f351533i;
        int i19 = thisItem.f351529e;
        if (i19 != i16 && i19 != j.S) {
            int i26 = o.i(i17, i18);
            return i26 != 0 ? i26 : o.j(((e) other).f388678b, this.f388678b);
        }
        e eVar = (e) other;
        int i27 = o.i(this.f388681e, eVar.f388681e);
        if (i27 != 0) {
            return i27;
        }
        int i28 = o.i(i17, i18);
        return i28 != 0 ? i28 : o.i(this.f388682f, eVar.f388682f);
    }

    @Override // t25.c
    public int c() {
        return 0;
    }

    @Override // t25.c
    public boolean d(j item) {
        o.g(item, "item");
        h hVar = j.G;
        return item.f351529e == j.S;
    }

    @Override // t25.c
    public void e(j1 uiBinding, s0 holder, j item, int i16, int i17, boolean z16, List list) {
        o.g(uiBinding, "uiBinding");
        o.g(holder, "holder");
        o.g(item, "item");
        if (s53.a.a(this.f388678b, 4, 0L) != 0) {
            uiBinding.k().setBackgroundResource(R.drawable.f38116q7);
        } else {
            uiBinding.k().setBackgroundResource(R.drawable.f38117q8);
        }
    }

    public /* synthetic */ e(long j16, long j17, w wVar, q qVar, int i16, int i17, boolean z16, int i18, i iVar) {
        this((i18 & 1) != 0 ? 0L : j16, (i18 & 2) == 0 ? j17 : 0L, (i18 & 4) != 0 ? null : wVar, (i18 & 8) == 0 ? qVar : null, (i18 & 16) != 0 ? 0 : i16, (i18 & 32) != 0 ? 0 : i17, (i18 & 64) == 0 ? z16 : false);
    }
}
