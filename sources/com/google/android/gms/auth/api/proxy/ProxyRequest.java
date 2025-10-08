package com.google.android.gms.auth.api.proxy;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Patterns;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public class ProxyRequest extends AbstractSafeParcelable {
    public static final int VERSION_CODE = 2;
    public final byte[] body;
    public final int httpMethod;
    public final long timeoutMillis;
    public final String url;
    private final int versionCode;
    private Bundle zzdw;
    public static final Parcelable.Creator<ProxyRequest> CREATOR = new zzd();
    public static final int HTTP_METHOD_GET = 0;
    public static final int HTTP_METHOD_POST = 1;
    public static final int HTTP_METHOD_PUT = 2;
    public static final int HTTP_METHOD_DELETE = 3;
    public static final int HTTP_METHOD_HEAD = 4;
    public static final int HTTP_METHOD_OPTIONS = 5;
    public static final int HTTP_METHOD_TRACE = 6;
    public static final int HTTP_METHOD_PATCH = 7;
    public static final int LAST_CODE = 7;

    public static class Builder {
        private String zzdx;
        private int zzdy = ProxyRequest.HTTP_METHOD_GET;
        private long zzdz = 3000;
        private byte[] zzea = null;
        private Bundle zzeb = new Bundle();

        public Builder(String str) {
            Preconditions.checkNotEmpty(str);
            if (Patterns.WEB_URL.matcher(str).matches()) {
                this.zzdx = str;
                return;
            }
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 51);
            sb6.append("The supplied url [ ");
            sb6.append(str);
            sb6.append("] is not match Patterns.WEB_URL!");
            throw new IllegalArgumentException(sb6.toString());
        }

        public ProxyRequest build() {
            if (this.zzea == null) {
                this.zzea = new byte[0];
            }
            return new ProxyRequest(2, this.zzdx, this.zzdy, this.zzdz, this.zzea, this.zzeb);
        }

        public Builder putHeader(String str, String str2) {
            Preconditions.checkNotEmpty(str, "Header name cannot be null or empty!");
            Bundle bundle = this.zzeb;
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString(str, str2);
            return this;
        }

        public Builder setBody(byte[] bArr) {
            this.zzea = bArr;
            return this;
        }

        public Builder setHttpMethod(int i16) {
            Preconditions.checkArgument(i16 >= 0 && i16 <= ProxyRequest.LAST_CODE, "Unrecognized http method code.");
            this.zzdy = i16;
            return this;
        }

        public Builder setTimeoutMillis(long j16) {
            Preconditions.checkArgument(j16 >= 0, "The specified timeout must be non-negative.");
            this.zzdz = j16;
            return this;
        }
    }

    public ProxyRequest(int i16, String str, int i17, long j16, byte[] bArr, Bundle bundle) {
        this.versionCode = i16;
        this.url = str;
        this.httpMethod = i17;
        this.timeoutMillis = j16;
        this.body = bArr;
        this.zzdw = bundle;
    }

    public Map<String, String> getHeaderMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.zzdw.size());
        for (String str : this.zzdw.keySet()) {
            linkedHashMap.put(str, this.zzdw.getString(str));
        }
        return Collections.unmodifiableMap(linkedHashMap);
    }

    public String toString() {
        String str = this.url;
        int i16 = this.httpMethod;
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 42);
        sb6.append("ProxyRequest[ url: ");
        sb6.append(str);
        sb6.append(", method: ");
        sb6.append(i16);
        sb6.append(" ]");
        return sb6.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, this.url, false);
        SafeParcelWriter.writeInt(parcel, 2, this.httpMethod);
        SafeParcelWriter.writeLong(parcel, 3, this.timeoutMillis);
        SafeParcelWriter.writeByteArray(parcel, 4, this.body, false);
        SafeParcelWriter.writeBundle(parcel, 5, this.zzdw, false);
        SafeParcelWriter.writeInt(parcel, 1000, this.versionCode);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
