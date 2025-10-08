package af1;

import android.util.Size;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Objects;
import oh5.f0;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ s f2866d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f2867e;

    /* renamed from: f */
    public final /* synthetic */ Size f2868f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(s sVar, di5.l lVar, Size size) {
        super(1);
        this.f2866d = sVar;
        this.f2867e = lVar;
        this.f2868f = size;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            MagicBrush magicBrush = this.f2866d.f2885u;
            if (magicBrush == null) {
                s sVar = this.f2866d;
                di5.l lVar = this.f2867e;
                if (s.F) {
                    String str = sVar.f2873f;
                }
                if (lVar != null) {
                    lVar.invoke(Boolean.FALSE);
                }
            } else {
                s sVar2 = this.f2866d;
                Size size = this.f2868f;
                p pVar = new p(sVar2);
                if (s.F) {
                    sVar2.getClass();
                    Objects.toString(size);
                }
                if (sVar2.f2882r) {
                    m2.j(sVar2.f2873f, "setupWebGLExtTextureIfNeed, already registerSurface", null);
                } else {
                    m2.j(sVar2.f2873f, "setupWebGLExtTextureIfNeed, registerSurface", null);
                    MBExternalTexturePlugin mBExternalTexturePlugin = magicBrush.f30021e;
                    kotlin.jvm.internal.o.f(mBExternalTexturePlugin, "getExternalTexturePlugin(...)");
                    ig.a.a(mBExternalTexturePlugin, "livepusher", sVar2.f2871d.f298014d, size.getWidth(), size.getHeight(), null, new n(sVar2, pVar), new o(sVar2), false, 128, null);
                    sVar2.f2882r = true;
                }
                di5.l lVar2 = this.f2867e;
                if (lVar2 != null) {
                    lVar2.invoke(Boolean.TRUE);
                }
            }
        } else {
            m2.j(this.f2866d.f2873f, "startCustomVideoCaptureIfNeed, setupWebGLEnv failure", null);
            di5.l lVar3 = this.f2867e;
            if (lVar3 != null) {
                lVar3.invoke(Boolean.FALSE);
            }
        }
        return f0.f319900a;
    }
}
