package ix4;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* loaded from: classes14.dex */
public final class u {

    /* renamed from: r, reason: collision with root package name */
    public static final b f275027r = new b(null);

    /* renamed from: s, reason: collision with root package name */
    public static final oh5.g f275028s = oh5.h.a(a.f274980d);

    /* renamed from: a, reason: collision with root package name */
    public boolean f275029a;

    /* renamed from: d, reason: collision with root package name */
    public long f275032d;

    /* renamed from: e, reason: collision with root package name */
    public long f275033e;

    /* renamed from: f, reason: collision with root package name */
    public de5.c f275034f;

    /* renamed from: o, reason: collision with root package name */
    public final String f275043o;

    /* renamed from: p, reason: collision with root package name */
    public final e f275044p;

    /* renamed from: q, reason: collision with root package name */
    public long f275045q;

    /* renamed from: b, reason: collision with root package name */
    public final g0 f275030b = new j(this);

    /* renamed from: c, reason: collision with root package name */
    public final g0 f275031c = new k(this);

    /* renamed from: g, reason: collision with root package name */
    public final c f275035g = new c(0.0f, 0.0f, 0.0f, 0, 15, null);

    /* renamed from: h, reason: collision with root package name */
    public final c f275036h = new c(0.0f, 0.0f, 0.0f, 0, 15, null);

    /* renamed from: i, reason: collision with root package name */
    public final i f275037i = new i(new ArrayList(), new ArrayList(), new ArrayList());

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f275038j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public final HashMap f275039k = new HashMap();

    /* renamed from: l, reason: collision with root package name */
    public final HashMap f275040l = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final HashMap f275041m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f275042n = new ArrayList();

    public u() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(rg0.m.i());
        sb6.append('_');
        sb6.append(hi5.e.f262034d.d(Integer.MAX_VALUE));
        this.f275043o = sb6.toString();
        this.f275044p = new e(new LinkedHashMap());
    }

    public static final void a(u uVar, ql3.a aVar) {
        uVar.getClass();
        Integer numValueOf = Integer.valueOf(aVar.g());
        String strN = aVar.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("ChattingFpsCollector", "report%s %s", numValueOf, wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
    }
}
