package mi2;

import bv4.n0;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import dz0.p7;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Locale;
import kotlin.jvm.internal.o;
import md2.j4;
import sf2.j5;
import v52.d5;
import wq4.gs5;
import wq4.ka0;
import wq4.qt5;
import wq4.qz6;
import wq4.rt5;
import wq4.uc0;
import wq4.uh5;

/* loaded from: classes7.dex */
public final class a implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final uc0 f305446d;

    /* renamed from: e, reason: collision with root package name */
    public final String f305447e;

    /* renamed from: f, reason: collision with root package name */
    public final String f305448f;

    /* renamed from: g, reason: collision with root package name */
    public final String f305449g;

    /* renamed from: h, reason: collision with root package name */
    public final String f305450h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f305451i;

    /* renamed from: m, reason: collision with root package name */
    public final String f305452m;

    /* renamed from: n, reason: collision with root package name */
    public final String f305453n;

    /* renamed from: o, reason: collision with root package name */
    public final String f305454o;

    /* renamed from: p, reason: collision with root package name */
    public final String f305455p;

    /* renamed from: q, reason: collision with root package name */
    public final String f305456q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f305457r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f305458s;

    /* renamed from: t, reason: collision with root package name */
    public final String f305459t;

    /* renamed from: u, reason: collision with root package name */
    public final String f305460u;

    /* renamed from: v, reason: collision with root package name */
    public final String f305461v;

    /* renamed from: w, reason: collision with root package name */
    public final String f305462w;

    /* renamed from: x, reason: collision with root package name */
    public final String f305463x;

    public a(uc0 order, String detailJson) {
        String string;
        String string2;
        String string3;
        rt5 rt5Var;
        String string4;
        rt5 rt5Var2;
        String string5;
        ka0 ka0Var;
        String string6;
        ka0 ka0Var2;
        qz6 qz6Var;
        String string7;
        ka0 ka0Var3;
        qz6 qz6Var2;
        String string8;
        String string9;
        String string10;
        o.g(order, "order");
        o.g(detailJson, "detailJson");
        this.f305446d = order;
        this.f305447e = detailJson;
        gs5 gs5Var = (gs5) order.getCustom(1);
        String string11 = gs5Var != null ? gs5Var.getString(1) : null;
        String str = "";
        if (string11 == null || string11.length() == 0) {
            gs5 gs5Var2 = (gs5) order.getCustom(1);
            if (gs5Var2 == null || (string = gs5Var2.getString(3)) == null) {
                string = "";
            }
        } else {
            gs5 gs5Var3 = (gs5) order.getCustom(1);
            string = gs5Var3 != null ? gs5Var3.getString(1) : null;
        }
        this.f305448f = string;
        gs5 gs5Var4 = (gs5) order.getCustom(1);
        this.f305449g = (gs5Var4 == null || (string10 = gs5Var4.getString(0)) == null) ? "" : string10;
        gs5 gs5Var5 = (gs5) order.getCustom(1);
        this.f305450h = (gs5Var5 == null || (string9 = gs5Var5.getString(2)) == null) ? "" : string9;
        gs5 gs5Var6 = (gs5) order.getCustom(1);
        this.f305451i = gs5Var6 != null ? gs5Var6.getList(6) : null;
        order.getInteger(6);
        gs5 gs5Var7 = (gs5) order.getCustom(1);
        this.f305452m = (gs5Var7 == null || (ka0Var3 = (ka0) gs5Var7.getCustom(4)) == null || (qz6Var2 = (qz6) ka0Var3.getCustom(0)) == null || (string8 = qz6Var2.getString(1)) == null) ? "" : string8;
        gs5 gs5Var8 = (gs5) order.getCustom(1);
        this.f305453n = (gs5Var8 == null || (ka0Var2 = (ka0) gs5Var8.getCustom(4)) == null || (qz6Var = (qz6) ka0Var2.getCustom(0)) == null || (string7 = qz6Var.getString(0)) == null) ? "" : string7;
        gs5 gs5Var9 = (gs5) order.getCustom(1);
        this.f305454o = (gs5Var9 == null || (ka0Var = (ka0) gs5Var9.getCustom(4)) == null || (string6 = ka0Var.getString(1)) == null) ? "" : string6;
        qt5 qt5Var = (qt5) order.getCustom(3);
        this.f305455p = (qt5Var == null || (rt5Var2 = (rt5) qt5Var.getCustom(1)) == null || (string5 = rt5Var2.getString(2)) == null) ? "" : string5;
        qt5 qt5Var2 = (qt5) order.getCustom(3);
        this.f305456q = (qt5Var2 == null || (rt5Var = (rt5) qt5Var2.getCustom(1)) == null || (string4 = rt5Var.getString(3)) == null) ? "" : string4;
        this.f305457r = order.getList(2);
        this.f305459t = order.getLong(7) > 0 ? new SimpleDateFormat("M/d HH:mm", Locale.getDefault()).format(Long.valueOf(order.getLong(7))) : "";
        this.f305460u = ((p7) ((d5) n0.c(d5.class))).sa((int) order.getLong(4));
        j4 j4Var = j4.f304079a;
        this.f305461v = String.valueOf((int) (((int) order.getLong(4)) / 100.0d));
        uh5 uh5Var = (uh5) order.getCustom(5);
        this.f305462w = (uh5Var == null || (string3 = uh5Var.getString(1)) == null) ? "" : string3;
        uh5 uh5Var2 = (uh5) order.getCustom(5);
        if (uh5Var2 != null && (string2 = uh5Var2.getString(0)) != null) {
            str = string2;
        }
        this.f305463x = str;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return ((obj instanceof a) && o.b(((a) obj).f305446d.getString(0), this.f305446d.getString(0))) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        String string = this.f305446d.getString(0);
        if (string == null) {
            string = "";
        }
        return string.hashCode();
    }

    @Override // c75.c
    public int h() {
        return a.class.hashCode();
    }
}
