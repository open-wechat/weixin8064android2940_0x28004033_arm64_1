package ki1;

import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class h {
    public h(kotlin.jvm.internal.i iVar) {
    }

    public final float a() {
        return ((Number) ((oh5.n) ContentFloatBallView.U).getValue()).floatValue();
    }

    public final int b(int i16, int i17) {
        float f16 = ContentFloatBallView.f87999x0;
        if (f16 > 0.0f) {
            i17 = (int) (f16 * i16);
        }
        int i18 = i16 - ji1.c0.f280158j;
        int i19 = ji1.c0.f280159k;
        return Math.max(Math.min(i17, i18 - i19), i19);
    }
}
