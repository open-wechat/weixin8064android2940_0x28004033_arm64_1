package o71;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import c71.q1;
import c71.v1;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import w81.a$$a;

/* loaded from: classes8.dex */
public class i0 extends x {

    /* renamed from: d0 */
    public static final v55.n0 f317025d0 = new v55.n0(new i0$$a());
    public final int Z;

    /* renamed from: a0 */
    public int f317026a0;

    /* renamed from: b0 */
    public volatile l0 f317027b0;

    /* renamed from: c0 */
    public volatile m0 f317028c0;

    public i0(Handler handler) {
        super(handler);
        this.Z = ((n0) f317025d0.b()).Xf();
        this.f317026a0 = 0;
        this.f317027b0 = null;
        this.f317028c0 = null;
    }

    @Override // o71.x, m71.a
    public boolean D(int i16, int i17) {
        boolean zD = super.D(i16, i17);
        StringBuilder sb6 = new StringBuilder("notifyErrorWorkaroundOnErrorIfNeed, channel: ");
        int i18 = this.Z;
        sb6.append(i18);
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", sb6.toString(), null);
        if (i18 == 1 || i18 == 2) {
            this.f317026a0 = 0;
        }
        return zD;
    }

    @Override // o71.x
    public int K(Uri uri) {
        return i.f317024a.a(p71.a.f325564e, uri);
    }

    @Override // o71.x
    public h9.j L(Map map) {
        h9.j jVarW3;
        i9.i iVar;
        oh5.g gVar = g.f317016a;
        Context context = this.f317048q;
        p71.a aVar = p71.a.f325564e;
        kotlin.jvm.internal.o.g(context, "context");
        if (map == null && !v1.n().f19979e) {
            if (aVar == null) {
                jVarW3 = null;
            } else if (((Boolean) ((oh5.n) g.f317016a).getValue()).booleanValue()) {
                p71.h hVar = (p71.h) aVar.f325565d;
                synchronized (hVar) {
                    if (!hVar.f325582g) {
                        i9.c cVar = hVar.f325579d;
                        if (cVar != null && (iVar = hVar.f325580e) != null) {
                            hVar.f325581f = new p71.f(cVar, iVar);
                        }
                        hVar.f325582g = true;
                    }
                }
                p71.f fVar = hVar.f325581f;
                jVarW3 = fVar != null ? fVar.f325577d : hVar.f325580e;
            } else {
                jVarW3 = aVar.W3();
            }
            if (jVarW3 != null) {
                m2.j("MicroMsg.AppBrand.DataSourceFactoryCreator", "getDataSourceFactory, return customized data source factory", null);
                return jVarW3;
            }
        }
        m2.j("MicroMsg.AppBrand.DataSourceFactoryCreator", "getDataSourceFactory, return default data source factory", null);
        return z.a(context, map);
    }

    @Override // o71.x
    public q1 N() {
        return p71.a.f325564e;
    }

    @Override // o71.x
    public void P() {
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "notifyErrorWorkaroundOnLoadError1IfNeed, channel: " + this.Z, null);
        int i16 = this.Z;
        if (i16 == 1) {
            int i17 = this.f317026a0 + 1;
            this.f317026a0 = i17;
            if (3 <= i17) {
                m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "notifyErrorWorkaround1OnLoadError1", null);
                D(TXLiteAVCode.ERR_BGM_INVALID_URL, -2);
                return;
            }
            return;
        }
        if (i16 != 2) {
            return;
        }
        c8.i iVar = this.f317049r;
        if (iVar != null) {
            m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "notifyErrorWorkaround2OnLoadError, send DUMMY message to do some work", null);
            ((c8.k) iVar).d(k0.f317031d);
        }
        int i18 = this.f317026a0 + 1;
        this.f317026a0 = i18;
        if (4 <= i18) {
            m2.s("MicroMsg.SameLayer.ExoMediaPlayer", "notifyErrorWorkaround2OnLoadError1, loadErrorCount: " + this.f317026a0, null);
            m0 m0Var = this.f317028c0;
            if (m0Var != null) {
                ((a$$a) m0Var).f389793a.f389792a.f389812s++;
            }
        }
    }

    @Override // o71.x
    public void Q() {
        StringBuilder sb6 = new StringBuilder("notifyErrorWorkaroundOnLoadError2IfNeed, channel: ");
        int i16 = this.Z;
        sb6.append(i16);
        m2.j("MicroMsg.SameLayer.ExoMediaPlayer", sb6.toString(), null);
        if (i16 != 2) {
            return;
        }
        this.f317026a0 = 0;
    }

    public i0(Handler handler, int i16, int i17, int i18) {
        super(handler, 0, 0.75f, 10000, 25000, i16, i17, i18, 5000);
        this.Z = ((n0) f317025d0.b()).Xf();
        this.f317026a0 = 0;
        this.f317027b0 = null;
        this.f317028c0 = null;
    }
}
