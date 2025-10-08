package hd5;

import gd5.o;
import gd5.r;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;

/* loaded from: classes15.dex */
public class a extends c {
    @Override // hd5.c, hd5.b
    public gd5.k b() throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        gd5.h.c("Soter.CertSoterCore", "soter: start generate ask", new Object[0]);
        if (m()) {
            try {
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", this.f260709b);
                keyPairGenerator.initialize(fd5.c.b(gd5.j.a().f237615a + ".addcounter.auto_signed_when_get_pubkey_attk", 16).c("SHA-256").d("PSS").a());
                long jNanoTime = System.nanoTime();
                keyPairGenerator.generateKeyPair();
                gd5.h.c("Soter.CertSoterCore", "soter: generate successfully. cost: %d ms", Long.valueOf(((System.nanoTime() - jNanoTime) / 1000) / 1000));
                o.b();
                return new gd5.k(0);
            } catch (Exception e16) {
                gd5.h.b("Soter.CertSoterCore", "soter: generateAppGlobalSecureKey " + e16.toString(), new Object[0]);
                gd5.h.d("Soter.CertSoterCore", e16, "soter: generateAppGlobalSecureKey error");
                gd5.i.b(103, "CertSoter: generateAppGlobalSecureKey.", e16);
                return new gd5.k(4, e16.toString());
            } catch (OutOfMemoryError e17) {
                gd5.h.d("Soter.CertSoterCore", e17, "soter: out of memory when generate ASK!! maybe no attk inside");
                o.a();
            }
        } else {
            gd5.h.b("Soter.CertSoterCore", "soter: not support soter", new Object[0]);
        }
        return new gd5.k(2);
    }

    @Override // hd5.c, hd5.b
    public r d() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        gd5.h.c("Soter.CertSoterCore", "soter: start get app global secure key pub", new Object[0]);
        if (m()) {
            try {
                KeyStore keyStore = KeyStore.getInstance(this.f260709b);
                keyStore.load(null);
                try {
                    Certificate[] certificateChain = keyStore.getCertificateChain(gd5.j.a().f237615a);
                    if (certificateChain != null) {
                        o.b();
                        return new r(certificateChain);
                    }
                    gd5.h.b("Soter.CertSoterCore", "soter: key can not be retrieved", new Object[0]);
                    gd5.i.a(103, "CertSoter: getAppGlobalSecureKeyModel. keyStore.getCertificateChain is null");
                    return null;
                } catch (ClassCastException e16) {
                    gd5.h.b("Soter.CertSoterCore", "soter: cast error: " + e16.toString(), new Object[0]);
                    gd5.i.b(103, "CertSoter: getAppGlobalSecureKeyModel.", e16);
                    return null;
                }
            } catch (Exception e17) {
                gd5.h.d("Soter.CertSoterCore", e17, "soter: error when get ask");
                gd5.i.b(103, "CertSoter: getAppGlobalSecureKeyModel.", e17);
            } catch (OutOfMemoryError e18) {
                gd5.h.d("Soter.CertSoterCore", e18, "soter: out of memory when getting ask!! maybe no attk inside");
                o.a();
            }
        } else {
            gd5.h.b("Soter.CertSoterCore", "soter: not support soter", new Object[0]);
        }
        return null;
    }

    @Override // hd5.c
    public Signature u(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, InvalidKeyException, KeyStoreException, CertificateException {
        gd5.h.a("Monday", "CertSoterCore initAuthKeySignature", new Object[0]);
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.CertSoterCore", "soter: auth key name is null or nil. abort.", new Object[0]);
            return null;
        }
        Signature signature = Signature.getInstance("SHA256withRSA/PSS");
        KeyStore keyStore = KeyStore.getInstance(this.f260709b);
        keyStore.load(null);
        Key key = keyStore.getKey(str, null);
        if (key != null) {
            signature.initSign((PrivateKey) key);
            return signature;
        }
        gd5.h.b("Soter.CertSoterCore", "soter: entry not exists", new Object[0]);
        return null;
    }
}
