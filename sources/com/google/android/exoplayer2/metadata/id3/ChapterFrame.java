package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import r8.c;

/* loaded from: classes11.dex */
public final class ChapterFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterFrame> CREATOR = new c();

    /* renamed from: e, reason: collision with root package name */
    public final String f25745e;

    /* renamed from: f, reason: collision with root package name */
    public final int f25746f;

    /* renamed from: g, reason: collision with root package name */
    public final int f25747g;

    /* renamed from: h, reason: collision with root package name */
    public final long f25748h;

    /* renamed from: i, reason: collision with root package name */
    public final long f25749i;

    /* renamed from: m, reason: collision with root package name */
    public final Id3Frame[] f25750m;

    public ChapterFrame(String str, int i16, int i17, long j16, long j17, Id3Frame[] id3FrameArr) {
        super("CHAP");
        this.f25745e = str;
        this.f25746f = i16;
        this.f25747g = i17;
        this.f25748h = j16;
        this.f25749i = j17;
        this.f25750m = id3FrameArr;
    }

    @Override // com.google.android.exoplayer2.metadata.id3.Id3Frame, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterFrame.class != obj.getClass()) {
            return false;
        }
        ChapterFrame chapterFrame = (ChapterFrame) obj;
        return this.f25746f == chapterFrame.f25746f && this.f25747g == chapterFrame.f25747g && this.f25748h == chapterFrame.f25748h && this.f25749i == chapterFrame.f25749i && d0.a(this.f25745e, chapterFrame.f25745e) && Arrays.equals(this.f25750m, chapterFrame.f25750m);
    }

    public int hashCode() {
        int i16 = (((((((u5.CTRL_INDEX + this.f25746f) * 31) + this.f25747g) * 31) + ((int) this.f25748h)) * 31) + ((int) this.f25749i)) * 31;
        String str = this.f25745e;
        return i16 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25745e);
        parcel.writeInt(this.f25746f);
        parcel.writeInt(this.f25747g);
        parcel.writeLong(this.f25748h);
        parcel.writeLong(this.f25749i);
        Id3Frame[] id3FrameArr = this.f25750m;
        parcel.writeInt(id3FrameArr.length);
        for (Id3Frame id3Frame : id3FrameArr) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterFrame(Parcel parcel) {
        super("CHAP");
        this.f25745e = parcel.readString();
        this.f25746f = parcel.readInt();
        this.f25747g = parcel.readInt();
        this.f25748h = parcel.readLong();
        this.f25749i = parcel.readLong();
        int i16 = parcel.readInt();
        this.f25750m = new Id3Frame[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            this.f25750m[i17] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
