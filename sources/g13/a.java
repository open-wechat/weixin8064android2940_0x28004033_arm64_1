package g13;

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
import t25.c;

/* loaded from: classes.dex */
public final class a implements c {

    /* renamed from: a, reason: collision with root package name */
    public final long f235104a;

    /* renamed from: b, reason: collision with root package name */
    public final long f235105b;

    /* renamed from: c, reason: collision with root package name */
    public final w f235106c;

    /* renamed from: d, reason: collision with root package name */
    public final q f235107d;

    /* renamed from: e, reason: collision with root package name */
    public final int f235108e;

    /* renamed from: f, reason: collision with root package name */
    public final int f235109f;

    public a(long j16, long j17, w wVar, q qVar, int i16, int i17, int i18, i iVar) {
        j16 = (i18 & 1) != 0 ? 0L : j16;
        j17 = (i18 & 2) != 0 ? 0L : j17;
        wVar = (i18 & 4) != 0 ? null : wVar;
        qVar = (i18 & 8) != 0 ? null : qVar;
        i16 = (i18 & 16) != 0 ? 0 : i16;
        i17 = (i18 & 32) != 0 ? 0 : i17;
        this.f235104a = j16;
        this.f235105b = j17;
        this.f235106c = wVar;
        this.f235107d = qVar;
        this.f235108e = i16;
        this.f235109f = i17;
    }

    @Override // t25.c
    public boolean a(c other) {
        o.g(other, "other");
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.f235104a == aVar.f235104a && this.f235105b == aVar.f235105b && o.b(this.f235106c, aVar.f235106c) && o.b(this.f235107d, aVar.f235107d) && this.f235108e == aVar.f235108e && this.f235109f == aVar.f235109f;
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof a)) {
            return 0;
        }
        h hVar = j.G;
        int i16 = j.T;
        int i17 = thisItem.f351529e;
        int i18 = otherItem.f351529e;
        if (i17 == i16 || i17 == j.S) {
            a aVar = (a) other;
            int i19 = o.i(this.f235108e, aVar.f235108e);
            if (i19 != 0) {
                return i19;
            }
            int i26 = o.i(i17, i18);
            return i26 != 0 ? i26 : o.i(this.f235109f, aVar.f235109f);
        }
        int i27 = o.i(i17, i18);
        if (i27 != 0) {
            return i27;
        }
        a aVar2 = (a) other;
        int iJ = o.j(aVar2.f235105b, this.f235105b);
        return iJ == 0 ? o.j(aVar2.f235104a, this.f235104a) : iJ;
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
        if (s53.a.a(this.f235105b, 4, 0L) != 0) {
            uiBinding.k().setBackgroundResource(R.drawable.f38116q7);
        } else {
            uiBinding.k().setBackgroundResource(R.drawable.f38117q8);
        }
    }
}
