package u35;

import java.util.Map;
import kotlin.jvm.internal.o;
import ph5.c1;

/* loaded from: classes7.dex */
public abstract class a implements e {

    /* renamed from: g, reason: collision with root package name */
    public static final int f369701g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f369702h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f369703i;

    /* renamed from: m, reason: collision with root package name */
    public static final int f369704m;

    /* renamed from: n, reason: collision with root package name */
    public static final int f369705n;

    /* renamed from: o, reason: collision with root package name */
    public static final int f369706o;

    /* renamed from: p, reason: collision with root package name */
    public static final int f369707p;

    /* renamed from: q, reason: collision with root package name */
    public static final int f369708q;

    /* renamed from: r, reason: collision with root package name */
    public static final int f369709r;

    /* renamed from: s, reason: collision with root package name */
    public static final int f369710s;

    /* renamed from: t, reason: collision with root package name */
    public static final int f369711t;

    /* renamed from: d, reason: collision with root package name */
    public int f369712d;

    /* renamed from: e, reason: collision with root package name */
    public int f369713e = -1;

    /* renamed from: f, reason: collision with root package name */
    public Map f369714f;

    static {
        int i16 = f369701g;
        int i17 = i16 + 1;
        f369701g = i17;
        f369702h = i16;
        int i18 = i17 + 1;
        f369701g = i18;
        f369703i = i17;
        int i19 = i18 + 1;
        f369701g = i19;
        f369704m = i18;
        int i26 = i19 + 1;
        f369701g = i26;
        f369705n = i19;
        int i27 = i26 + 1;
        f369701g = i27;
        f369706o = i26;
        int i28 = i27 + 1;
        f369701g = i28;
        f369707p = i27;
        int i29 = i28 + 1;
        f369701g = i29;
        f369708q = i28;
        int i36 = i29 + 1;
        f369701g = i36;
        f369709r = i29;
        int i37 = i36 + 1;
        f369701g = i37;
        f369710s = i36;
        f369701g = i37 + 1;
        f369711t = i37;
    }

    public Map a() {
        return null;
    }

    public final Map b() {
        Map mapA = a();
        Map mapJ = c1.j(new oh5.l("group_bar_position_index", Integer.valueOf(this.f369712d)), new oh5.l("group_bar_item_type", Integer.valueOf(c())));
        if (mapA != null) {
            mapJ = c1.l(mapJ, mapA);
        }
        Map map = this.f369714f;
        return map != null ? c1.l(mapJ, map) : mapJ;
    }

    public abstract int c();

    public boolean d(a other) {
        o.g(other, "other");
        return false;
    }
}
