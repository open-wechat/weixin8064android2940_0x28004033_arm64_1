package wm4;

import com.tencent.mapsdk.internal.km;

/* loaded from: classes13.dex */
public final class b0 extends rm0.c {
    /* JADX WARN: Illegal instructions before constructor call */
    public b0(int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        i16 = (i18 & 1) != 0 ? 0 : i16;
        i17 = (i18 & 2) != 0 ? 0 : i17;
        super(i16, i17, i16, i17, 2, 1);
        if (i16 == 0 || i17 == 0) {
            return;
        }
        w(i16, i17);
    }

    @Override // rm0.a
    public void s(int i16) {
        boolean z16 = i16 != this.f346944n;
        this.f346944n = i16;
        if (z16) {
            x();
        }
    }

    @Override // rm0.a
    public void w(int i16, int i17) {
        boolean z16 = (i16 == this.f346931a && i17 == this.f346932b) ? false : true;
        super.w(i16, i17);
        if (z16) {
            x();
        }
    }

    public final void x() {
        int i16;
        int i17 = this.f346932b;
        int i18 = this.f346931a;
        int i19 = km.f31538e;
        if (i17 > i18) {
            if (i17 <= 320) {
                i19 = i17;
            }
            i16 = (i18 * i19) / i17;
        } else {
            if (i18 <= 320) {
                i19 = i18;
            }
            int i26 = (i17 * i19) / i18;
            i16 = i19;
            i19 = i26;
        }
        if (this.f346944n % 180 != 0) {
            u(i19, i16);
        } else {
            u(i16, i19);
        }
    }
}
