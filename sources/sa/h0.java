package sa;

import com.google.android.gms.common.internal.Objects;
import java.security.KeyPair;
import java.security.PublicKey;

/* loaded from: classes11.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final KeyPair f354142a;

    /* renamed from: b, reason: collision with root package name */
    public final long f354143b;

    public h0(KeyPair keyPair, long j16) {
        this.f354142a = keyPair;
        this.f354143b = j16;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        if (this.f354143b == h0Var.f354143b) {
            KeyPair keyPair = this.f354142a;
            PublicKey publicKey = keyPair.getPublic();
            KeyPair keyPair2 = h0Var.f354142a;
            if (publicKey.equals(keyPair2.getPublic()) && keyPair.getPrivate().equals(keyPair2.getPrivate())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        KeyPair keyPair = this.f354142a;
        return Objects.hashCode(keyPair.getPublic(), keyPair.getPrivate(), Long.valueOf(this.f354143b));
    }
}
