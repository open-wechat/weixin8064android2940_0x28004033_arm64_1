package ob4;

import android.view.Surface;
import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final Surface f317714a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.p f317715b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f317716c;

    /* renamed from: d, reason: collision with root package name */
    public final nb4.i f317717d;

    /* renamed from: e, reason: collision with root package name */
    public volatile int f317718e;

    /* renamed from: f, reason: collision with root package name */
    public gk3.a f317719f;

    /* renamed from: g, reason: collision with root package name */
    public long f317720g;

    /* renamed from: h, reason: collision with root package name */
    public final gk3.g f317721h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f317722i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.l f317723j;

    public l(Surface surface, int i16, int i17, int i18, int i19, int i26, int i27, float f16, float f17, m1 scriptModel, di5.p pVar, di5.l lVar) {
        kotlin.jvm.internal.o.g(surface, "surface");
        kotlin.jvm.internal.o.g(scriptModel, "scriptModel");
        this.f317714a = surface;
        this.f317715b = pVar;
        this.f317716c = lVar;
        nb4.i iVar = new nb4.i(i16, i17, i18, i19, f16, f17, false, false);
        this.f317717d = iVar;
        nb4.p pVar2 = new nb4.p(i16, i17, i18, i19);
        this.f317720g = -1L;
        this.f317723j = new j(this);
        nb4.k kVar = nb4.k.f309695a;
        m2.j("MicroMsg.VLogMaterialsInfoCache", "clearCache", null);
        nb4.k.f309696b.clear();
        pVar2.a(surface);
        iVar.d(pVar2);
        iVar.c(30, 30);
        m2.j("MicroMsg.VLogDirector", iVar.hashCode() + "  setScript  durationMs :" + i26 + "  musicUrl:", null);
        iVar.f309690o = i26;
        iVar.f309689n = 0L;
        iVar.f309688m = true;
        nb4.t tVar = iVar.f309682g;
        if (tVar != null) {
            tVar.b(new nb4.f(iVar, scriptModel));
        }
        h hVar = new h(this);
        i iVar2 = new i(this);
        m2.j("MicroMsg.VLogDirector", "setCallback", null);
        iVar.f309683h = hVar;
        iVar.f309684i = iVar2;
        gk3.g gVar = new gk3.g(new gk3.d(scriptModel.f165608g, scriptModel.f165609h, scriptModel.f165606e, i16, i17, i16, i17, 0, true, null, 512, null));
        this.f317721h = gVar;
        gVar.d();
    }
}
