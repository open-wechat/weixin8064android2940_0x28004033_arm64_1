package g9;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.util.Arrays;

/* loaded from: classes15.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f236830a;

    /* renamed from: b, reason: collision with root package name */
    public final m[] f236831b;

    /* renamed from: c, reason: collision with root package name */
    public int f236832c;

    public n(m... mVarArr) {
        this.f236831b = mVarArr;
        this.f236830a = mVarArr.length;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || n.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f236831b, ((n) obj).f236831b);
    }

    public int hashCode() {
        if (this.f236832c == 0) {
            this.f236832c = u5.CTRL_INDEX + Arrays.hashCode(this.f236831b);
        }
        return this.f236832c;
    }
}
