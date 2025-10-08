package dw0;

import android.content.ContentValues;
import android.database.Cursor;
import wq4.un6;

/* loaded from: classes7.dex */
public class w0 {

    /* renamed from: a, reason: collision with root package name */
    public int f216733a = -1;

    /* renamed from: y, reason: collision with root package name */
    public int f216757y = 0;

    /* renamed from: b, reason: collision with root package name */
    public String f216734b = "";

    /* renamed from: c, reason: collision with root package name */
    public String f216735c = "";

    /* renamed from: d, reason: collision with root package name */
    public String f216736d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f216737e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f216738f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f216739g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f216740h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f216741i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f216742j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f216743k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f216744l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f216745m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f216746n = "";

    /* renamed from: o, reason: collision with root package name */
    public int f216747o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f216748p = "";

    /* renamed from: q, reason: collision with root package name */
    public String f216749q = "";

    /* renamed from: r, reason: collision with root package name */
    public int f216750r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f216751s = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f216752t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f216753u = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f216754v = 0;

    /* renamed from: w, reason: collision with root package name */
    public un6 f216755w = null;

    /* renamed from: x, reason: collision with root package name */
    public String f216756x = "";

    public void a(Cursor cursor) {
        this.f216734b = cursor.getString(0);
        this.f216735c = cursor.getString(1);
        this.f216737e = cursor.getLong(2);
        this.f216738f = cursor.getInt(3);
        this.f216739g = cursor.getInt(4);
        this.f216740h = cursor.getInt(5);
        this.f216741i = cursor.getInt(6);
        this.f216742j = cursor.getLong(7);
        this.f216743k = cursor.getLong(8);
        this.f216736d = cursor.getString(9);
        this.f216744l = cursor.getInt(10);
        this.f216745m = cursor.getLong(11);
        this.f216746n = cursor.getString(12);
        this.f216747o = cursor.getInt(13);
        this.f216748p = cursor.getString(14);
        this.f216749q = cursor.getString(15);
        this.f216750r = cursor.getInt(16);
        this.f216751s = cursor.getInt(17);
        this.f216752t = cursor.getLong(18);
        this.f216753u = cursor.getInt(19);
        this.f216754v = cursor.getInt(20);
        try {
            byte[] blob = cursor.getBlob(21);
            if (blob != null) {
                un6 un6Var = new un6();
                un6Var.parseFrom(blob);
                this.f216755w = un6Var;
            }
        } catch (Exception unused) {
        }
        this.f216756x = cursor.getString(22);
    }

    public ContentValues b() {
        String str;
        un6 un6Var;
        ContentValues contentValues = new ContentValues();
        if ((this.f216733a & 1) != 0) {
            contentValues.put("FileName", this.f216734b);
        }
        if ((this.f216733a & 2) != 0) {
            contentValues.put("User", this.f216735c);
        }
        if ((this.f216733a & 4) != 0) {
            contentValues.put("MsgId", Long.valueOf(this.f216737e));
        }
        if ((this.f216733a & 8) != 0) {
            contentValues.put("NetOffset", Integer.valueOf(this.f216738f));
        }
        if ((this.f216733a & 16) != 0) {
            contentValues.put("FileNowSize", Integer.valueOf(this.f216739g));
        }
        if ((this.f216733a & 32) != 0) {
            contentValues.put("TotalLen", Integer.valueOf(this.f216740h));
        }
        if ((this.f216733a & 64) != 0) {
            contentValues.put("Status", Integer.valueOf(this.f216741i));
        }
        if ((this.f216733a & 128) != 0) {
            contentValues.put("CreateTime", Long.valueOf(this.f216742j));
        }
        if ((this.f216733a & 256) != 0) {
            contentValues.put("LastModifyTime", Long.valueOf(this.f216743k));
        }
        if ((this.f216733a & 512) != 0) {
            contentValues.put("ClientId", this.f216736d);
        }
        if ((this.f216733a & 1024) != 0) {
            contentValues.put("VoiceLength", Integer.valueOf(this.f216744l));
        }
        if ((this.f216733a & 2048) != 0) {
            contentValues.put("MsgLocalId", Long.valueOf(this.f216745m));
        }
        if ((this.f216733a & 4096) != 0) {
            contentValues.put("Human", this.f216746n);
        }
        if ((this.f216733a & 8192) != 0) {
            contentValues.put("reserved1", Integer.valueOf(this.f216747o));
        }
        if ((this.f216733a & 16384) != 0) {
            contentValues.put("reserved2", this.f216748p);
        }
        if ((this.f216733a & 32768) != 0) {
            contentValues.put("MsgSource", this.f216749q);
        }
        if ((this.f216733a & 65536) != 0) {
            contentValues.put("MsgFlag", Integer.valueOf(this.f216750r));
        }
        if ((this.f216733a & 131072) != 0) {
            contentValues.put("MsgSeq", Integer.valueOf(this.f216751s));
        }
        if ((this.f216733a & 262144) != 0) {
            contentValues.put("MasterBufId", Long.valueOf(this.f216752t));
        }
        if ((this.f216733a & 524288) != 0) {
            contentValues.put("checksum", Integer.valueOf(this.f216753u));
        }
        if ((this.f216733a & 1048576) != 0) {
            contentValues.put("VoiceFlag", Integer.valueOf(this.f216754v));
        }
        if ((this.f216733a & 2097152) != 0 && (un6Var = this.f216755w) != null) {
            try {
                contentValues.put("VoiceInfoExt", un6Var.toByteArray());
            } catch (Exception unused) {
            }
        }
        if ((this.f216733a & 4194304) != 0 && (str = this.f216756x) != null) {
            contentValues.put("MsgTalker", str);
        }
        return contentValues;
    }
}
