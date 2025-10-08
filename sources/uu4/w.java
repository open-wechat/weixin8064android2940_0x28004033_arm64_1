package uu4;

import android.database.Cursor;
import gl.r5;

/* loaded from: classes4.dex */
public class w extends r5 {

    /* renamed from: p, reason: collision with root package name */
    public static final ht4.e0 f376155p = r5.initAutoDBInfo(w.class);

    public w(String str, byte[] bArr) {
        this.field_reqType = str;
        this.field_cache = bArr;
    }

    @Override // gl.r5, ht4.f0
    public ht4.e0 getDBInfo() {
        return f376155p;
    }

    public w(Cursor cursor) {
        if (cursor == null) {
            return;
        }
        convertFrom(cursor);
    }
}
