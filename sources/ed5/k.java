package ed5;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes15.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public final Signature f220571a;

    /* renamed from: b, reason: collision with root package name */
    public final Cipher f220572b;

    /* renamed from: c, reason: collision with root package name */
    public final Mac f220573c;

    public k(Signature signature) {
        this.f220571a = signature;
        this.f220572b = null;
        this.f220573c = null;
    }

    public k(Cipher cipher) {
        this.f220572b = cipher;
        this.f220571a = null;
        this.f220573c = null;
    }

    public k(Mac mac) {
        this.f220573c = mac;
        this.f220572b = null;
        this.f220571a = null;
    }
}
