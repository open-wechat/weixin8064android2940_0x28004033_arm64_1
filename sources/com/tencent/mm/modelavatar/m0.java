package com.tencent.mm.modelavatar;

import android.content.ContentValues;
import gl.d4;

/* loaded from: classes11.dex */
public class m0 {

    /* renamed from: l, reason: collision with root package name */
    public int f66389l = -1;

    /* renamed from: a, reason: collision with root package name */
    public String f66378a = "";

    /* renamed from: b, reason: collision with root package name */
    public int f66379b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f66380c = 0;

    /* renamed from: d, reason: collision with root package name */
    public String f66381d = "";

    /* renamed from: e, reason: collision with root package name */
    public int f66382e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f66383f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f66384g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f66385h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f66386i = "";

    /* renamed from: j, reason: collision with root package name */
    public int f66387j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f66388k = 0;

    public ContentValues a() {
        ContentValues contentValues = new ContentValues();
        if ((this.f66389l & 1) != 0) {
            String str = this.f66378a;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((this.f66389l & 2) != 0) {
            contentValues.put("imgwidth", Integer.valueOf(this.f66379b));
        }
        if ((this.f66389l & 4) != 0) {
            contentValues.put("imgheigth", Integer.valueOf(this.f66380c));
        }
        if ((this.f66389l & 8) != 0) {
            String str2 = this.f66381d;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("imgformat", str2);
        }
        if ((this.f66389l & 16) != 0) {
            contentValues.put("totallen", Integer.valueOf(this.f66382e));
        }
        if ((this.f66389l & 32) != 0) {
            contentValues.put("startpos", Integer.valueOf(this.f66383f));
        }
        if ((this.f66389l & 64) != 0) {
            contentValues.put("headimgtype", Integer.valueOf(this.f66384g));
        }
        if ((this.f66389l & 128) != 0) {
            String str3 = this.f66385h;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("reserved1", str3);
        }
        if ((this.f66389l & 256) != 0) {
            String str4 = this.f66386i;
            contentValues.put("reserved2", str4 != null ? str4 : "");
        }
        if ((this.f66389l & 512) != 0) {
            contentValues.put("reserved3", Integer.valueOf(this.f66387j));
        }
        if ((this.f66389l & 1024) != 0) {
            contentValues.put("reserved4", Integer.valueOf(this.f66388k));
        }
        return contentValues;
    }
}
