package w25;

import c75.s0;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import fs2.q;
import fs2.w;
import hl.j1;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import s25.h;
import s25.j;

/* loaded from: classes.dex */
public class g implements t25.c {

    /* renamed from: a */
    public final long f388687a;

    /* renamed from: b */
    public final w f388688b;

    /* renamed from: c */
    public final q f388689c;

    /* renamed from: d */
    public final int f388690d;

    public g(long j16, w wVar, q qVar, int i16, int i17, i iVar) {
        j16 = (i17 & 1) != 0 ? 0L : j16;
        wVar = (i17 & 2) != 0 ? null : wVar;
        qVar = (i17 & 4) != 0 ? null : qVar;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        this.f388687a = j16;
        this.f388688b = wVar;
        this.f388689c = qVar;
        this.f388690d = i16;
    }

    @Override // t25.c
    public boolean a(t25.c other) {
        o.g(other, "other");
        if (!(other instanceof g)) {
            return false;
        }
        g gVar = (g) other;
        return this.f388687a == gVar.f388687a && o.b(this.f388688b, gVar.f388688b) && o.b(this.f388689c, gVar.f388689c) && this.f388690d == gVar.f388690d;
    }

    @Override // t25.c
    public int b(j thisItem, j otherItem, t25.c other) {
        o.g(thisItem, "thisItem");
        o.g(otherItem, "otherItem");
        o.g(other, "other");
        if (!(other instanceof g)) {
            return 0;
        }
        int i16 = thisItem.f351529e;
        int i17 = o.i(i16, otherItem.f351529e);
        if (i17 != 0) {
            return i17;
        }
        h hVar = j.G;
        if (i16 == j.S) {
            return o.i(this.f388690d, ((g) other).f388690d);
        }
        int iCompare = Boolean.compare(otherItem.f351544w, thisItem.f351544w);
        return iCompare != 0 ? iCompare : o.j(((g) other).f388687a, this.f388687a);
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
        super.e(uiBinding, holder, item, i16, i17, z16, list);
        WeImageView weImageViewE = uiBinding.e();
        if (weImageViewE.getVisibility() == 0) {
            weImageViewE.setOnClickListener(new f(this, holder, item));
        }
    }
}
