package com.tencent.soter.core.biometric;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import com.tencent.soter.core.biometric.FaceidManagerProxy;
import com.tencent.soter.core.biometric.FingerprintManagerProxy;
import dd5.a;
import gd5.h;
import gd5.i;
import java.security.Signature;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* loaded from: classes15.dex */
public class BiometricManagerCompat {
    static final Map<Integer, IBiometricManager> IMPL_PROVIDER = new HashMap();
    private static final String TAG = "Soter.BiometricManagerCompat";
    private Integer mBiometricType;
    private Context mContext;

    public static abstract class AuthenticationCallback {
        public void onAuthenticationCancelled() {
        }

        public void onAuthenticationError(int i16, CharSequence charSequence) {
        }

        public void onAuthenticationFailed() {
        }

        public void onAuthenticationHelp(int i16, CharSequence charSequence) {
        }

        public void onAuthenticationSucceeded(AuthenticationResult authenticationResult) {
        }
    }

    public static final class AuthenticationResult {
        private CryptoObject mCryptoObject;

        public AuthenticationResult(CryptoObject cryptoObject) {
            this.mCryptoObject = cryptoObject;
        }

        public CryptoObject getCryptoObject() {
            return this.mCryptoObject;
        }
    }

    public static class FaceidManagerImpl implements IBiometricManager {
        private static final String TAG = "Soter.BiometricManagerCompat.Faceid";

        /* renamed from: com.tencent.soter.core.biometric.BiometricManagerCompat$FaceidManagerImpl$1 */
        public class AnonymousClass1 extends FaceidManagerProxy.AuthenticationCallback {
            private boolean mMarkPermanentlyCallbacked = false;
            final /* synthetic */ Context val$context;

            public AnonymousClass1(Context context) {
                context = context;
            }

            @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
            public void onAuthenticationError(int i16, CharSequence charSequence) {
                h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] entered.", Integer.valueOf(i16), charSequence);
                if (this.mMarkPermanentlyCallbacked) {
                    h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] returned cause permanently callback.", Integer.valueOf(i16), charSequence);
                    return;
                }
                this.mMarkPermanentlyCallbacked = true;
                if (i16 == 5) {
                    h.c(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned cause FACE_ERROR_CANCELED got.", Integer.valueOf(i16), charSequence);
                    authenticationCallback.onAuthenticationCancelled();
                } else {
                    if (i16 != 7) {
                        h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned.", Integer.valueOf(i16), charSequence);
                        authenticationCallback.onAuthenticationError(i16, charSequence);
                        return;
                    }
                    h.c(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned cause FACE_ERROR_LOCKOUT got.", Integer.valueOf(i16), charSequence);
                    if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.freeze(context);
                    }
                    authenticationCallback.onAuthenticationError(10308, "Too many failed times");
                }
            }

            @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
            public void onAuthenticationFailed() {
                h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationFailed", new Object[0]);
                if (this.mMarkPermanentlyCallbacked) {
                    return;
                }
                this.mMarkPermanentlyCallbacked = true;
                if (!FaceidManagerImpl.shouldInformTooManyTrial(this, context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                    SoterBiometricAntiBruteForceStrategy.addFailTime(context);
                    if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                        h.f(FaceidManagerImpl.TAG, "soter: too many fail trials", new Object[0]);
                        SoterBiometricAntiBruteForceStrategy.freeze(context);
                        FaceidManagerImpl.informTooManyTrial(this);
                        return;
                    }
                }
                authenticationCallback.onAuthenticationFailed();
            }

            @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
            public void onAuthenticationHelp(int i16, CharSequence charSequence) {
                h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationHelp helpMsgId[%d], helpString[%s]", Integer.valueOf(i16), charSequence);
                System.currentTimeMillis();
                if (this.mMarkPermanentlyCallbacked || FaceidManagerImpl.shouldInformTooManyTrial(this, context)) {
                    return;
                }
                authenticationCallback.onAuthenticationHelp(i16, charSequence);
            }

