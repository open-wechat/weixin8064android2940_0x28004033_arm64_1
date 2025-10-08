package com.google.android.gms.auth.api.credentials;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes11.dex */
public final class CredentialPickerConfig extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CredentialPickerConfig> CREATOR = new zzf();
    private final boolean mShowCancelButton;
    private final boolean zzcq;

    @Deprecated
    private final boolean zzcr;
    private final int zzcs;
    private final int zzy;

    public static class Builder {
        private boolean zzcq = false;
        private boolean mShowCancelButton = true;
        private int zzct = 1;

        public CredentialPickerConfig build() {
            return new CredentialPickerConfig(this);
        }

        @Deprecated
        public Builder setForNewAccount(boolean z16) {
            this.zzct = z16 ? 3 : 1;
            return this;
        }

        public Builder setPrompt(int i16) {
            this.zzct = i16;
            return this;
        }

        public Builder setShowAddAccountButton(boolean z16) {
            this.zzcq = z16;
            return this;
        }

        public Builder setShowCancelButton(boolean z16) {
            this.mShowCancelButton = z16;
            return this;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Prompt {
        public static final int CONTINUE = 1;
        public static final int SIGN_IN = 2;
        public static final int SIGN_UP = 3;
    }

    public CredentialPickerConfig(int i16, boolean z16, boolean z17, boolean z18, int i17) {
        this.zzy = i16;
        this.zzcq = z16;
        this.mShowCancelButton = z17;
        if (i16 < 2) {
            this.zzcr = z18;
            this.zzcs = z18 ? 3 : 1;
        } else {
            this.zzcr = i17 == 3;
            this.zzcs = i17;
        }
    }

    @Deprecated
    public final boolean isForNewAccount() {
        return this.zzcs == 3;
    }

    public final boolean shouldShowAddAccountButton() {
        return this.zzcq;
    }

    public final boolean shouldShowCancelButton() {
        return this.mShowCancelButton;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeBoolean(parcel, 1, shouldShowAddAccountButton());
        SafeParcelWriter.writeBoolean(parcel, 2, shouldShowCancelButton());
        SafeParcelWriter.writeBoolean(parcel, 3, isForNewAccount());
        SafeParcelWriter.writeInt(parcel, 4, this.zzcs);
        SafeParcelWriter.writeInt(parcel, 1000, this.zzy);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    private CredentialPickerConfig(Builder builder) {
        this(2, builder.zzcq, builder.mShowCancelButton, false, builder.zzct);
    }
}
