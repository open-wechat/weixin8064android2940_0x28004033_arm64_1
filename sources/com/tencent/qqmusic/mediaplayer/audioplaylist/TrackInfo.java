package com.tencent.qqmusic.mediaplayer.audioplaylist;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Pair;

/* loaded from: classes11.dex */
public class TrackInfo extends AudioPlayListItemInfo {
    public static final Parcelable.Creator<TrackInfo> CREATOR = new Parcelable.Creator<TrackInfo>() { // from class: com.tencent.qqmusic.mediaplayer.audioplaylist.TrackInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackInfo createFromParcel(Parcel parcel) {
            int i16 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j16 = parcel.readLong();
            long j17 = parcel.readLong();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            TrackInfo trackInfo = new TrackInfo(i16);
            trackInfo.setFilePath(string);
            trackInfo.setTitle(string2);
            trackInfo.setStartPosition(j16);
            trackInfo.setEndPostion(j17);
            trackInfo.setPerformer(string3);
            trackInfo.setAlbum(string4);
            return trackInfo;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TrackInfo[] newArray(int i16) {
            return new TrackInfo[i16];
        }
    };
    private long mEndPostion;
    private long mStartPosition;
    private String mTitle = "";
    private String mPerformer = "";
    private String mAlbum = "";

    public TrackInfo(int i16) {
        this.mType = i16;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAlbum() {
        return this.mAlbum;
    }

    public String getPerformer() {
        return this.mPerformer;
    }

    public Pair<Long, Long> getRange() {
        return new Pair<>(Long.valueOf(this.mStartPosition), Long.valueOf(this.mEndPostion));
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getUri() {
        return this.mUri;
    }

    public void setAlbum(String str) {
        this.mAlbum = str;
    }

    public void setEndPostion(long j16) {
        this.mEndPostion = j16;
    }

    public void setFilePath(String str) {
        this.mUri = str;
    }

    public void setPerformer(String str) {
        this.mPerformer = str;
    }

    public void setStartPosition(long j16) {
        this.mStartPosition = j16;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeInt(this.mType);
        parcel.writeString(this.mUri);
        parcel.writeString(this.mTitle);
        parcel.writeLong(this.mStartPosition);
        parcel.writeLong(this.mEndPostion);
        parcel.writeString(this.mPerformer);
        parcel.writeString(this.mAlbum);
    }
}
