package com.google.android.gms.common.api;

import com.google.android.gms.common.internal.Preconditions;
import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes11.dex */
public class BooleanResult implements Result {
    private final Status mStatus;
    private final boolean zzck;

    public BooleanResult(Status status, boolean z16) {
        this.mStatus = (Status) Preconditions.checkNotNull(status, "Status must not be null");
        this.zzck = z16;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BooleanResult)) {
            return false;
        }
        BooleanResult booleanResult = (BooleanResult) obj;
        return this.mStatus.equals(booleanResult.mStatus) && this.zzck == booleanResult.zzck;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status getStatus() {
        return this.mStatus;
    }

    public boolean getValue() {
        return this.zzck;
    }

    public final int hashCode() {
        return ((this.mStatus.hashCode() + u5.CTRL_INDEX) * 31) + (this.zzck ? 1 : 0);
    }
}
