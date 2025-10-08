package q65;

import android.graphics.Rect;
import android.util.Size;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.mm.xeffect.effect.EffectManager;
import com.tencent.tav.coremedia.TextureInfo;

/* loaded from: classes13.dex */
public final class h extends a {

    /* renamed from: e */
    public VLogDirector f333514e;

    /* renamed from: f */
    public EffectManager f333515f;

    /* renamed from: g */
    public volatile f f333516g;

    /* renamed from: h */
    public volatile boolean f333517h;

    /* renamed from: i */
    public volatile boolean f333518i;

    /* renamed from: k */
    public int f333520k;

    /* renamed from: l */
    public int f333521l;

    /* renamed from: m */
    public TextureInfo f333522m;

    /* renamed from: q */
    public c f333526q;

    /* renamed from: d */
    public final String f333513d = "VLogDirectorMultiVideoCompositionEffect";

    /* renamed from: j */
    public final Rect f333519j = new Rect();

    /* renamed from: n */
    public final e f333523n = new e("renderTracks");

    /* renamed from: o */
    public boolean f333524o = true;

    /* renamed from: p */
    public final boolean f333525p = true;

    @Override // q65.a
    public void b(int i16, int i17) {
        r65.b.c("BaseMultiVideoCompositionEffect", "updateRenderSize width:" + i16 + ", height:" + i17, new Object[0]);
        this.f333501b = new Size(i16, i17);
        if (this.f333520k == i16 && this.f333521l == i17) {
            return;
        }
        this.f333520k = i16;
        this.f333521l = i17;
        VLogDirector vLogDirector = this.f333514e;
        if (vLogDirector != null) {
            vLogDirector.g(0, 0, i16, i17);
        }
        VLogDirector vLogDirector2 = this.f333514e;
        if (vLogDirector2 != null) {
            int i18 = this.f333520k;
            int i19 = this.f333521l;
            vLogDirector2.f201421c = i18;
            vLogDirector2.f201422d = i19;
        }
        this.f333518i = true;
    }

    @Override // q65.a, com.tencent.tavkit.composition.video.TAVVideoMixEffect.Filter
    public void release() {
        String str;
        super.release();
        if (this.f333525p) {
            VLogDirector vLogDirector = this.f333514e;
            if (vLogDirector != null) {
                vLogDirector.b();
            }
            TextureInfo textureInfo = this.f333522m;
            if (textureInfo != null) {
                textureInfo.release();
            }
            this.f333522m = null;
            f fVar = this.f333516g;
            if (fVar != null) {
                fVar.b();
            }
            if (this.f333524o) {
                String str2 = this.f333513d;
                e eVar = this.f333523n;
                if (eVar.f333509c <= 0 || eVar.f333508b <= 0) {
                    str = "";
                } else {
                    str = eVar.f333507a + " totalFrame:" + eVar.f333509c + ", totalTime:" + eVar.f333508b + ", average cost:" + (eVar.f333508b / eVar.f333509c);
                }
                r65.b.c(str2, str, new Object[0]);
            }
        }
    }
}
