package t8;

import com.google.android.exoplayer2.Format;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class p0 {

    /* renamed from: a */
    public final int f362204a;

    /* renamed from: b */
    public final Format[] f362205b;

    /* renamed from: c */
    public int f362206c;

    public p0(Format... formatArr) {
        j9.a.d(formatArr.length > 0);
        this.f362205b = formatArr;
        this.f362204a = formatArr.length;
    }

    public int a(Format format) {
        int i16 = 0;
        while (true) {
            Format[] formatArr = this.f362205b;
            if (i16 >= formatArr.length) {
                return -1;
            }
            if (format == formatArr[i16]) {
                return i16;
            }
            i16++;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p0.class != obj.getClass()) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return this.f362204a == p0Var.f362204a && Arrays.equals(this.f362205b, p0Var.f362205b);
    }

    public int hashCode() {
        if (this.f362206c == 0) {
            this.f362206c = u5.CTRL_INDEX + Arrays.hashCode(this.f362205b);
        }
        return this.f362206c;
    }
}
