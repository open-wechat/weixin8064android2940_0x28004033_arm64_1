package com.tencent.kinda.framework.app;

import android.content.ContentValues;
import android.database.Cursor;
import gl.y6;
import ht4.e0;

/* loaded from: classes4.dex */
public class KindaConfigCacheItem extends y6 {
    private static final String TAG = "MicroMsg.KindaConfigCacheItem";
    public static final int TYPE_BOOLEAN = 4;
    public static final int TYPE_BYTE = 7;
    public static final int TYPE_DOUBLE = 6;
    public static final int TYPE_FLOAT = 5;
    public static final int TYPE_INT = 1;
    public static final int TYPE_LONG = 2;
    public static final int TYPE_STRING = 3;
    public static e0 info = y6.initAutoDBInfo(y6.class);

    @Override // gl.y6, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // gl.y6, ht4.f0
    public ContentValues convertTo() {
        return super.convertTo();
    }

    @Override // gl.y6, ht4.f0
    public e0 getDBInfo() {
        return info;
    }
}
