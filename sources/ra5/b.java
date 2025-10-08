package ra5;

import com.tencent.mm.xeffect.effect.VLogEffectJNI;
import ph5.b1;

/* loaded from: classes12.dex */
public final class b extends y {
    @Override // ra5.y
    public k c() {
        return k.BlurEffect;
    }

    public final void d(float f16) {
        VLogEffectJNI.INSTANCE.setEffectParams$renderlib_release(this.f343886c, b1.d(new oh5.l(8, Float.valueOf(f16))));
    }

    public final void e(float f16) {
        VLogEffectJNI.INSTANCE.setEffectParams$renderlib_release(this.f343886c, b1.d(new oh5.l(9, Float.valueOf(f16))));
    }
}
