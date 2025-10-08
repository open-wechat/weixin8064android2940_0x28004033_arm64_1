package com.tencent.mm.modelavatar;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes7.dex */
public class q0 {

    /* renamed from: i, reason: collision with root package name */
    public int f66418i = -1;

    /* renamed from: a, reason: collision with root package name */
    public String f66410a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f66411b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f66412c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f66413d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f66414e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f66415f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f66416g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f66417h = 0;

    public void a(Cursor cursor) {
        this.f66410a = cursor.getString(0);
        this.f66411b = cursor.getInt(1);
        this.f66412c = cursor.getInt(2);
        this.f66414e = cursor.getString(3);
        this.f66413d = cursor.getString(4);
        this.f66415f = cursor.getInt(5);
        this.f66416g = cursor.getInt(6);
        this.f66417h = cursor.getInt(7);
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.f66418i & 1) != 0) {
            contentValues.put(d4.COL_USERNAME, e());
        }
        if ((this.f66418i & 2) != 0) {
            contentValues.put("imgflag", Integer.valueOf(this.f66411b));
        }
        if ((this.f66418i & 4) != 0) {
            contentValues.put("lastupdatetime", Integer.valueOf(this.f66412c));
        }
        if ((this.f66418i & 8) != 0) {
            contentValues.put("reserved1", c());
        }
        if ((this.f66418i & 16) != 0) {
            contentValues.put("reserved2", d());
        }
        if ((this.f66418i & 32) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f66415f));
        }
        if ((this.f66418i & 64) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f66416g));
        }
        if ((this.f66418i & 128) != 0) {
            contentValues.put("updateflag", Integer.valueOf(this.f66417h));
        }
        return contentValues;
    }

    public String c() {
        String str = this.f66414e;
        return str == null ? "" : str;
    }

    public String d() {
        String str = this.f66413d;
        return str == null ? "" : str;
    }

    public String e() {
        String str = this.f66410a;
        return str == null ? "" : str;
    }

    public void f() {
        this.f66416g = (int) (x8.i1() / 60);
        this.f66418i |= 64;
    }
}
