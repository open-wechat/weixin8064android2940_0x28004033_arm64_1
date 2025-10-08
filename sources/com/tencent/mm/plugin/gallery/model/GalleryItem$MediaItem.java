package com.tencent.mm.plugin.gallery.model;

import android.os.Parcelable;
import java.util.HashMap;
import sj0.c;

/* loaded from: classes10.dex */
public abstract class GalleryItem$MediaItem implements Parcelable, Comparable<GalleryItem$MediaItem>, c {

    /* renamed from: d, reason: collision with root package name */
    public String f130043d;

    /* renamed from: e, reason: collision with root package name */
    public String f130044e;

    /* renamed from: f, reason: collision with root package name */
    public String f130045f;

    /* renamed from: g, reason: collision with root package name */
    public String f130046g;

    /* renamed from: h, reason: collision with root package name */
    public long f130047h;

    /* renamed from: i, reason: collision with root package name */
    public long f130048i;

    /* renamed from: m, reason: collision with root package name */
    public String f130049m;

    /* renamed from: n, reason: collision with root package name */
    public long f130050n;

    /* renamed from: o, reason: collision with root package name */
    public String f130051o;

    /* renamed from: p, reason: collision with root package name */
    public double f130052p;

    /* renamed from: q, reason: collision with root package name */
    public double f130053q;

    /* renamed from: r, reason: collision with root package name */
    public String f130054r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f130055s;

    /* renamed from: t, reason: collision with root package name */
    public HashMap f130056t;

    public GalleryItem$MediaItem() {
        this(0L, "", "", "");
    }

    public static GalleryItem$MediaItem a(int i16, long j16) {
        return i16 == 1 ? new GalleryItem$ImageMediaItem(j16) : i16 == 6 ? new GalleryItem$LivePhotoMediaItem(j16) : new GalleryItem$VideoMediaItem(j16);
    }

    public static GalleryItem$MediaItem b(int i16, long j16, String str, String str2, String str3) {
        return i16 == 1 ? new GalleryItem$ImageMediaItem(j16, str, str2, str3) : i16 == 6 ? new GalleryItem$LivePhotoMediaItem(j16, str, str2, str3) : new GalleryItem$VideoMediaItem(j16, str, str2, str3);
    }

    @Override // java.lang.Comparable
    public int compareTo(GalleryItem$MediaItem galleryItem$MediaItem) {
        return (int) ((this.f130048i - galleryItem$MediaItem.f130048i) / 1000);
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (!(obj instanceof GalleryItem$MediaItem)) {
            return false;
        }
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) obj;
        String str3 = this.f130043d;
        return (str3 != null && str3.equals(galleryItem$MediaItem.f130043d)) || ((str = this.f130051o) != null && str.equals("edit") && (str2 = this.f130044e) != null && str2.equals(galleryItem$MediaItem.f130043d));
    }

    public abstract int getType();

    @Override // sj0.c
    public String m() {
        return this.f130047h + "_" + this.f130043d.hashCode();
    }

    public abstract String n();

    public abstract boolean o();

    public String toString() {
        return "MediaItem{mOriginalPath='" + this.f130043d + "', mRawEditPath='" + this.f130044e + "', mThumbPath='" + this.f130046g + "', origId=" + this.f130047h + ", generateDate=" + this.f130048i + ", dateTag=" + this.f130049m + ", isChecked=" + this.f130055s + ", mMimeType='" + this.f130051o + "', mLongitude='" + this.f130052p + "', mLatitude='" + this.f130053q + "', mBusinessTag='" + this.f130054r + "'}";
    }

    public GalleryItem$MediaItem(long j16) {
        this(j16, "", "", "");
    }

    public GalleryItem$MediaItem(long j16, String str, String str2, String str3) {
        this.f130052p = 181.0d;
        this.f130053q = 91.0d;
        this.f130055s = false;
        this.f130056t = new HashMap();
        this.f130047h = j16;
        this.f130043d = str;
        this.f130046g = str2;
        this.f130051o = str3;
    }
}
