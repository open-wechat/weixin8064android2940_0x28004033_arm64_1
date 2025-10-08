package w61;

import com.tenpay.tsm.TSMCryptoSM2Desc;
import com.tenpay.tsm.TSMStorage;
import com.tenpay.tsm.TSMTypes;

/* loaded from: classes15.dex */
public final class t1 implements b {

    /* renamed from: a */
    public final v1 f389159a;

    public t1(v1 smStorageImpl) {
        kotlin.jvm.internal.o.g(smStorageImpl, "smStorageImpl");
        this.f389159a = smStorageImpl;
    }

    public byte[] a(String desc, byte[] cipher, TSMTypes.SM2CipherFormat cipherFormat) {
        byte[] bArrDecrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(cipher, "cipher");
        kotlin.jvm.internal.o.g(cipherFormat, "cipherFormat");
        v1 v1Var = this.f389159a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrDecrypt = TSMCryptoSM2Desc.decrypt(desc, cipher, cipherFormat);
        }
        kotlin.jvm.internal.o.f(bArrDecrypt, "invoke(...)");
        return bArrDecrypt;
    }

    public byte[] b(String desc, byte[] plain, TSMTypes.SM2CipherFormat cipherFormat) {
        byte[] bArrEncrypt;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(plain, "plain");
        kotlin.jvm.internal.o.g(cipherFormat, "cipherFormat");
        v1 v1Var = this.f389159a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrEncrypt = TSMCryptoSM2Desc.encrypt(desc, plain, cipherFormat);
        }
        kotlin.jvm.internal.o.f(bArrEncrypt, "invoke(...)");
        return bArrEncrypt;
    }

    public byte[] c(String desc, byte[] msg, String id6, TSMTypes.SM2SignFormat signFormat) {
        byte[] bArrSign;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(signFormat, "signFormat");
        v1 v1Var = this.f389159a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            bArrSign = TSMCryptoSM2Desc.sign(desc, msg, id6, signFormat);
        }
        kotlin.jvm.internal.o.f(bArrSign, "invoke(...)");
        return bArrSign;
    }

    public boolean d(String desc, byte[] msg, String id6, byte[] sig, TSMTypes.SM2SignFormat signFormat) {
        boolean zVerify;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(msg, "msg");
        kotlin.jvm.internal.o.g(id6, "id");
        kotlin.jvm.internal.o.g(sig, "sig");
        kotlin.jvm.internal.o.g(signFormat, "signFormat");
        v1 v1Var = this.f389159a;
        synchronized (v1.f389161i) {
            TSMStorage.init(v1Var.f389162d, v1Var.f389163e, v1Var.f389164f);
            zVerify = TSMCryptoSM2Desc.verify(desc, msg, id6, sig, signFormat);
        }
        return zVerify;
    }
}
