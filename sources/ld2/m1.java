package ld2;

import android.graphics.LinearGradient;
import android.graphics.Shader;

/* loaded from: classes2.dex */
public final class m1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int[] f297708d;

    /* renamed from: e */
    public final /* synthetic */ float[] f297709e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(int[] iArr, float[] fArr) {
        super(2);
        this.f297708d = iArr;
        this.f297709e = fArr;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new LinearGradient(0.0f, 0.0f, ((Number) obj).intValue(), ((Number) obj2).intValue(), this.f297708d, this.f297709e, Shader.TileMode.CLAMP);
    }
}
