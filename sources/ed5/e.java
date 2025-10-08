package ed5;

import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes15.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Signature f220566a;

    /* renamed from: b, reason: collision with root package name */
    public final Cipher f220567b;

    /* renamed from: c, reason: collision with root package name */
    public final Mac f220568c;

    public e(Signature signature) {
        this.f220566a = signature;
        this.f220567b = null;
        this.f220568c = null;
    }

    public e(Cipher cipher) {
        this.f220567b = cipher;
        this.f220566a = null;
        this.f220568c = null;
    }

    public e(Mac mac) {
        this.f220568c = mac;
        this.f220567b = null;
        this.f220566a = null;
    }
}
