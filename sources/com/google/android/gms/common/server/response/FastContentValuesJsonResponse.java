package com.google.android.gms.common.server.response;

import android.content.ContentValues;

/* loaded from: classes11.dex */
public abstract class FastContentValuesJsonResponse extends FastJsonResponse {
    private final ContentValues zzwj;

    public FastContentValuesJsonResponse() {
        this.zzwj = new ContentValues();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public Object getValueObject(String str) {
        return this.zzwj.get(str);
    }

    public ContentValues getValues() {
        return this.zzwj;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public boolean isPrimitiveFieldSet(String str) {
        return this.zzwj.containsKey(str);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setBoolean(String str, boolean z16) {
        this.zzwj.put(str, Boolean.valueOf(z16));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDecodedBytes(String str, byte[] bArr) {
        this.zzwj.put(str, bArr);
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setDouble(String str, double d16) {
        this.zzwj.put(str, Double.valueOf(d16));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setFloat(String str, float f16) {
        this.zzwj.put(str, Float.valueOf(f16));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setInteger(String str, int i16) {
        this.zzwj.put(str, Integer.valueOf(i16));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setLong(String str, long j16) {
        this.zzwj.put(str, Long.valueOf(j16));
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public void setString(String str, String str2) {
        this.zzwj.put(str, str2);
    }

    public FastContentValuesJsonResponse(ContentValues contentValues) {
        this.zzwj = contentValues;
    }
}
