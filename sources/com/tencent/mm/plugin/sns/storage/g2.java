package com.tencent.mm.plugin.sns.storage;

import android.content.ContentValues;
import android.database.Cursor;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g2 {

    /* renamed from: a, reason: collision with root package name */
    public int f156266a;

    /* renamed from: b, reason: collision with root package name */
    public long f156267b;

    /* renamed from: c, reason: collision with root package name */
    public int f156268c;

    /* renamed from: d, reason: collision with root package name */
    public String f156269d;

    /* renamed from: e, reason: collision with root package name */
    public long f156270e;

    /* renamed from: f, reason: collision with root package name */
    public int f156271f;

    /* renamed from: g, reason: collision with root package name */
    public int f156272g;

    /* renamed from: h, reason: collision with root package name */
    public String f156273h;

    /* renamed from: i, reason: collision with root package name */
    public int f156274i;

    /* renamed from: j, reason: collision with root package name */
    public int f156275j;

    /* renamed from: k, reason: collision with root package name */
    public long f156276k;

    /* renamed from: l, reason: collision with root package name */
    public String f156277l;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f156278m;

    public void a(Cursor cursor) {
        SnsMethodCalculate.markStartTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = cursor.getInt(0);
        SnsMethodCalculate.markStartTimeMs("setLocalid", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156266a = i16;
        SnsMethodCalculate.markEndTimeMs("setLocalid", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        long j16 = cursor.getLong(1);
        SnsMethodCalculate.markStartTimeMs("setServerId", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156267b = j16;
        k(pw3.x0.t0(j16));
        SnsMethodCalculate.markEndTimeMs("setServerId", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i17 = cursor.getInt(2);
        SnsMethodCalculate.markStartTimeMs("setType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156268c = i17;
        SnsMethodCalculate.markEndTimeMs("setType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        long j17 = cursor.getLong(3);
        SnsMethodCalculate.markStartTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156270e = j17;
        SnsMethodCalculate.markEndTimeMs("setCreateTime", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        String string = cursor.getString(4);
        SnsMethodCalculate.markStartTimeMs("setUserName", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156269d = string;
        SnsMethodCalculate.markEndTimeMs("setUserName", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i18 = cursor.getInt(5);
        SnsMethodCalculate.markStartTimeMs("setTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156272g = i18;
        SnsMethodCalculate.markEndTimeMs("setTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        j(cursor.getInt(6));
        int i19 = cursor.getInt(7);
        SnsMethodCalculate.markStartTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156274i = i19;
        SnsMethodCalculate.markEndTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        l(cursor.getString(8));
        int i26 = cursor.getInt(9);
        SnsMethodCalculate.markStartTimeMs("setTryNnums", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156275j = i26;
        SnsMethodCalculate.markEndTimeMs("setTryNnums", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        long j18 = cursor.getLong(10);
        SnsMethodCalculate.markStartTimeMs("setTryTimes", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156276k = j18;
        SnsMethodCalculate.markEndTimeMs("setTryTimes", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        k(cursor.getString(11));
        m(cursor.getBlob(12));
        SnsMethodCalculate.markEndTimeMs("convertFrom", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }

    public ContentValues b() {
        SnsMethodCalculate.markStartTimeMs("convertToMedia", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        ContentValues contentValues = new ContentValues();
        contentValues.put("seqId", Long.valueOf(this.f156267b));
        contentValues.put("type", Integer.valueOf(this.f156268c));
        contentValues.put("createTime", Long.valueOf(this.f156270e));
        contentValues.put("userName", this.f156269d);
        contentValues.put("totallen", Integer.valueOf(this.f156272g));
        contentValues.put("offset", Integer.valueOf(this.f156271f));
        contentValues.put("local_flag", Integer.valueOf(this.f156274i));
        contentValues.put("tmp_path", this.f156273h);
        contentValues.put("nums", Integer.valueOf(this.f156275j));
        contentValues.put("try_times", Long.valueOf(this.f156276k));
        contentValues.put("StrId", this.f156277l);
        contentValues.put("upload_buf", this.f156278m);
        SnsMethodCalculate.markEndTimeMs("convertToMedia", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return contentValues;
    }

    public int c() {
        SnsMethodCalculate.markStartTimeMs("getLocalid", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = this.f156266a;
        SnsMethodCalculate.markEndTimeMs("getLocalid", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return i16;
    }

    public int d() {
        SnsMethodCalculate.markStartTimeMs("getOffset", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = this.f156271f;
        SnsMethodCalculate.markEndTimeMs("getOffset", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return i16;
    }

    public String e() {
        SnsMethodCalculate.markStartTimeMs("getTmpPath", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        String str = this.f156273h;
        SnsMethodCalculate.markEndTimeMs("getTmpPath", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return str;
    }

    public int f() {
        SnsMethodCalculate.markStartTimeMs("getTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = this.f156272g;
        SnsMethodCalculate.markEndTimeMs("getTotallen", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return i16;
    }

    public int g() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = this.f156268c;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return i16;
    }

    public byte[] h() {
        SnsMethodCalculate.markStartTimeMs("getUploadBuf", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        byte[] bArr = this.f156278m;
        SnsMethodCalculate.markEndTimeMs("getUploadBuf", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return bArr;
    }

    public boolean i() {
        SnsMethodCalculate.markStartTimeMs("isUploadCompleted", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        boolean z16 = d() == f() && f() != 0;
        SnsMethodCalculate.markEndTimeMs("isUploadCompleted", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        return z16;
    }

    public void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("setOffset", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156271f = i16;
        SnsMethodCalculate.markEndTimeMs("setOffset", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }

    public void k(String str) {
        SnsMethodCalculate.markStartTimeMs("setStrId", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156277l = str;
        SnsMethodCalculate.markEndTimeMs("setStrId", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }

    public void l(String str) {
        SnsMethodCalculate.markStartTimeMs("setTmpPath", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156273h = str;
        SnsMethodCalculate.markEndTimeMs("setTmpPath", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }

    public void m(byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("setUploadBuf", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156278m = bArr;
        SnsMethodCalculate.markEndTimeMs("setUploadBuf", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }

    public void n() {
        SnsMethodCalculate.markStartTimeMs("unSetUpload", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        int i16 = this.f156274i & (-5);
        SnsMethodCalculate.markStartTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        this.f156274i = i16;
        SnsMethodCalculate.markEndTimeMs("setLocalFlag", "com.tencent.mm.plugin.sns.storage.SnsMedia");
        SnsMethodCalculate.markEndTimeMs("unSetUpload", "com.tencent.mm.plugin.sns.storage.SnsMedia");
    }
}
