package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes11.dex */
public final class SignInOptions implements Api.ApiOptions.Optional {
    public static final SignInOptions DEFAULT = new Builder().build();
    private final boolean zzadb;
    private final boolean zzadc;
    private final Long zzadd;
    private final Long zzade;
    private final boolean zzt;
    private final boolean zzv;
    private final String zzw;
    private final String zzx;

    public static final class Builder {
        private boolean zzadf;
        private boolean zzadg;
        private String zzadh;
        private boolean zzadi;
        private String zzadj;
        private boolean zzadk;
        private Long zzadl;
        private Long zzadm;

        private final String zza(String str) {
            Preconditions.checkNotNull(str);
            String str2 = this.zzadh;
            Preconditions.checkArgument(str2 == null || str2.equals(str), "two different server client ids provided");
            return str;
        }

        public final SignInOptions build() {
            return new SignInOptions(this.zzadf, this.zzadg, this.zzadh, this.zzadi, this.zzadj, this.zzadk, this.zzadl, this.zzadm);
        }

        public final Builder requestIdToken(String str) {
            this.zzadg = true;
            this.zzadh = zza(str);
            return this;
        }

        public final Builder requestServerAuthCode(String str, boolean z16) {
            this.zzadi = z16;
            this.zzadf = true;
            this.zzadh = zza(str);
            return this;
        }

        public final Builder setAuthApiSignInModuleVersion(long j16) {
            this.zzadl = Long.valueOf(j16);
            return this;
        }

        public final Builder setHostedDomain(String str) {
            this.zzadj = str;
            return this;
        }

        public final Builder setRealClientLibraryVersion(long j16) {
            this.zzadm = Long.valueOf(j16);
            return this;
        }

        public final Builder setWaitForAccessTokenRefresh(boolean z16) {
            this.zzadk = z16;
            return this;
        }
    }

    private SignInOptions(boolean z16, boolean z17, String str, boolean z18, String str2, boolean z19, Long l16, Long l17) {
        this.zzadb = z16;
        this.zzt = z17;
        this.zzw = str;
        this.zzv = z18;
        this.zzadc = z19;
        this.zzx = str2;
        this.zzadd = l16;
        this.zzade = l17;
    }

    public final Long getAuthApiSignInModuleVersion() {
        return this.zzadd;
    }

    public final String getHostedDomain() {
        return this.zzx;
    }

    public final Long getRealClientLibraryVersion() {
        return this.zzade;
    }

    public final String getServerClientId() {
        return this.zzw;
    }

    public final boolean isForceCodeForRefreshToken() {
        return this.zzv;
    }

    public final boolean isIdTokenRequested() {
        return this.zzt;
    }

    public final boolean isOfflineAccessRequested() {
        return this.zzadb;
    }

    public final boolean waitForAccessTokenRefresh() {
        return this.zzadc;
    }
}
