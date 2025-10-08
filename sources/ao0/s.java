package ao0;

import com.tencent.maas.base.Vec2;

/* loaded from: classes6.dex */
public final class s extends r {
    @Override // ao0.r
    public void a(float f16) {
        this.f8225c += f16;
    }

    @Override // ao0.r
    public float b(float f16, float f17, float f18) {
        boolean z16 = f18 > this.f8224b;
        float fAbs = Math.abs(f16 - f17);
        float f19 = this.f8223a;
        Vec2 vec2 = this.f8226d;
        if (z16) {
            vec2.f29312x = fAbs;
            vec2.f29313y = Math.abs(fAbs - f19);
        } else {
            vec2.f29312x = -fAbs;
            vec2.f29313y = -Math.abs(fAbs - f19);
        }
        return vec2.f29312x;
    }

    @Override // ao0.r
    public boolean c() {
        return Math.abs(this.f8225c) <= this.f8223a * ((float) 2);
    }
}
