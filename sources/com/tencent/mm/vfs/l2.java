package com.tencent.mm.vfs;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class l2 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f199728a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final List f199729b = ph5.c0.i("${data}", "${extData}");

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f199730c = {"${data}/.vfs", "${data}/lib", "${data}/code_cache", "${extData}", "${dataCache}", "${extCache}", "${data}/MicroMsg/${account}", "${extData}/MicroMsg/${accountSd}", "${dataCache}/${account}", "${extCache}/${accountSd}", "${data}/MicroMsg/${accountAllOther}", "${extData}/MicroMsg/${accountAllOther}", "${dataCache}/${accountAllOther}", "${extCache}/${accountAllOther}", "${storage}/tencent/MicroMsg", "${storage}/tencent/MicroMsg/${accountSd}", "${storage}/tencent/MicroMsg/${accountAllOther}", "${data}/shared_prefs", "${data}/.auth_cache", "${data}/cert", "${data}/MicroMsg/last_avatar_dir", "${data}/app_lib", "${data}/app_dex", "${data}/app_recover_lib", "${data}/MicroMsg/recovery", "${data}/${xwebKeepOld}", "${storage}/tencent/MicroMsg/WeiXin", "${storage}/tencent/MicroMsg/WeChat"};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f199731d = {Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 131072, 4096, 4096, 8192, 8192, 8192, 8192, 16384, 16384, 16384, 16384, 32768, 8192, 16384, 12, 12, 12, 12, 65536, 65536, 65536, 65536, 65546, 65536, 65536};

    /* renamed from: e, reason: collision with root package name */
    public static final Map f199732e = ph5.c1.j(new oh5.l("SnsMicroMsg", 4), new oh5.l("UnEncryptNewBiz", 5), new oh5.l("AppBrandComm", 6), new oh5.l("enFavorite", 7));

    /* renamed from: f, reason: collision with root package name */
    public static final HashSet f199733f = ph5.p1.b("PreDownloadCheck", "SnsMicroMsg");

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f199734g;

    /* renamed from: h, reason: collision with root package name */
    public static final di5.p[] f199735h;

    /* renamed from: i, reason: collision with root package name */
    public static final wk5.t f199736i;

    /* renamed from: j, reason: collision with root package name */
    public static final String[] f199737j;

    /* renamed from: k, reason: collision with root package name */
    public static final di5.p[] f199738k;

    /* renamed from: l, reason: collision with root package name */
    public static final k6 f199739l;

    /* renamed from: m, reason: collision with root package name */
    public static final List f199740m;

    /* renamed from: n, reason: collision with root package name */
    public static volatile List f199741n;

    /* renamed from: o, reason: collision with root package name */
    public static volatile List f199742o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile List f199743p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile List f199744q;

    /* renamed from: r, reason: collision with root package name */
    public static volatile List f199745r;

    /* renamed from: s, reason: collision with root package name */
    public static volatile String f199746s;

    /* renamed from: t, reason: collision with root package name */
    public static volatile List f199747t;

    /* renamed from: u, reason: collision with root package name */
    public static volatile List f199748u;

    /* renamed from: v, reason: collision with root package name */
    public static volatile List f199749v;

    /* renamed from: w, reason: collision with root package name */
    public static volatile boolean f199750w;

    static {
        c2 c2Var = c2.f199553d;
        d2 d2Var = d2.f199579d;
        f199734g = new String[]{"${data}/files/mmkv", "${data}/shared_prefs", "${data}", "${data}/MicroMsg", "${data}/files", "${extData}", "${extData}/MicroMsg", "${data}/MicroMsg/${account}", "${data}/MicroMsg/${accountAllOther}", "${data}/MicroMsg/${account}/corrupted", "${data}/MicroMsg/${accountAllOther}/corrupted"};
        f199735h = new di5.p[]{h2.f199657d, i2.f199677d, j2.f199697d, d2Var, d2Var, d2Var, d2Var, c2Var, c2Var, c2Var, c2Var};
        f199736i = new wk5.t("^[0-9a-zA-Z_:]+_([0-9]{8})\\.xlog$");
        f199737j = new String[]{"WxaCodePkgsCacheGlobal", "xlogPrivate", "XWebEngine"};
        f199738k = new di5.p[]{e2.f199591d, f2.f199609d, g2.f199634d};
        f199739l = new k6(0, null, new x1(NullFileSystem.f(), "", "", 0L, 0L, 0L, false));
        f199740m = ph5.c0.i(new oh5.l("CheckResUpdate", ""), new oh5.l("PublicResource", "live"), new oh5.l("XNetLib", ""));
        ph5.p0 p0Var = ph5.p0.f327427d;
        f199741n = p0Var;
        f199742o = p0Var;
        f199743p = p0Var;
        f199744q = p0Var;
        f199745r = p0Var;
        f199747t = p0Var;
        f199748u = p0Var;
        f199749v = p0Var;
    }
}
