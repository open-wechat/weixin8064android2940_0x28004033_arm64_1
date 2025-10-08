package m81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class d implements r11.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f303315d;

    public d(e eVar) {
        this.f303315d = eVar;
    }

    @Override // r11.f
    public void a(String str, r11.b bVar) {
        final df.b bVar2;
        e eVar = this.f303315d;
        if (str.equalsIgnoreCase(eVar.f303318c)) {
            if (bVar != r11.b.BACKGROUND) {
                if (bVar != r11.b.FOREGROUND || (bVar2 = eVar.f303316a) == null) {
                    return;
                }
                bVar2.getClass();
                bVar2.L(new Runnable() { // from class: df.b$$j
                    @Override // java.lang.Runnable
                    public final void run() {
                        AtomicBoolean atomicBoolean;
                        b bVar3 = bVar2;
                        bVar3.E = false;
                        m2.j(bVar3.w(), "onRuntimeEnterForeground, mIsWebViewInBackground: %b, mPassiveMute: %b", Boolean.valueOf(bVar3.F), Boolean.valueOf(bVar3.A));
                        if (!bVar3.F && (bVar3.A || !bVar3.y())) {
                            if (bVar3.A) {
                                m2.j(bVar3.w(), "onRuntimeEnterForeground, passiveMute, unMute", null);
                                bVar3.P();
                            }
                            if (bVar3.z()) {
                                m2.j(bVar3.w(), "onRuntimeEnterForeground, isPlaying, requestFocus", null);
                                bVar3.f210847z.requestFocus();
                            }
                        }
                        if (bVar3.F || (atomicBoolean = bVar3.G) == null) {
                            return;
                        }
                        boolean z16 = atomicBoolean.get();
                        bVar3.G = null;
                        if (z16) {
                            m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "onRuntimeEnterForeground, isPlayingWhenEnterBackground, try resume", null);
                            a aVar = bVar3.f210833i;
                            if (aVar == null) {
                                m2.s(bVar3.w(), "onRuntimeEnterForeground, adapter is null", null);
                            } else {
                                aVar.j();
                            }
                        }
                    }
                });
                return;
            }
            final df.b bVar3 = eVar.f303316a;
            if (bVar3 != null) {
                final int iB = h81.h.b(str);
                bVar3.getClass();
                bVar3.L(new Runnable() { // from class: df.b$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        b bVar4 = bVar3;
                        bVar4.E = true;
                        a aVar = bVar4.f210833i;
                        if (aVar == null || bVar4.G != null) {
                            return;
                        }
                        boolean zIsPlaying = ((r) aVar).isPlaying();
                        bVar4.G = new AtomicBoolean(zIsPlaying);
                        m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "onRuntimeEnterBackground, isPlayingWhenEnterBackground:%s", Boolean.valueOf(zIsPlaying));
                        m2.j(bVar4.w(), "onRuntimeEnterBackground, abandonFocus", null);
                        bVar4.f210847z.a();
                        if (bVar4.R && bVar4.t()) {
                            m2.j("MicroMsg.SameLayer.LivePlayerPluginHandler", "onRuntimeEnterBackground, background play audio is enabled", null);
                            return;
                        }
                        if (bVar4.f210836o != null) {
                            AppBrandRuntime appBrandRuntimeA = h81.h.a(bVar4.f210837p);
                            l81.i iVar = appBrandRuntimeA != null ? (l81.i) appBrandRuntimeA.Y(l81.i.class) : null;
                            if (iVar != null ? iVar.d(bVar4, iB) : false) {
                                m2.j(bVar4.w(), "onRuntimeEnterBackground, should intercept enter background, return", null);
                                return;
                            }
                        }
                        ((r) bVar4.f210833i).c();
                        if (zIsPlaying) {
                            bVar4.B("stop");
                        }
                    }
                });
            }
        }
    }
}
