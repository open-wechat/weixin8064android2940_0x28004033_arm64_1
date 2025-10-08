package ge4;

import android.app.Activity;
import java.util.Arrays;

/* loaded from: classes9.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f237869a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f237870b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f237871c;

    public m(Activity context, byte[] buff, di5.l completion) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buff, "buff");
        kotlin.jvm.internal.o.g(completion, "completion");
        this.f237869a = context;
        this.f237870b = buff;
        this.f237871c = completion;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f237869a, mVar.f237869a) && kotlin.jvm.internal.o.b(this.f237870b, mVar.f237870b) && kotlin.jvm.internal.o.b(this.f237871c, mVar.f237871c);
    }

    public int hashCode() {
        return (((this.f237869a.hashCode() * 31) + Arrays.hashCode(this.f237870b)) * 31) + this.f237871c.hashCode();
    }

    public String toString() {
        return "WeCoinSubscribeParameter(context=" + this.f237869a + ", buff=" + Arrays.toString(this.f237870b) + ", completion=" + this.f237871c + ')';
    }
}
