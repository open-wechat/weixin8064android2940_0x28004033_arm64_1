package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.jsapi.u5;
import j9.d0;
import java.util.Arrays;
import r8.d;

/* loaded from: classes11.dex */
public final class ChapterTocFrame extends Id3Frame {
    public static final Parcelable.Creator<ChapterTocFrame> CREATOR = new d();

    /* renamed from: e, reason: collision with root package name */
    public final String f25751e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25752f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25753g;

    /* renamed from: h, reason: collision with root package name */
    public final String[] f25754h;

    /* renamed from: i, reason: collision with root package name */
    public final Id3Frame[] f25755i;

    public ChapterTocFrame(String str, boolean z16, boolean z17, String[] strArr, Id3Frame[] id3FrameArr) {
        super("CTOC");
        this.f25751e = str;
        this.f25752f = z16;
        this.f25753g = z17;
        this.f25754h = strArr;
        this.f25755i = id3FrameArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ChapterTocFrame.class != obj.getClass()) {
            return false;
        }
        ChapterTocFrame chapterTocFrame = (ChapterTocFrame) obj;
        return this.f25752f == chapterTocFrame.f25752f && this.f25753g == chapterTocFrame.f25753g && d0.a(this.f25751e, chapterTocFrame.f25751e) && Arrays.equals(this.f25754h, chapterTocFrame.f25754h) && Arrays.equals(this.f25755i, chapterTocFrame.f25755i);
    }

    public int hashCode() {
        int i16 = (((u5.CTRL_INDEX + (this.f25752f ? 1 : 0)) * 31) + (this.f25753g ? 1 : 0)) * 31;
        String str = this.f25751e;
        return i16 + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f25751e);
        parcel.writeByte(this.f25752f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25753g ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.f25754h);
        Id3Frame[] id3FrameArr = this.f25755i;
        parcel.writeInt(id3FrameArr.length);
        for (Id3Frame id3Frame : id3FrameArr) {
            parcel.writeParcelable(id3Frame, 0);
        }
    }

    public ChapterTocFrame(Parcel parcel) {
        super("CTOC");
        this.f25751e = parcel.readString();
        this.f25752f = parcel.readByte() != 0;
        this.f25753g = parcel.readByte() != 0;
        this.f25754h = parcel.createStringArray();
        int i16 = parcel.readInt();
        this.f25755i = new Id3Frame[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            this.f25755i[i17] = (Id3Frame) parcel.readParcelable(Id3Frame.class.getClassLoader());
        }
    }
}
