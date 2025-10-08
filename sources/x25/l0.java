package x25;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class l0 extends ft4.a {
    public boolean E;

    /* renamed from: g, reason: collision with root package name */
    public int f419605g;

    /* renamed from: h, reason: collision with root package name */
    public int f419606h;

    /* renamed from: i, reason: collision with root package name */
    public int f419607i;

    /* renamed from: m, reason: collision with root package name */
    public int f419608m;

    /* renamed from: q, reason: collision with root package name */
    public boolean f419612q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f419613r;

    /* renamed from: s, reason: collision with root package name */
    public int f419614s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f419615t;

    /* renamed from: u, reason: collision with root package name */
    public String f419616u;

    /* renamed from: v, reason: collision with root package name */
    public HashMap f419617v;

    /* renamed from: w, reason: collision with root package name */
    public String f419618w;

    /* renamed from: y, reason: collision with root package name */
    public boolean f419620y;

    /* renamed from: e, reason: collision with root package name */
    public String f419603e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f419604f = "";

    /* renamed from: n, reason: collision with root package name */
    public final HashSet f419609n = new HashSet();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f419610o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final HashSet f419611p = new HashSet();

    /* renamed from: x, reason: collision with root package name */
    public final HashMap f419619x = new HashMap();

    /* renamed from: z, reason: collision with root package name */
    public String f419621z = "";
    public String A = "";
    public final List B = new ArrayList();
    public final HashMap C = new HashMap();
    public final Map D = new LinkedHashMap();
    public int F = 3;

    @Override // ft4.a
    public Object clone() {
        return super.clone();
    }

    public final boolean d(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return this.f419609n.contains(username);
    }

    public final boolean e() {
        return (this.f419605g & 64) > 0;
    }

    public final boolean f(String username) {
        kotlin.jvm.internal.o.g(username, "username");
        return this.f419610o.contains(username);
    }

    public final String g(String preShowHeadDisplay, boolean z16) {
        kotlin.jvm.internal.o.g(preShowHeadDisplay, "preShowHeadDisplay");
        return !this.f419620y ? preShowHeadDisplay : z16 ? this.f419621z : this.A;
    }
}
