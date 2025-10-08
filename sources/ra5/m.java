package ra5;

import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import ph5.b1;

/* loaded from: classes12.dex */
public final class m extends y {

    /* renamed from: d */
    public float f343876d;

    public m(long j16) {
        super(j16);
        this.f343876d = 0.5f;
    }

    @Override // ra5.y
    public k c() {
        return k.GradientBlurEffect;
    }

    public final void d(float f16) {
        VLogEffectJNI.INSTANCE.setEffectParams$renderlib_release(this.f343886c, b1.d(new oh5.l(8, Float.valueOf(f16))));
    }
}
