package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public class g9 {

    /* renamed from: a, reason: collision with root package name */
    public int f183411a;

    /* renamed from: b, reason: collision with root package name */
    public String f183412b;

    /* renamed from: c, reason: collision with root package name */
    public f9 f183413c;

    /* renamed from: d, reason: collision with root package name */
    public int f183414d;

    /* renamed from: e, reason: collision with root package name */
    public int f183415e;

    public g9() {
        this.f183411a = 135;
        this.f183413c = null;
        this.f183412b = "";
        this.f183414d = 0;
        this.f183415e = 0;
    }

    public void a(Cursor cursor) {
        if ((this.f183411a & 2) != 0) {
            String string = cursor.getString(1);
            this.f183412b = string;
            if (this.f183413c == null) {
                this.f183413c = new f9(string);
            }
        }
        if ((this.f183411a & 4) != 0) {
            this.f183414d = cursor.getInt(2);
        }
        if ((this.f183411a & 128) != 0) {
            this.f183415e = cursor.getInt(7);
        }
    }

    public ContentValues b() {
        ContentValues contentValues = new ContentValues();
        if ((this.f183411a & 2) != 0) {
            contentValues.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, this.f183412b);
        }
        if ((this.f183411a & 4) != 0) {
            contentValues.put("status", Integer.valueOf(this.f183414d));
        }
        if ((this.f183411a & 128) != 0) {
            contentValues.put("int_reserved1", Integer.valueOf(this.f183415e));
        }
        return contentValues;
    }

    public boolean c() {
        return (this.f183414d & 1) != 0;
    }

    public g9(String str, boolean z16, boolean z17, int i16) {
        this.f183411a = 135;
        this.f183412b = "";
        this.f183413c = null;
        this.f183413c = new f9(str);
        this.f183412b = str;
        this.f183414d = (z17 ? 2 : 0) | (z16 ? 1 : 0);
        this.f183415e = i16;
    }
}
