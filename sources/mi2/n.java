package mi2;

import bv4.n0;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import dz0.p7;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import md2.j4;
import sf2.j5;
import v52.d5;
import wq4.cd0;
import wq4.du5;
import wq4.f06;

/* loaded from: classes3.dex */
public final class n implements j5 {

    /* renamed from: d */
    public final du5 f305500d;

    /* renamed from: e */
    public final String f305501e;

    /* renamed from: f */
    public final int f305502f;

    /* renamed from: g */
    public final String f305503g;

    /* renamed from: h */
    public final String f305504h;

    /* renamed from: i */
    public final String f305505i;

    /* renamed from: m */
    public final LinkedList f305506m;

    /* renamed from: n */
    public final LinkedList f305507n;

    /* renamed from: o */
    public final LinkedList f305508o;

    /* renamed from: p */
    public final String f305509p;

    /* renamed from: q */
    public final String f305510q;

    /* renamed from: r */
    public final String f305511r;

    /* renamed from: s */
    public final int f305512s;

    public n(du5 skuInfo, String str, int i16, String str2) {
        String string;
        cd0 cd0Var;
        String string2;
        String string3;
        cd0 cd0Var2;
        o.g(skuInfo, "skuInfo");
        this.f305500d = skuInfo;
        this.f305501e = str;
        this.f305502f = i16;
        this.f305503g = str2;
        f06 f06Var = (f06) skuInfo.getCustom(0);
        String str3 = "";
        if (f06Var == null || (cd0Var2 = (cd0) f06Var.getCustom(5)) == null || (string = cd0Var2.getString(2)) == null) {
            f06 f06Var2 = (f06) skuInfo.getCustom(0);
            string = (f06Var2 == null || (cd0Var = (cd0) f06Var2.getCustom(5)) == null) ? null : cd0Var.getString(1);
            if (string == null) {
                string = "";
            }
        }
        this.f305504h = string;
        f06 f06Var3 = (f06) skuInfo.getCustom(0);
        this.f305505i = (f06Var3 == null || (string3 = f06Var3.getString(2)) == null) ? "" : string3;
        this.f305506m = skuInfo.getList(8);
        this.f305507n = skuInfo.getList(11);
        this.f305508o = skuInfo.getList(9);
        f06 f06Var4 = (f06) skuInfo.getCustom(0);
        if (f06Var4 != null && (string2 = f06Var4.getString(3)) != null) {
            str3 = string2;
        }
        this.f305509p = str3;
        d5 d5Var = (d5) n0.c(d5.class);
        f06 f06Var5 = (f06) skuInfo.getCustom(0);
        this.f305510q = ((p7) d5Var).sa(f06Var5 != null ? (int) f06Var5.getLong(6) : 0);
        j4 j4Var = j4.f304079a;
        this.f305511r = String.valueOf((int) ((((f06) skuInfo.getCustom(0)) != null ? (int) r6.getLong(6) : 0) / 100.0d));
        f06 f06Var6 = (f06) skuInfo.getCustom(0);
        this.f305512s = f06Var6 != null ? f06Var6.getInteger(4) : 0;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        if (!(obj instanceof n)) {
            return -1;
        }
        f06 f06Var = (f06) ((n) obj).f305500d.getCustom(0);
        Long lValueOf = f06Var != null ? Long.valueOf(f06Var.getLong(0)) : null;
        f06 f06Var2 = (f06) this.f305500d.getCustom(0);
        return o.b(lValueOf, f06Var2 != null ? Long.valueOf(f06Var2.getLong(0)) : null) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        f06 f06Var = (f06) this.f305500d.getCustom(0);
        if (f06Var != null) {
            return f06Var.getLong(0);
        }
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return n.class.hashCode();
    }
}