            @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
            public void onAuthenticationSucceeded(FaceidManagerProxy.AuthenticationResult authenticationResult) {
                h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationSucceeded", new Object[0]);
                if (this.mMarkPermanentlyCallbacked) {
                    return;
                }
                this.mMarkPermanentlyCallbacked = true;
                if (FaceidManagerImpl.shouldInformTooManyTrial(this, context)) {
                    return;
                }
                if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                    SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                }
                authenticationCallback.onAuthenticationSucceeded(new AuthenticationResult(FaceidManagerImpl.unwrapCryptoObject(authenticationResult.getCryptoObject())));
            }
        }

        public static void informTooManyTrial(FaceidManagerProxy.AuthenticationCallback authenticationCallback) {
            h.f(TAG, "soter: too many fail callback. inform it.", new Object[0]);
            authenticationCallback.onAuthenticationError(10308, "Too many failed times");
        }

        public static boolean shouldInformTooManyTrial(FaceidManagerProxy.AuthenticationCallback authenticationCallback, Context context) {
            if (SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                h.e(TAG, "soter: using system anti brute force strategy", new Object[0]);
                return false;
            }
            if (SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context)) {
                if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                    h.e(TAG, "soter: unfreeze former frozen status", new Object[0]);
                    SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                }
                return false;
            }
            if (SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                h.e(TAG, "soter: failure time available", new Object[0]);
                return false;
            }
            informTooManyTrial(authenticationCallback);
            return true;
        }

        public static CryptoObject unwrapCryptoObject(FaceidManagerProxy.CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new CryptoObject(cryptoObject.getMac());
            }
            return null;
        }

        private static FaceidManagerProxy.AuthenticationCallback wrapCallback(Context context, AuthenticationCallback authenticationCallback) {
            return new FaceidManagerProxy.AuthenticationCallback() { // from class: com.tencent.soter.core.biometric.BiometricManagerCompat.FaceidManagerImpl.1
                private boolean mMarkPermanentlyCallbacked = false;
                final /* synthetic */ Context val$context;

                public AnonymousClass1(Context context2) {
                    context = context2;
                }

                @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
                public void onAuthenticationError(int i16, CharSequence charSequence) {
                    h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] entered.", Integer.valueOf(i16), charSequence);
                    if (this.mMarkPermanentlyCallbacked) {
                        h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] returned cause permanently callback.", Integer.valueOf(i16), charSequence);
                        return;
                    }
                    this.mMarkPermanentlyCallbacked = true;
                    if (i16 == 5) {
                        h.c(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned cause FACE_ERROR_CANCELED got.", Integer.valueOf(i16), charSequence);
                        authenticationCallback.onAuthenticationCancelled();
                    } else {
                        if (i16 != 7) {
                            h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned.", Integer.valueOf(i16), charSequence);
                            authenticationCallback.onAuthenticationError(i16, charSequence);
                            return;
                        }
                        h.c(FaceidManagerImpl.TAG, "soter: basic onAuthenticationError code[%d], msg[%s] callbacked and returned cause FACE_ERROR_LOCKOUT got.", Integer.valueOf(i16), charSequence);
                        if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                            SoterBiometricAntiBruteForceStrategy.freeze(context);
                        }
                        authenticationCallback.onAuthenticationError(10308, "Too many failed times");
                    }
                }

                @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
                public void onAuthenticationFailed() {
                    h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationFailed", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked) {
                        return;
                    }
                    this.mMarkPermanentlyCallbacked = true;
                    if (!FaceidManagerImpl.shouldInformTooManyTrial(this, context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.addFailTime(context);
                        if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                            h.f(FaceidManagerImpl.TAG, "soter: too many fail trials", new Object[0]);
                            SoterBiometricAntiBruteForceStrategy.freeze(context);
                            FaceidManagerImpl.informTooManyTrial(this);
                            return;
                        }
                    }
                    authenticationCallback.onAuthenticationFailed();
                }

                @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
                public void onAuthenticationHelp(int i16, CharSequence charSequence) {
                    h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationHelp helpMsgId[%d], helpString[%s]", Integer.valueOf(i16), charSequence);
                    System.currentTimeMillis();
                    if (this.mMarkPermanentlyCallbacked || FaceidManagerImpl.shouldInformTooManyTrial(this, context)) {
                        return;
                    }
                    authenticationCallback.onAuthenticationHelp(i16, charSequence);
                }

                @Override // com.tencent.soter.core.biometric.FaceidManagerProxy.AuthenticationCallback
                public void onAuthenticationSucceeded(FaceidManagerProxy.AuthenticationResult authenticationResult) {
                    h.a(FaceidManagerImpl.TAG, "soter: basic onAuthenticationSucceeded", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked) {
                        return;
                    }
                    this.mMarkPermanentlyCallbacked = true;
                    if (FaceidManagerImpl.shouldInformTooManyTrial(this, context)) {
                        return;
                    }
                    if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                    }
                    authenticationCallback.onAuthenticationSucceeded(new AuthenticationResult(FaceidManagerImpl.unwrapCryptoObject(authenticationResult.getCryptoObject())));
                }
            };
        }

        private static FaceidManagerProxy.CryptoObject wrapCryptoObject(CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new FaceidManagerProxy.CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new FaceidManagerProxy.CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new FaceidManagerProxy.CryptoObject(cryptoObject.getMac());
            }
            return null;
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public void authenticate(Context context, CryptoObject cryptoObject, int i16, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler, Bundle bundle) {
            FaceidManagerProxy.authenticate(context, wrapCryptoObject(cryptoObject), i16, cancellationSignal, wrapCallback(context, authenticationCallback), handler);
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public String getBiometricName(Context context) {
            return FaceidManagerProxy.getBiometricName(context);
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean hasEnrolledBiometric(Context context) {
            return FaceidManagerProxy.hasEnrolledFaceids(context);
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean isHardwareDetected(Context context) {
            return FaceidManagerProxy.isHardwareDetected(context);
        }
    }

    public static class FingerprintManagerImpl implements IBiometricManager {
        private static final String TAG = "Soter.BiometricManagerCompat.Fingerprint";

        /* renamed from: com.tencent.soter.core.biometric.BiometricManagerCompat$FingerprintManagerImpl$1 */
        public class AnonymousClass1 extends FingerprintManagerProxy.AuthenticationCallback {
            private boolean mMarkPermanentlyCallbacked = false;
            final /* synthetic */ Context val$context;

            public AnonymousClass1(Context context) {
                context = context;
            }

            @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
            public void onAuthenticationError(int i16, CharSequence charSequence) {
                h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationError", new Object[0]);
                if (this.mMarkPermanentlyCallbacked) {
                    return;
                }
                this.mMarkPermanentlyCallbacked = true;
                if (i16 == 5 || i16 == 10) {
                    h.c(FingerprintManagerImpl.TAG, "soter: user cancelled fingerprint authen", new Object[0]);
                    authenticationCallback.onAuthenticationCancelled();
                    return;
                }
                if (i16 != 7 && i16 != 9) {
                    authenticationCallback.onAuthenticationError(i16, charSequence);
                    return;
                }
                h.c(FingerprintManagerImpl.TAG, "soter: system call too many trial.", new Object[0]);
                if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                    SoterBiometricAntiBruteForceStrategy.freeze(context);
                }
                this.mMarkPermanentlyCallbacked = false;
                if (i16 == 7) {
                    onAuthenticationError(10308, "Too many failed times");
                } else {
                    onAuthenticationError(10309, "Too many failed times");
                }
            }

            @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
            public void onAuthenticationFailed() {
                h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationFailed", new Object[0]);
                if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                    return;
                }
                if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                    SoterBiometricAntiBruteForceStrategy.addFailTime(context);
                    if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                        h.f(FingerprintManagerImpl.TAG, "soter: too many fail trials", new Object[0]);
                        SoterBiometricAntiBruteForceStrategy.freeze(context);
                        FingerprintManagerImpl.informTooManyTrial(this);
                        return;
                    }
                }
                authenticationCallback.onAuthenticationFailed();
            }

            @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
            public void onAuthenticationHelp(int i16, CharSequence charSequence) {
                h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationHelp", new Object[0]);
                if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                    return;
                }
                authenticationCallback.onAuthenticationHelp(i16, charSequence);
            }

            @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
            public void onAuthenticationSucceeded(FingerprintManagerProxy.AuthenticationResultInternal authenticationResultInternal) {
                h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationSucceeded", new Object[0]);
                if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                    return;
                }
                if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                    SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                }
                this.mMarkPermanentlyCallbacked = true;
                authenticationCallback.onAuthenticationSucceeded(new AuthenticationResult(FingerprintManagerImpl.unwrapCryptoObject(authenticationResultInternal.getCryptoObject())));
            }
        }

        public static void informTooManyTrial(FingerprintManagerProxy.AuthenticationCallback authenticationCallback) {
            h.f(TAG, "soter: too many fail fingerprint callback. inform it.", new Object[0]);
            authenticationCallback.onAuthenticationError(10308, "Too many failed times");
        }

        public static boolean shouldInformTooManyTrial(FingerprintManagerProxy.AuthenticationCallback authenticationCallback, Context context) {
            if (SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                h.e(TAG, "soter: using system anti brute force strategy", new Object[0]);
                return false;
            }
            if (SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context)) {
                if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                    h.e(TAG, "soter: unfreeze former frozen status", new Object[0]);
                    SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                }
                return false;
            }
            if (SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                h.e(TAG, "soter: failure time available", new Object[0]);
                return false;
            }
            informTooManyTrial(authenticationCallback);
            return true;
        }

        public static CryptoObject unwrapCryptoObject(FingerprintManagerProxy.CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new CryptoObject(cryptoObject.getMac());
            }
            return null;
        }

        private static FingerprintManagerProxy.AuthenticationCallback wrapCallback(Context context, AuthenticationCallback authenticationCallback) {
            return new FingerprintManagerProxy.AuthenticationCallback() { // from class: com.tencent.soter.core.biometric.BiometricManagerCompat.FingerprintManagerImpl.1
                private boolean mMarkPermanentlyCallbacked = false;
                final /* synthetic */ Context val$context;

                public AnonymousClass1(Context context2) {
                    context = context2;
                }

                @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
                public void onAuthenticationError(int i16, CharSequence charSequence) {
                    h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationError", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked) {
                        return;
                    }
                    this.mMarkPermanentlyCallbacked = true;
                    if (i16 == 5 || i16 == 10) {
                        h.c(FingerprintManagerImpl.TAG, "soter: user cancelled fingerprint authen", new Object[0]);
                        authenticationCallback.onAuthenticationCancelled();
                        return;
                    }
                    if (i16 != 7 && i16 != 9) {
                        authenticationCallback.onAuthenticationError(i16, charSequence);
                        return;
                    }
                    h.c(FingerprintManagerImpl.TAG, "soter: system call too many trial.", new Object[0]);
                    if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(context) && !SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.freeze(context);
                    }
                    this.mMarkPermanentlyCallbacked = false;
                    if (i16 == 7) {
                        onAuthenticationError(10308, "Too many failed times");
                    } else {
                        onAuthenticationError(10309, "Too many failed times");
                    }
                }

                @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
                public void onAuthenticationFailed() {
                    h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationFailed", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                        return;
                    }
                    if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.addFailTime(context);
                        if (!SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(context)) {
                            h.f(FingerprintManagerImpl.TAG, "soter: too many fail trials", new Object[0]);
                            SoterBiometricAntiBruteForceStrategy.freeze(context);
                            FingerprintManagerImpl.informTooManyTrial(this);
                            return;
                        }
                    }
                    authenticationCallback.onAuthenticationFailed();
                }

                @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
                public void onAuthenticationHelp(int i16, CharSequence charSequence) {
                    h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationHelp", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                        return;
                    }
                    authenticationCallback.onAuthenticationHelp(i16, charSequence);
                }

                @Override // com.tencent.soter.core.biometric.FingerprintManagerProxy.AuthenticationCallback
                public void onAuthenticationSucceeded(FingerprintManagerProxy.AuthenticationResultInternal authenticationResultInternal) {
                    h.a(FingerprintManagerImpl.TAG, "soter: basic onAuthenticationSucceeded", new Object[0]);
                    if (this.mMarkPermanentlyCallbacked || FingerprintManagerImpl.shouldInformTooManyTrial(this, context)) {
                        return;
                    }
                    if (!SoterBiometricAntiBruteForceStrategy.isSystemHasAntiBruteForce()) {
                        SoterBiometricAntiBruteForceStrategy.unFreeze(context);
                    }
                    this.mMarkPermanentlyCallbacked = true;
                    authenticationCallback.onAuthenticationSucceeded(new AuthenticationResult(FingerprintManagerImpl.unwrapCryptoObject(authenticationResultInternal.getCryptoObject())));
                }
            };
        }

        private static FingerprintManagerProxy.CryptoObject wrapCryptoObject(CryptoObject cryptoObject) {
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new FingerprintManagerProxy.CryptoObject(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new FingerprintManagerProxy.CryptoObject(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new FingerprintManagerProxy.CryptoObject(cryptoObject.getMac());
            }
            return null;
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public void authenticate(Context context, CryptoObject cryptoObject, int i16, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler, Bundle bundle) {
            FingerprintManagerProxy.authenticate(context, wrapCryptoObject(cryptoObject), i16, cancellationSignal, wrapCallback(context, authenticationCallback), handler, bundle);
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public String getBiometricName(Context context) {
            return FingerprintManagerProxy.FINGERPRINT_SERVICE;
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean hasEnrolledBiometric(Context context) {
            return FingerprintManagerProxy.hasEnrolledFingerprints(context);
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean isHardwareDetected(Context context) {
            return FingerprintManagerProxy.isHardwareDetected(context);
        }
    }

    public interface IBiometricManager {
        void authenticate(Context context, CryptoObject cryptoObject, int i16, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler, Bundle bundle);

        String getBiometricName(Context context);

        boolean hasEnrolledBiometric(Context context);

        boolean isHardwareDetected(Context context);
    }

    public static class LegacyFingerprintManagerImpl implements IBiometricManager {
        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public void authenticate(Context context, CryptoObject cryptoObject, int i16, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler, Bundle bundle) {
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public String getBiometricName(Context context) {
            return null;
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean hasEnrolledBiometric(Context context) {
            return false;
        }

        @Override // com.tencent.soter.core.biometric.BiometricManagerCompat.IBiometricManager
        public boolean isHardwareDetected(Context context) {
            i.a(200, "LegacyFingerprintManagerImpl.isHardwareDetected return false");
            return false;
        }
    }

    private BiometricManagerCompat(Context context, Integer num) {
        this.mContext = context;
        this.mBiometricType = num;
        initImpl();
    }

    public static BiometricManagerCompat from(Context context, Integer num) {
        return new BiometricManagerCompat(context, num);
    }

    private void initImpl() {
        IBiometricManager legacyFingerprintManagerImpl;
        if (a.l()) {
            h.c(TAG, "soter: set IMPL to FingerprintManagerImpl", new Object[0]);
            legacyFingerprintManagerImpl = new FingerprintManagerImpl();
        } else {
            h.c(TAG, "soter: set IMPL to LegacyFingerprintManagerImpl", new Object[0]);
            legacyFingerprintManagerImpl = new LegacyFingerprintManagerImpl();
        }
        Map<Integer, IBiometricManager> map = IMPL_PROVIDER;
        map.put(1, legacyFingerprintManagerImpl);
        if (a.l() && isNativeSupportFaceid()) {
            map.put(2, new FaceidManagerImpl());
        }
    }

    public static boolean isNativeSupportFaceid() throws ClassNotFoundException {
        try {
            Class.forName(FaceidManagerProxy.FACEMANAGER_FACTORY_CLASS_NAME);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public void authenticate(CryptoObject cryptoObject, int i16, CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback, Handler handler, Bundle bundle) {
        IBiometricManager iBiometricManager = IMPL_PROVIDER.get(this.mBiometricType);
        if (iBiometricManager == null) {
            h.c(TAG, "soter: Biometric provider not initialized type[" + this.mBiometricType + "]", new Object[0]);
            authenticationCallback.onAuthenticationCancelled();
        }
        iBiometricManager.authenticate(this.mContext, cryptoObject, i16, cancellationSignal, authenticationCallback, handler, bundle);
    }

    public String getBiometricName() {
        IBiometricManager iBiometricManager = IMPL_PROVIDER.get(this.mBiometricType);
        if (iBiometricManager != null) {
            return iBiometricManager.getBiometricName(this.mContext);
        }
        h.c(TAG, "soter: Biometric provider not initialized type[" + this.mBiometricType + "]", new Object[0]);
        return null;
    }

    public boolean hasEnrolledBiometric() {
        IBiometricManager iBiometricManager = IMPL_PROVIDER.get(this.mBiometricType);
        if (iBiometricManager != null) {
            return iBiometricManager.hasEnrolledBiometric(this.mContext);
        }
        h.c(TAG, "soter: Biometric provider not initialized type[" + this.mBiometricType + "]", new Object[0]);
        return false;
    }

    public boolean isCurrentFailTimeAvailable() {
        return SoterBiometricAntiBruteForceStrategy.isCurrentFailTimeAvailable(this.mContext);
    }

    public boolean isCurrentTweenTimeAvailable(Context context) {
        return SoterBiometricAntiBruteForceStrategy.isCurrentTweenTimeAvailable(this.mContext);
    }

    public boolean isHardwareDetected() {
        IBiometricManager iBiometricManager = IMPL_PROVIDER.get(this.mBiometricType);
        if (iBiometricManager != null) {
            return iBiometricManager.isHardwareDetected(this.mContext);
        }
        h.c(TAG, "soter: Biometric provider not initialized type[" + this.mBiometricType + "]", new Object[0]);
        return false;
    }

    public static class CryptoObject {
        private final Cipher mCipher;
        private final Mac mMac;
        private final Signature mSignature;

        public CryptoObject(Signature signature) {
            this.mSignature = signature;
            this.mCipher = null;
            this.mMac = null;
        }

        public Cipher getCipher() {
            return this.mCipher;
        }

        public Mac getMac() {
            return this.mMac;
        }

        public Signature getSignature() {
            return this.mSignature;
        }

        public CryptoObject(Cipher cipher) {
            this.mCipher = cipher;
            this.mSignature = null;
            this.mMac = null;
        }

        public CryptoObject(Mac mac) {
            this.mMac = mac;
            this.mCipher = null;
            this.mSignature = null;
        }
    }
}
