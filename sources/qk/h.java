package qk;

/* loaded from: classes13.dex */
public class h extends e {

    /* renamed from: i, reason: collision with root package name */
    public float f337745i = 1.0f;

    /* renamed from: j, reason: collision with root package name */
    public boolean f337746j = true;

    @Override // qk.e
    public byte[] b(int i16, int i17, int i18) {
        this.f337746j = true;
        for (int i19 = 0; i19 < i17; i19++) {
            int i26 = 0;
            for (int i27 = 0; i27 < i16; i27++) {
                i26 += this.f337737a[i27][i19];
            }
            int iD = d(i26, this.f337746j);
            if (i19 == i17 / 2) {
                this.f337746j = true;
            }
            this.f337740d[i19] = c(iD);
        }
        return a(i18, i17);
    }

    public final int d(int i16, boolean z16) {
        float f16 = this.f337745i;
        float f17 = i16;
        int i17 = (int) (f16 * f17);
        int i18 = this.f337742f;
        if (i17 > i18) {
            float f18 = i18 / f17;
            this.f337745i = f18;
            if (f18 < 1.0f) {
                this.f337745i = f18 - ((1.0f - f18) / 16.0f);
            }
            return d(i17, false);
        }
        int i19 = this.f337743g;
        if (i17 < i19) {
            float f19 = i19 / f17;
            this.f337745i = f19;
            if (f19 < 1.0f) {
                this.f337745i = f19 - ((1.0f - f19) / 16.0f);
            }
            return d(i17, false);
        }
        if (z16 && i16 < i18 && i16 > i19) {
            if (f16 < 1.0f) {
                this.f337745i = f16 + ((1.0f - f16) / 16.0f);
            } else {
                this.f337745i = 1.0f;
            }
            this.f337746j = false;
        }
        return i17;
    }
}
