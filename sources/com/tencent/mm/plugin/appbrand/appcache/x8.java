package com.tencent.mm.plugin.appbrand.appcache;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Array;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class x8 extends s implements gc1.d {
    public static final String[] I = {String.format(Locale.ENGLISH, "CREATE INDEX IF NOT EXISTS %sPkgPathIndex ON %s(%s)", "AppBrandWxaPkgManifestRecordWithDesc", "AppBrandWxaPkgManifestRecordWithDesc", "pkgPath")};

    /* renamed from: J, reason: collision with root package name */
    public static final String[] f71659J;
    public static final ht4.e0 K;
    public String field_versionDesc;

    static {
        Object objNewInstance;
        String[] strArr = {"appId", "debugType", "versionDesc"};
        f71659J = strArr;
        ht4.e0 e0VarInitAutoDBInfo = gl.j0.initAutoDBInfo(x8.class);
        K = e0VarInitAutoDBInfo;
        String[] strArr2 = e0VarInitAutoDBInfo.f264827c;
        Class<?> cls = strArr2 != null ? strArr2.getClass() : "versionDesc".getClass();
        if (strArr2 != null) {
            int length = Array.getLength(strArr2);
            objNewInstance = Array.newInstance(strArr2.getClass().getComponentType(), length + 1);
            System.arraycopy(strArr2, 0, objNewInstance, 0, length);
        } else {
            objNewInstance = Array.newInstance(cls, 1);
        }
        Object[] objArr = (Object[]) objNewInstance;
        objArr[objArr.length - 1] = "versionDesc";
        e0VarInitAutoDBInfo.f264827c = (String[]) objArr;
        e0VarInitAutoDBInfo.f264828d.put("versionDesc", "TEXT");
        e0VarInitAutoDBInfo.f264829e += ", versionDesc TEXT ";
        e0VarInitAutoDBInfo.f264829e += gc1.c.a(strArr);
    }

    @Override // gl.j0, ht4.f0
    public void convertFrom(Cursor cursor) {
        super.convertFrom(cursor);
        int columnIndex = cursor.getColumnIndex("versionDesc");
        if (columnIndex >= 0) {
            this.field_versionDesc = cursor.getString(columnIndex);
        }
    }

    @Override // gl.j0, ht4.f0
    public ContentValues convertTo() {
        ContentValues contentValuesConvertTo = super.convertTo();
        contentValuesConvertTo.put("versionDesc", this.field_versionDesc);
        return contentValuesConvertTo;
    }

    @Override // gl.j0, ht4.f0
    public ht4.e0 getDBInfo() {
        return K;
    }

    @Override // gc1.d
    public String[] getKeys() {
        return f71659J;
    }
}
