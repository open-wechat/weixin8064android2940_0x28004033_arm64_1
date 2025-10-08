package com.tencent.mm.plugin.appbrand.appusage;

import android.content.ContentValues;

/* loaded from: classes8.dex */
public final class c3 extends gl.z {
    public static final ht4.e0 B = gl.z.initAutoDBInfo(gl.z.class);

    @Override // gl.z, ht4.f0
    public ContentValues convertTo() {
        this.systemRowid = 0L;
        ContentValues contentValuesConvertTo = super.convertTo();
        int iT0 = f3.t0(this.field_brandId, this.field_versionType, this.field_scene);
        this.field_recordId = iT0;
        contentValuesConvertTo.put("recordId", Integer.valueOf(iT0));
        return contentValuesConvertTo;
    }

    @Override // gl.z, ht4.f0
    public ht4.e0 getDBInfo() {
        return B;
    }
}
