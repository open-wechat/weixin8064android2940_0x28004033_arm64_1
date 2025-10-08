package com.tencent.mm.sdk.platformtools;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import java.io.FileNotFoundException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public class e7 {

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f182056a;

    /* renamed from: b, reason: collision with root package name */
    public final Uri f182057b;

    /* renamed from: c, reason: collision with root package name */
    public final String f182058c;

    public e7(ContentResolver contentResolver, Uri uri, String str) {
        this.f182056a = contentResolver;
        this.f182057b = uri;
        this.f182058c = str;
    }

    public void a() {
        try {
            m2.s("MicroMsg.ScopedStorageUtil", "item should not be actively deleted", null);
        } catch (Throwable th6) {
            m2.s("MicroMsg.ScopedStorageUtil", "MediaStore delete fail: " + th6.getMessage(), null);
        }
    }

    public OutputStream b() {
        try {
            return this.f182056a.openOutputStream(this.f182057b);
        } catch (FileNotFoundException e16) {
            m2.s("MicroMsg.ScopedStorageUtil", "MediaStore getOutputStream fail: " + e16.getMessage(), null);
            return null;
        }
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("is_pending", (Integer) 0);
                this.f182056a.update(this.f182057b, contentValues, null);
            } catch (Exception e16) {
                m2.s("MicroMsg.ScopedStorageUtil", "MediaStore update uri pending failed: " + e16.getMessage(), null);
            }
        }
    }
}
