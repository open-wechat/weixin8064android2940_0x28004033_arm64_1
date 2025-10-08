package p42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a */
    public final int f324239a;

    /* renamed from: b */
    public final boolean f324240b;

    /* renamed from: c */
    public boolean f324241c;

    /* renamed from: d */
    public c f324242d = c.f324216e;

    /* renamed from: e */
    public ra f324243e;

    /* renamed from: f */
    public kr2 f324244f;

    public e(int i16, boolean z16, boolean z17) {
        this.f324239a = i16;
        this.f324240b = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f324239a == eVar.f324239a && this.f324240b == eVar.f324240b;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f324239a) * 31) + Boolean.hashCode(false)) * 31) + Boolean.hashCode(this.f324240b);
    }

    public String toString() {
        return "RenderParam(maxSize=" + this.f324239a + ", isShort=false, dropOverSizeRedDot=" + this.f324240b + ')';
    }
}
