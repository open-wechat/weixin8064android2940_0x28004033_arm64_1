package fd5;

import android.security.keystore.KeyGenParameterSpec;
import java.security.spec.AlgorithmParameterSpec;

/* loaded from: classes8.dex */
public class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final KeyGenParameterSpec.Builder f227970a;

    public b(String str, int i16) {
        super(str, i16);
        this.f227970a = null;
        this.f227970a = new KeyGenParameterSpec.Builder(str, i16);
    }

    @Override // fd5.c
    public AlgorithmParameterSpec a() {
        return this.f227970a.build();
    }

    @Override // fd5.c
    public c c(String... strArr) {
        this.f227970a.setDigests(strArr);
        return this;
    }

    @Override // fd5.c
    public c d(String... strArr) {
        this.f227970a.setSignaturePaddings(strArr);
        return this;
    }

    @Override // fd5.c
    public c e(boolean z16) {
        this.f227970a.setUserAuthenticationRequired(z16);
        return this;
    }
}
