package com.tencent.kinda.framework.app;

import android.content.ContentValues;
import android.database.Cursor;
import gl.t6;
import ht4.e0;

/* loaded from: classes4.dex */
public class KindaCacheItem extends t6 {
    private static final String TAG = "MicroMsg.KindaCacheItem";
    public static e0 info = t6.initAutoDBInfo(t6.class);

    @Override // gl.t6, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
    }

    @Override // gl.t6, ht4.f0
    public ContentValues convertTo() {
        return super.convertTo();
    }

    @Override // gl.t6, ht4.f0
    public e0 getDBInfo() {
        return info;
    }
}
