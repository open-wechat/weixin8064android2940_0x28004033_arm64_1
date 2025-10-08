package w61;

import com.tenpay.tsm.TSMCryptoSM4Desc;
import com.tenpay.tsm.TSMStorage;

/* loaded from: classes15.dex */
public final class u1 implements c {

    /* renamed from: a */
    public final v1 f389160a;

    public u1(v1 smStorageImpl) {
        kotlin.jvm.internal.o.g(smStorageImpl, "smStorageImpl");
        this.f389160a = smStorageImpl;
    }

    public byte[] a(String desc, byte[] cipher, byte[] iv5) {
        byte[] bArrCBCDecrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(cipher, "cipher");
        kotlin.jvm.internal.o.g(iv5, "iv");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrCBCDecrypt = TSMCryptoSM4Desc.CBCDecrypt(desc, cipher, iv5);
        }
        kotlin.jvm.internal.o.f(bArrCBCDecrypt, "invoke(...)");
        return bArrCBCDecrypt;
    }

    public byte[] b(String desc, byte[] plain, byte[] iv5) {
        byte[] bArrCBCEncrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(plain, "plain");
        kotlin.jvm.internal.o.g(iv5, "iv");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrCBCEncrypt = TSMCryptoSM4Desc.CBCEncrypt(desc, plain, iv5);
        }
        kotlin.jvm.internal.o.f(bArrCBCEncrypt, "invoke(...)");
        return bArrCBCEncrypt;
    }

    public byte[] c(String desc, byte[] cipher, byte[] iv5) {
        byte[] bArrCTRDecrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(cipher, "cipher");
        kotlin.jvm.internal.o.g(iv5, "iv");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrCTRDecrypt = TSMCryptoSM4Desc.CTRDecrypt(desc, cipher, iv5);
        }
        kotlin.jvm.internal.o.f(bArrCTRDecrypt, "invoke(...)");
        return bArrCTRDecrypt;
    }

    public byte[] d(String desc, byte[] plain, byte[] iv5) {
        byte[] bArrCTREncrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(plain, "plain");
        kotlin.jvm.internal.o.g(iv5, "iv");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrCTREncrypt = TSMCryptoSM4Desc.CTREncrypt(desc, plain, iv5);
        }
        kotlin.jvm.internal.o.f(bArrCTREncrypt, "invoke(...)");
        return bArrCTREncrypt;
    }

    public byte[] e(String desc, byte[] cipher) {
        byte[] bArrECBDecrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(cipher, "cipher");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrECBDecrypt = TSMCryptoSM4Desc.ECBDecrypt(desc, cipher);
        }
        kotlin.jvm.internal.o.f(bArrECBDecrypt, "invoke(...)");
        return bArrECBDecrypt;
    }

    public byte[] f(String desc, byte[] plain) {
        byte[] bArrECBEncrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(plain, "plain");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrECBEncrypt = TSMCryptoSM4Desc.ECBEncrypt(desc, plain);
        }
        kotlin.jvm.internal.o.f(bArrECBEncrypt, "invoke(...)");
        return bArrECBEncrypt;
    }

    public byte[] g(String desc, byte[] cipher, byte[] tag, byte[] iv5, byte[] aad) {
        byte[] bArrGCMDecrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(cipher, "cipher");
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(aad, "aad");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrGCMDecrypt = TSMCryptoSM4Desc.GCMDecrypt(desc, cipher, tag, iv5, aad);
        }
        kotlin.jvm.internal.o.f(bArrGCMDecrypt, "invoke(...)");
        return bArrGCMDecrypt;
    }

    public byte[][] h(String desc, byte[] plain, byte[] iv5, byte[] aad) {
        byte[][] bArrGCMEncrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(plain, "plain");
        kotlin.jvm.internal.o.g(iv5, "iv");
        kotlin.jvm.internal.o.g(aad, "aad");
        v1 v1Var = this.f389160a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrGCMEncrypt = TSMCryptoSM4Desc.GCMEncrypt(desc, plain, iv5, aad);
        }
        kotlin.jvm.internal.o.f(bArrGCMEncrypt, "invoke(...)");
        return bArrGCMEncrypt;
    }
}
