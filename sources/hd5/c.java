package hd5;

import android.content.Context;
import com.tencent.soter.soterserver.SoterSessionResult;
import gd5.o;
import gd5.r;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.Security;
import java.security.Signature;
import java.security.UnrecoverableEntryException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;

/* loaded from: classes15.dex */
public class c extends b implements gd5.b {

    /* renamed from: c */
    public static boolean f260708c;

    /* renamed from: b */
    public final String f260709b;

    public c(String str) {
        this.f260709b = "SoterKeyStore";
        this.f260709b = str;
    }

    public static void v() {
        try {
            try {
                try {
                    Method method = Class.forName("android.security.keystore.SoterKeyStoreProvider").getMethod("install", new Class[0]);
                    method.setAccessible(true);
                    method.invoke(null, new Object[0]);
                } catch (NoSuchMethodException unused) {
                    gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: function not found", new Object[0]);
                } catch (InvocationTargetException unused2) {
                    gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: InvocationTargetException", new Object[0]);
                }
            } catch (ClassNotFoundException unused3) {
                gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: no SoterProvider found", new Object[0]);
            } catch (IllegalAccessException unused4) {
                gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: cannot access", new Object[0]);
            }
        } finally {
            f260708c = true;
        }
    }

    @Override // hd5.b
    public byte[] a(long j16) {
        return new byte[0];
    }

