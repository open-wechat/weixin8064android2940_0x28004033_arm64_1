package com.tencent.maas.model;

/* loaded from: classes5.dex */
public class WMMaterialInfo {

    /* renamed from: a, reason: collision with root package name */
    public final WMMaterialType f29797a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29798b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29799c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29800d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29801e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29802f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f29803g;

    /* renamed from: h, reason: collision with root package name */
    public final long f29804h;

    public enum WMMaterialType {
        None(-1),
        /* JADX INFO: Fake field, exist only in values array */
        Filter(0),
        /* JADX INFO: Fake field, exist only in values array */
        Font(1),
        /* JADX INFO: Fake field, exist only in values array */
        Sticker(2),
        /* JADX INFO: Fake field, exist only in values array */
        TextStyle(3),
        /* JADX INFO: Fake field, exist only in values array */
        TextColor(4);


        /* renamed from: d, reason: collision with root package name */
        public final int f29807d;

        WMMaterialType(int i16) {
            this.f29807d = i16;
        }

        public static WMMaterialType a(int i16) {
            for (WMMaterialType wMMaterialType : values()) {
                if (wMMaterialType.getValue() == i16) {
                    return wMMaterialType;
                }
            }
            return None;
        }

        public int getValue() {
            return this.f29807d;
        }
    }

    public WMMaterialInfo(int i16, String str, int i17) {
        this.f29797a = WMMaterialType.a(i16);
        this.f29798b = "";
        this.f29799c = str;
        this.f29800d = "";
        this.f29801e = i17;
        this.f29802f = "";
        this.f29803g = null;
        this.f29804h = 0L;
    }

    public Object getData() {
        return this.f29803g;
    }

    public String getDownloadURL() {
        return this.f29802f;
    }

    public String getMaterialID() {
        return this.f29799c;
    }

    public String getMaterialName() {
        return this.f29798b;
    }

    public WMMaterialType getMaterialType() {
        return this.f29797a;
    }

    public int getThumbnailResId() {
        return this.f29801e;
    }

    public String getThumbnailURL() {
        return this.f29800d;
    }

    public long getVersion() {
        return this.f29804h;
    }

    public String toString() {
        return "MJMaterialInfo{materialType=" + this.f29797a.f29807d + ", materialName='" + this.f29798b + "', materialID='" + this.f29799c + "', thumbnailURL='" + this.f29800d + "', downloadURL='" + this.f29802f + "', version=" + this.f29804h + '}';
    }

    public WMMaterialInfo(int i16, String str, Object obj) {
        this.f29797a = WMMaterialType.a(i16);
        this.f29798b = "";
        this.f29799c = str;
        this.f29800d = "";
        this.f29801e = -1;
        this.f29802f = "";
        this.f29803g = obj;
        this.f29804h = 0L;
    }

    public WMMaterialInfo(int i16, String str, String str2, String str3) {
        this.f29797a = WMMaterialType.a(i16);
        this.f29798b = "";
        this.f29799c = str;
        this.f29800d = str2;
        this.f29801e = -1;
        this.f29802f = str3;
        this.f29803g = null;
        this.f29804h = 0L;
    }

    public WMMaterialInfo(int i16, String str, String str2, String str3, String str4, long j16) {
        this.f29797a = WMMaterialType.a(i16);
        this.f29798b = str;
        this.f29799c = str2;
        this.f29800d = str3;
        this.f29801e = -1;
        this.f29802f = str4;
        this.f29803g = null;
        this.f29804h = j16;
    }

    public WMMaterialInfo(WMMaterialType wMMaterialType, String str, String str2, String str3, int i16, String str4, long j16) {
        this.f29797a = wMMaterialType;
        this.f29798b = str;
        this.f29799c = str2;
        this.f29800d = str3;
        this.f29801e = i16;
        this.f29802f = str4;
        this.f29803g = null;
        this.f29804h = j16;
    }
}
