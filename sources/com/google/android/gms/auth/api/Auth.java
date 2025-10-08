package com.google.android.gms.auth.api;

import android.os.Bundle;
import com.google.android.gms.auth.api.credentials.CredentialsApi;
import com.google.android.gms.auth.api.credentials.PasswordSpecification;
import com.google.android.gms.auth.api.proxy.ProxyApi;
import com.google.android.gms.auth.api.signin.GoogleSignInApi;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.internal.auth.zzao;
import com.google.android.gms.internal.auth.zzax;
import com.google.android.gms.internal.auth.zzbn;

/* loaded from: classes11.dex */
public final class Auth {
    public static final Api<AuthCredentialsOptions> CREDENTIALS_API;
    public static final CredentialsApi CredentialsApi;
    public static final Api<GoogleSignInOptions> GOOGLE_SIGN_IN_API;
    public static final GoogleSignInApi GoogleSignInApi;
    public static final Api<zzh> PROXY_API;
    public static final ProxyApi ProxyApi;
    public static final Api.ClientKey<zzax> zzaj;
    public static final Api.ClientKey<com.google.android.gms.auth.api.signin.internal.zzh> zzak;
    private static final Api.AbstractClientBuilder<zzax, AuthCredentialsOptions> zzal;
    private static final Api.AbstractClientBuilder<com.google.android.gms.auth.api.signin.internal.zzh, GoogleSignInOptions> zzam;

    @Deprecated
    public static class AuthCredentialsOptions implements Api.ApiOptions.Optional {
        private static final AuthCredentialsOptions zzan = new Builder().zzh();
        private final String zzao = null;
        private final PasswordSpecification zzap;
        private final boolean zzaq;

        @Deprecated
        public static class Builder {
            protected PasswordSpecification zzap = PasswordSpecification.zzdg;
            protected Boolean zzar = Boolean.FALSE;

            public Builder forceEnableSaveDialog() {
                this.zzar = Boolean.TRUE;
                return this;
            }

            public AuthCredentialsOptions zzh() {
                return new AuthCredentialsOptions(this);
            }
        }

        public AuthCredentialsOptions(Builder builder) {
            this.zzap = builder.zzap;
            this.zzaq = builder.zzar.booleanValue();
        }

        public final Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putString("consumer_package", null);
            bundle.putParcelable("password_specification", this.zzap);
            bundle.putBoolean("force_save_dialog", this.zzaq);
            return bundle;
        }

        public final PasswordSpecification zzg() {
            return this.zzap;
        }
    }

    static {
        Api.ClientKey<zzax> clientKey = new Api.ClientKey<>();
        zzaj = clientKey;
        Api.ClientKey<com.google.android.gms.auth.api.signin.internal.zzh> clientKey2 = new Api.ClientKey<>();
        zzak = clientKey2;
        zzd zzdVar = new zzd();
        zzal = zzdVar;
        zze zzeVar = new zze();
        zzam = zzeVar;
        PROXY_API = zzf.API;
        CREDENTIALS_API = new Api<>("Auth.CREDENTIALS_API", zzdVar, clientKey);
        GOOGLE_SIGN_IN_API = new Api<>("Auth.GOOGLE_SIGN_IN_API", zzeVar, clientKey2);
        ProxyApi = new zzbn();
        CredentialsApi = new zzao();
        GoogleSignInApi = new com.google.android.gms.auth.api.signin.internal.zzg();
    }

    private Auth() {
    }
}
