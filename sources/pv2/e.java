package pv2;

import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.game.luggage.model.H5CgiPreloadModel;
import ki5.v;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import ue.s;
import vv2.f2;
import vv2.g2;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f331115a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ v[] f331116b;

    /* renamed from: c, reason: collision with root package name */
    public static final s f331117c;

    /* renamed from: d, reason: collision with root package name */
    public static final s f331118d;

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f331119e;

    /* renamed from: f, reason: collision with root package name */
    public static b f331120f;

    static {
        e eVar = f331115a;
        f331116b = new v[]{i0.c(new kotlin.jvm.internal.s(eVar, e.class, "needPreload", "getNeedPreload()Z", 0)), i0.c(new kotlin.jvm.internal.s(eVar, e.class, "isCgiDone", "isCgiDone()Z", 0))};
        f331115a = new e();
        Boolean bool = Boolean.FALSE;
        f331117c = new s(bool, "isGameH5CgiNeedPreload");
        f331118d = new s(bool, "isGameH5CgiDone");
        f331119e = oh5.h.b(oh5.i.f319905f, c.f331113d);
    }

    public static final boolean b() {
        return ((Boolean) f331117c.b(f331115a, f331116b[0])).booleanValue();
    }

    public static final void c(String url) {
        o.g(url, "url");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f331117c.c(f331115a, f331116b[0], Boolean.TRUE);
        d(false);
        f2 f2Var = new f2();
        f2Var.f386388d = url;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgameindexpreload";
        lVar.f66577d = 5089;
        lVar.f66574a = f2Var;
        lVar.f66575b = new g2();
        c3.d(lVar.a(), new d(jCurrentTimeMillis), false);
    }

    public static final void d(boolean z16) {
        f331118d.c(f331115a, f331116b[1], Boolean.valueOf(z16));
    }

    public final H5CgiPreloadModel a() {
        return (H5CgiPreloadModel) f331119e.getValue();
    }
}
