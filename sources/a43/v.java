package a43;

import android.content.Context;
import b43.v0;
import b43.w0;
import bv4.n0;
import com.tencent.mm.plugin.magicbrush.texture.IPCExternalTextureEventData;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import s00.x0;
import xh0.y;
import y00.l0;

/* loaded from: classes12.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final String f967a;

    /* renamed from: b, reason: collision with root package name */
    public final int f968b;

    /* renamed from: c, reason: collision with root package name */
    public final int f969c;

    /* renamed from: d, reason: collision with root package name */
    public final int f970d;

    /* renamed from: e, reason: collision with root package name */
    public final xh0.w f971e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f972f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f973g;

    public v(String finder_export_id, String finder_object_id, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(finder_export_id, "finder_export_id");
        kotlin.jvm.internal.o.g(finder_object_id, "finder_object_id");
        this.f967a = finder_export_id;
        this.f968b = i16;
        this.f969c = i17;
        this.f970d = i18;
        l0 l0Var = (l0) n0.c(l0.class);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xh0.w wVarAa = ((v00.q) l0Var).aa(context);
        this.f971e = wVarAa;
        xh0.t tVar = (xh0.t) wVarAa;
        tVar.D(true);
        tVar.G(y.B, 23);
        sb5.d dVar = tVar.f423677f;
        if (dVar != null) {
            dVar.f354646h = new q();
        }
        tVar.K(0);
        tVar.E(new r(this));
    }

    public static final void a(v vVar, String str) {
        vVar.getClass();
        String str2 = w0.f11921a.a(v0.f11918d) ? z9.f182649a : z9.f182655g;
        if (str2 == null) {
            str2 = z9.f182655g;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(str2, new IPCExternalTextureEventData(vVar.f968b, str), w.class, t.f964d);
    }

    public final void b() {
        m2.j("MicroMsg.MBFinderLivePlayerItem", "destroy, playId: " + this.f968b, null);
        this.f972f = false;
        xh0.w wVar = this.f971e;
        sb5.d dVar = ((xh0.t) wVar).f423677f;
        if (dVar != null) {
            dVar.f354646h = new s();
        }
        xh0.w.s(wVar, false, false, false, 6, null);
        ((xh0.t) wVar).x();
    }

    public final void c(i callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        if (this.f973g) {
            ((o33.a) callback).a(1, "cgi still requesting");
            return;
        }
        if (((xh0.t) this.f971e).u()) {
            ((o33.a) callback).a(1, "already playing");
            return;
        }
        this.f973g = true;
        this.f972f = true;
        bv4.m mVarC = n0.c(x0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        x0.kf((x0) mVarC, 0L, "", 65, 2, "", true, null, 0L, null, false, false, this.f967a, null, 0, 10176, null).j().K(new u(this, callback));
    }
}