    @Override // hd5.b
    public gd5.k b() throws NoSuchAlgorithmException, IOException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: start generate ask", new Object[0]);
        if (m()) {
            try {
                KeyStore.getInstance(this.f260709b).load(null);
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "SoterKeyStore");
                keyPairGenerator.initialize(fd5.c.b(gd5.j.a().f237615a + ".addcounter.auto_signed_when_get_pubkey_attk", 4).c("SHA-256").d("PSS").a());
                long jNanoTime = System.nanoTime();
                keyPairGenerator.generateKeyPair();
                gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: generate global successfully. cost: %d ms", Long.valueOf(((System.nanoTime() - jNanoTime) / 1000) / 1000));
                o.b();
                return new gd5.k(0);
            } catch (Exception e16) {
                gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: generateAppGlobalSecureKey " + e16.toString(), new Object[0]);
                gd5.h.d("Soter.SoterCoreBeforeTreble", e16, "soter: generateAppGlobalSecureKey error");
                gd5.i.b(103, "BeforeTreble: generateAppGlobalSecureKey.", e16);
                return new gd5.k(4, e16.toString());
            } catch (OutOfMemoryError e17) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e17, "soter: out of memory when generate ASK!! maybe no attk inside");
                o.a();
            }
        } else {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter", new Object[0]);
        }
        return new gd5.k(2);
    }

    @Override // hd5.b
    public gd5.k c(String str) throws NoSuchAlgorithmException, IOException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        String str2 = this.f260709b;
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: auth key name is null or nil. abort.", new Object[0]);
            return new gd5.k(1, "no authKeyName");
        }
        if (m()) {
            try {
                if (!g()) {
                    return new gd5.k(3, "app secure key not exist");
                }
                KeyStore.getInstance(str2).load(null);
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", str2);
                try {
                    keyPairGenerator.initialize(fd5.c.b(str + String.format(".addcounter.auto_signed_when_get_pubkey(%s).secmsg_and_counter_signed_when_sign", gd5.j.a().f237615a), 4).c("SHA-256").e(true).d("PSS").a());
                    long jNanoTime = System.nanoTime();
                    keyPairGenerator.generateKeyPair();
                    gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: generate auth successfully, cost: %d ms", Long.valueOf(((System.nanoTime() - jNanoTime) / 1000) / 1000));
                    o.b();
                    return new gd5.k(0);
                } catch (Error e16) {
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: cause error. maybe reflection exception: " + e16.toString(), new Object[0]);
                    gd5.i.a(103, "BeforeTreble: generateAuthKey error:" + e16);
                    return new gd5.k(6, e16.toString());
                } catch (Exception e17) {
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: cause exception. maybe reflection exception: " + e17.toString(), new Object[0]);
                    gd5.i.b(103, "BeforeTreble: generateAuthKey.", e17);
                    return new gd5.k(6, e17.toString());
                }
            } catch (Exception e18) {
                gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: generate auth key failed: " + e18.toString(), new Object[0]);
                gd5.i.b(103, "BeforeTreble: generateAuthKey.", e18);
                return new gd5.k(6, e18.toString());
            } catch (OutOfMemoryError e19) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e19, "soter: out of memory when generate AuthKey!! maybe no attk inside");
                o.a();
            } catch (Error e26) {
                gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: outside cause error. maybe reflection exception: " + e26.toString(), new Object[0]);
                gd5.i.a(103, "BeforeTreble: generateAuthKey outside error:" + e26);
                return new gd5.k(6, e26.toString());
            }
        } else {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter", new Object[0]);
        }
        return new gd5.k(2);
    }

    @Override // hd5.b
    public r d() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: start get app global secure key pub", new Object[0]);
        if (m()) {
            try {
                KeyStore keyStore = KeyStore.getInstance(this.f260709b);
                keyStore.load(null);
                try {
                    Key key = keyStore.getKey(gd5.j.a().f237615a, "from_soter_ui".toCharArray());
                    if (key != null) {
                        o.b();
                        return b.q(key.getEncoded());
                    }
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: key can not be retrieved", new Object[0]);
                    gd5.i.a(103, "BeforeTreble: getAppGlobalSecureKeyModel. keyStore.getKey is null");
                    return null;
                } catch (ClassCastException e16) {
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: cast error: " + e16.toString(), new Object[0]);
                    gd5.i.b(103, "BeforeTreble: getAppGlobalSecureKeyModel.", e16);
                    return null;
                }
            } catch (Exception e17) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e17, "soter: error when get ask");
                gd5.i.b(103, "BeforeTreble: getAppGlobalSecureKeyModel.", e17);
            } catch (OutOfMemoryError e18) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e18, "soter: out of memory when getting ask!! maybe no attk inside");
                o.a();
            }
        } else {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter", new Object[0]);
        }
        return null;
    }

    @Override // hd5.b
    public Signature e(String str) {
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: auth key name is null or nil. abort.", new Object[0]);
            return null;
        }
        if (!m()) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter" + this.f260709b, new Object[0]);
            return null;
        }
        try {
            o.b();
            return u(str);
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: exception when getSignatureResult: " + e16.toString(), new Object[0]);
            gd5.h.d("Soter.SoterCoreBeforeTreble", e16, "soter: exception when getSignatureResult");
            gd5.i.b(103, "BeforeTreble: getAuthInitAndSign.", e16);
            return null;
        } catch (OutOfMemoryError e17) {
            gd5.h.d("Soter.SoterCoreBeforeTreble", e17, "soter: out of memory when getAuthInitAndSign!! maybe no attk inside");
            o.a();
            return null;
        } catch (InvalidKeyException e18) {
            e = e18;
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: key invalid. Advice remove the key", new Object[0]);
            gd5.i.b(103, "BeforeTreble: getAuthInitAndSign.", e);
            return null;
        } catch (UnrecoverableEntryException e19) {
            e = e19;
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: key invalid. Advice remove the key", new Object[0]);
            gd5.i.b(103, "BeforeTreble: getAuthInitAndSign.", e);
            return null;
        }
    }

    @Override // hd5.b
    public r f(String str) throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException {
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: auth key name is null or nil. abort.", new Object[0]);
            return null;
        }
        boolean zM = m();
        String str2 = this.f260709b;
        if (zM) {
            try {
                KeyStore keyStore = KeyStore.getInstance(str2);
                keyStore.load(null);
                try {
                    Key key = keyStore.getKey(str, "from_soter_ui".toCharArray());
                    o.b();
                    if (key != null) {
                        return b.q(key.getEncoded());
                    }
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: key can not be retrieved", new Object[0]);
                    gd5.i.a(103, "BeforeTreble: getAuthKeyModel. keyStore.getKey is null");
                    return null;
                } catch (ClassCastException e16) {
                    gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: cast error: " + e16.toString(), new Object[0]);
                    gd5.i.b(103, "BeforeTreble: getAuthKeyModel.", e16);
                    return null;
                }
            } catch (Exception e17) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e17, "soter: error in get auth key model");
                gd5.i.b(103, "BeforeTreble: getAuthKeyModel.", e17);
            } catch (OutOfMemoryError e18) {
                gd5.h.d("Soter.SoterCoreBeforeTreble", e18, "soter: out of memory when getAuthKeyModel!! maybe no attk inside");
                o.a();
            }
        } else {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter " + str2, new Object[0]);
        }
        return null;
    }

    @Override // hd5.b
    public boolean g() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f260709b);
            keyStore.load(null);
            return keyStore.getCertificate(gd5.j.a().f237615a) != null;
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: hasAppGlobalSecureKey exception: " + e16.toString(), new Object[0]);
            gd5.i.b(103, "BeforeTreble: hasAppGlobalSecureKey.", e16);
            return false;
        }
    }

    @Override // hd5.b
    public boolean h(String str) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: authkey name not correct", new Object[0]);
            return false;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f260709b);
            keyStore.load(null);
            return keyStore.getCertificate(str) != null;
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: hasAppGlobalSecureKey exception: " + e16.toString(), new Object[0]);
            gd5.i.b(103, "BeforeTreble: hasAuthKey.", e16);
            return false;
        }
    }

    @Override // hd5.b
    public SoterSessionResult i(String str, String str2) {
        return null;
    }

    @Override // hd5.b
    public boolean j(Context context) {
        v();
        return true;
    }

    @Override // hd5.b
    public boolean k() {
        return g() && d() != null;
    }

    @Override // hd5.b
    public boolean l(String str, boolean z16) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        gd5.h.c("Soter.SoterCoreBeforeTreble", String.format("soter: checking key valid: auth key name: %s, autoDelIfNotValid: %b ", str, Boolean.valueOf(z16)), new Object[0]);
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: checking key valid: authkey name not correct", new Object[0]);
            return false;
        }
        try {
            u(str);
            gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: key valid", new Object[0]);
            o.b();
            return true;
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: occurs other exceptions: %s", e16.toString());
            gd5.h.d("Soter.SoterCoreBeforeTreble", e16, "soter: occurs other exceptions");
            return false;
        } catch (OutOfMemoryError e17) {
            gd5.h.d("Soter.SoterCoreBeforeTreble", e17, "soter: out of memory when isAuthKeyValid!! maybe no attk inside");
            o.a();
            return false;
        } catch (InvalidKeyException | UnrecoverableEntryException unused) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: key invalid.", new Object[0]);
            if (z16) {
                p(str, false);
            }
            return false;
        }
    }

    @Override // hd5.b
    public boolean m() {
        if (!f260708c) {
            v();
        }
        if (o.f237619a.b()) {
            gd5.h.f("Soter.SoterCoreBeforeTreble", "hy: the device has already triggered OOM. mark as not support", new Object[0]);
            return false;
        }
        Provider[] providers = Security.getProviders();
        if (providers == null) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: no provider supported", new Object[0]);
            return false;
        }
        for (Provider provider : providers) {
            String name = provider.getName();
            if (name != null && name.startsWith("SoterKeyStore")) {
                gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: found soter provider", new Object[0]);
                return true;
            }
        }
        gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: soter provider not found", new Object[0]);
        return false;
    }

    @Override // hd5.b
    public gd5.k o() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: start remove app global secure key", new Object[0]);
        if (!m()) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter", new Object[0]);
            return new gd5.k(2);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f260709b);
            keyStore.load(null);
            keyStore.deleteEntry(gd5.j.a().f237615a);
            return new gd5.k(0);
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: removeAppGlobalSecureKey " + e16.toString(), new Object[0]);
            return new gd5.k(5, e16.toString());
        }
    }

    @Override // hd5.b
    public gd5.k p(String str, boolean z16) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: auth key name is null or nil. abort.", new Object[0]);
            return new gd5.k(1, "no authKeyName");
        }
        gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: start remove key: " + str, new Object[0]);
        if (!m()) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: not support soter", new Object[0]);
            return new gd5.k(2);
        }
        try {
            KeyStore keyStore = KeyStore.getInstance(this.f260709b);
            keyStore.load(null);
            keyStore.deleteEntry(str);
            if (z16) {
                gd5.h.c("Soter.SoterCoreBeforeTreble", "soter: auto delete ask", new Object[0]);
                if (g()) {
                    o();
                }
            }
            return new gd5.k(0);
        } catch (Exception e16) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: removeAuthKey " + e16.toString(), new Object[0]);
            return new gd5.k(7, e16.toString());
        }
    }

    public Signature u(String str) throws NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException {
        if (gd5.l.b(str)) {
            gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: auth key name is null or nil. abort.", new Object[0]);
            return null;
        }
        Signature signature = Signature.getInstance("SHA256withRSA/PSS", "AndroidKeyStoreBCWorkaround");
        KeyStore keyStore = KeyStore.getInstance(this.f260709b);
        keyStore.load(null);
        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) keyStore.getEntry(str, null);
        if (privateKeyEntry != null) {
            signature.initSign(privateKeyEntry.getPrivateKey());
            return signature;
        }
        gd5.h.b("Soter.SoterCoreBeforeTreble", "soter: entry not exists", new Object[0]);
        return null;
    }
}
