package com.tencent.mm.plugin.gallery.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ft2.y0;

/* loaded from: classes10.dex */
public class GalleryItem$AlbumItem implements Parcelable, Comparable<GalleryItem$AlbumItem> {
    public static final Parcelable.Creator<GalleryItem$AlbumItem> CREATOR = new y0();

    /* renamed from: d */
    public final String f130028d;

    /* renamed from: e */
    public String f130029e;

    /* renamed from: f */
    public int f130030f;

    /* renamed from: g */
    public String f130031g;

    /* renamed from: i */
    public GalleryItem$MediaItem f130033i;

    /* renamed from: h */
    public int f130032h = 0;

    /* renamed from: m */
    public boolean f130034m = false;

    /* renamed from: n */
    public boolean f130035n = false;

    /* renamed from: o */
    public boolean f130036o = false;

    public GalleryItem$AlbumItem(String str, int i16) {
        boolean z16 = x8.f182599a;
        str = str == null ? "" : str;
        this.f130028d = str;
        this.f130030f = i16;
        this.f130029e = str;
    }

    @Override // java.lang.Comparable
    public int compareTo(GalleryItem$AlbumItem galleryItem$AlbumItem) {
        GalleryItem$MediaItem galleryItem$MediaItem;
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = galleryItem$AlbumItem;
        GalleryItem$MediaItem galleryItem$MediaItem2 = this.f130033i;
        if (galleryItem$MediaItem2 != null && (galleryItem$MediaItem = galleryItem$AlbumItem2.f130033i) != null) {
            long j16 = galleryItem$MediaItem2.f130048i;
            long j17 = galleryItem$MediaItem.f130048i;
            if (j16 == j17) {
                return Long.compare(galleryItem$MediaItem.f130050n, galleryItem$MediaItem2.f130050n);
            }
            if (j16 <= j17) {
                return 1;
            }
        } else if (galleryItem$MediaItem2 == null) {
            return galleryItem$AlbumItem2.f130033i != null ? 1 : 0;
        }
        return -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String h() {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f130033i;
        if (galleryItem$MediaItem != null) {
            return galleryItem$MediaItem.f130043d;
        }
        m2.e("MicroMsg.AlbumItem", "getOriginalPath mediaItem is null", null);
        return null;
    }

    public long i() {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f130033i;
        if (galleryItem$MediaItem != null) {
            return galleryItem$MediaItem.f130047h;
        }
        m2.e("MicroMsg.AlbumItem", "getThumbMediaOrigId mediaItem is null", null);
        return -1L;
    }

    public long l() {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f130033i;
        if (galleryItem$MediaItem != null) {
            return galleryItem$MediaItem.f130048i;
        }
        m2.e("MicroMsg.AlbumItem", "getThumbModifyDate mediaItem is null", null);
        return -1L;
    }

    public String m() {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f130033i;
        if (galleryItem$MediaItem != null) {
            return galleryItem$MediaItem.n();
        }
        m2.e("MicroMsg.AlbumItem", "getThumbPath mediaItem is null", null);
        return null;
    }

    public int n() {
        GalleryItem$MediaItem galleryItem$MediaItem = this.f130033i;
        if (galleryItem$MediaItem != null) {
            return galleryItem$MediaItem.getType();
        }
        m2.e("MicroMsg.AlbumItem", "getThumbType mediaItem is null", null);
        return -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(java.lang.String r3) {
        /*
            r2 = this;
            r2.f130031g = r3
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto Lbc
            java.lang.String r3 = r2.f130031g
            java.lang.Class<ft2.i1> r0 = ft2.i1.class
            bv4.m r0 = bv4.n0.c(r0)
            ft2.i1 r0 = (ft2.i1) r0
            ft2.f1 r0 = (ft2.f1) r0
            r0.getClass()
            java.lang.String r0 = "bucketID"
            kotlin.jvm.internal.o.g(r3, r0)
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r0 != 0) goto Lb3
            r0 = 0
            int r3 = com.tencent.mm.sdk.platformtools.x8.D1(r3, r0)
            int r0 = st2.a0.f358896b
            if (r0 != r3) goto L36
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768843(0x7f10360b, float:1.9168944E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        L36:
            int r0 = st2.a0.f358897c
            if (r0 != r3) goto L45
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768817(0x7f1035f1, float:1.9168891E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        L45:
            int r0 = st2.a0.f358898d
            if (r0 != r3) goto L53
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768822(0x7f1035f6, float:1.9168901E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        L53:
            java.util.ArrayList r0 = st2.a0.f358899e
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L69
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768826(0x7f1035fa, float:1.916891E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        L69:
            java.util.ArrayList r0 = st2.a0.f358900f
            java.lang.Integer r1 = java.lang.Integer.valueOf(r3)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L7f
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768827(0x7f1035fb, float:1.9168911E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        L7f:
            ft2.p0 r0 = ft2.p0.i()
            android.util.SparseArray r0 = r0.f233494m
            java.lang.Object r3 = r0.get(r3)
            ft2.b1 r3 = (ft2.b1) r3
            if (r3 == 0) goto Lb3
            java.lang.String r0 = r3.f233368a
            java.lang.String r1 = "key"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r0 = r0.toLowerCase()
            java.lang.String r1 = "toLowerCase(...)"
            kotlin.jvm.internal.o.f(r0, r1)
            java.lang.String r1 = "WeChatWork"
            boolean r0 = kotlin.jvm.internal.o.b(r0, r1)
            if (r0 == 0) goto Lb0
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r0 = 2131768842(0x7f10360a, float:1.9168942E38)
            java.lang.String r3 = r3.getString(r0)
            goto Lb4
        Lb0:
            java.lang.String r3 = r3.f233370c
            goto Lb4
        Lb3:
            r3 = 0
        Lb4:
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r0 != 0) goto Lbc
            r2.f130029e = r3
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem.o(java.lang.String):void");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f130028d);
        parcel.writeInt(this.f130030f);
        parcel.writeParcelable(this.f130033i, i16);
    }

    public GalleryItem$AlbumItem(Parcel parcel) {
        this.f130028d = parcel.readString();
        this.f130030f = parcel.readInt();
        this.f130033i = (GalleryItem$MediaItem) parcel.readParcelable(GalleryItem$MediaItem.class.getClassLoader());
    }
}
