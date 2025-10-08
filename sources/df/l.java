package df;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import o51.k1;

/* loaded from: classes8.dex */
public class l implements ze.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210886a;

    public l(b bVar) {
        this.f210886a = bVar;
    }

    @Override // ze.e
    public void a(final int i16) {
        final b bVar = this.f210886a;
        m2.j(bVar.w(), "onBackground, type: " + i16, null);
        bVar.getClass();
        bVar.L(new Runnable() { // from class: df.b$$f
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                int i17 = i16;
                m2.j(bVar2.w(), "*** handler(%s) handleWebViewBackground, type:%d", bVar2.q(), Integer.valueOf(i17));
                bVar2.F = true;
                m2.j(bVar2.w(), "handleWebViewBackground, type:%s, autoPauseIfNative:%s, autoPauseIfNavigate:%s, isRuntimeInBackground:%s, isPlayingWhenEnterBackground:%s", Integer.valueOf(i17), Boolean.valueOf(bVar2.f210843v), Boolean.valueOf(bVar2.f210842u), Boolean.valueOf(bVar2.E), bVar2.G);
                m2.j(bVar2.w(), "handleWebViewBackground, abandonFocus", null);
                bVar2.f210847z.a();
                if (bVar2.f210836o != null) {
                    AppBrandRuntime appBrandRuntimeA = h81.h.a(bVar2.f210837p);
                    l81.i iVar = appBrandRuntimeA != null ? (l81.i) appBrandRuntimeA.Y(l81.i.class) : null;
                    if (iVar != null ? iVar.d(bVar2, i17) : false) {
                        m2.j(bVar2.w(), "handleWebViewBackground, should intercept enter background, return", null);
                        return;
                    }
                }
                if (i17 == 4) {
                    a aVar = bVar2.f210833i;
                    if (aVar == null) {
                        m2.s(bVar2.w(), "handleWebViewBackground, adapter is null 0", null);
                    } else {
                        ((r) aVar).b();
                    }
                }
                u1 u1VarI1 = com.tencent.mm.plugin.appbrand.jsapi.media.n.f77090e.i1(bVar2.f210842u, bVar2.f210843v);
                m2.j(bVar2.w(), "handleWebViewBackground, autoPauseStrategy: %s", u1VarI1);
                ze.f fVar = bVar2.f210837p;
                if (!u1VarI1.a(fVar == null ? null : fVar.l(), h81.h.c(i17))) {
                    AtomicBoolean atomicBoolean = bVar2.G;
                    if (atomicBoolean == null || !atomicBoolean.get()) {
                        m2.j(bVar2.w(), "handleWebViewBackground, live player not auto pause, ignore resume, type:%s", Integer.valueOf(i17));
                        a aVar2 = bVar2.f210833i;
                        if (aVar2 == null || bVar2.G != null) {
                            return;
                        }
                        bVar2.G = new AtomicBoolean(((r) aVar2).isPlaying());
                        return;
                    }
                    m2.j(bVar2.w(), "handleWebViewBackground, live player not auto pause, try resume, type:%s", Integer.valueOf(i17));
                    a aVar3 = bVar2.f210833i;
                    if (aVar3 == null) {
                        m2.s(bVar2.w(), "handleWebViewBackground, adapter is null 1", null);
                        return;
                    } else {
                        ((r) aVar3).j();
                        return;
                    }
                }
                a aVar4 = bVar2.f210833i;
                if (aVar4 == null || bVar2.G != null) {
                    return;
                }
                boolean zIsPlaying = ((r) aVar4).isPlaying();
                bVar2.G = new AtomicBoolean(zIsPlaying);
                if (bVar2.R && 1 != i17 && bVar2.t()) {
                    m2.j(bVar2.w(), "handleWebViewBackground runnable, background play audio is enabled, do not pause", null);
                    return;
                }
                if (bVar2.f210830J.a(bVar2.f210837p)) {
                    m2.j(bVar2.w(), "handleWebViewBackground runnable, i am pip player, do not pause", null);
                    return;
                }
                k1 k1VarC = ((r) bVar2.f210833i).c();
                if (zIsPlaying) {
                    bVar2.B("stop");
                }
                m2.j(bVar2.w(), "handleWebViewBackground, isPlayingWhenEnterBackground:%s, code:%d info:%s", Boolean.valueOf(zIsPlaying), Integer.valueOf(k1VarC.f316580a), k1VarC.f316581b);
            }
        });
    }

    @Override // ze.e
    public void b() {
        final b bVar = this.f210886a;
        m2.j(bVar.w(), "onForeground", null);
        bVar.getClass();
        bVar.L(new Runnable() { // from class: df.b$$g
            @Override // java.lang.Runnable
            public final void run() {
                AtomicBoolean atomicBoolean;
                b bVar2 = bVar;
                m2.j(bVar2.w(), "*** handler(%s) handleWebViewForeground", bVar2.q());
                bVar2.F = false;
                m2.j(bVar2.w(), "handleWebViewForeground, isRuntimeInBackground: %b, passiveMute: %b", Boolean.valueOf(bVar2.E), Boolean.valueOf(bVar2.A));
                if (!bVar2.E && (bVar2.A || !bVar2.y())) {
                    if (bVar2.A) {
                        m2.j(bVar2.w(), "handleWebViewForeground, passiveMute, unMute", null);
                        bVar2.P();
                    }
                    if (bVar2.z()) {
                        m2.j(bVar2.w(), "handleWebViewForeground, isPlaying, requestFocus", null);
                        bVar2.f210847z.requestFocus();
                    }
                }
                if (bVar2.E || bVar2.f210833i == null || (atomicBoolean = bVar2.G) == null) {
                    return;
                }
                boolean z16 = atomicBoolean.get();
                bVar2.G = null;
                if (z16) {
                    k1 k1VarJ = bVar2.f210833i.j();
                    m2.j(bVar2.w(), "handleWebViewForeground, code:%d info:%s", Integer.valueOf(k1VarJ.f316580a), k1VarJ.f316581b);
                }
            }
        });
    }

    @Override // ze.e
    public void onDestroy() {
        final b bVar = this.f210886a;
        bVar.getClass();
        bVar.L(new Runnable() { // from class: df.b$$h
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = bVar;
                m2.j(bVar2.w(), "*** handler(%s) handleWebViewDestroy", bVar2.q());
                bVar2.J();
            }
        });
    }
}
