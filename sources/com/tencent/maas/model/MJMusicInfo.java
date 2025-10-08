package com.tencent.maas.model;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public class MJMusicInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29724a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29725b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29726c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29727d;

    /* renamed from: e, reason: collision with root package name */
    public final MJTime f29728e;

    /* renamed from: f, reason: collision with root package name */
    public final MJTime f29729f;

    /* renamed from: g, reason: collision with root package name */
    public final MJLyricInfo[] f29730g;

    public MJMusicInfo(String str, String str2, String str3) {
        this.f29724a = str;
        this.f29725b = str2;
        this.f29726c = str3;
        MJTime mJTime = MJTime.InvalidTime;
        this.f29729f = mJTime;
        this.f29728e = mJTime;
        this.f29730g = null;
    }

    public final MJLyricInfo[] a(Object[] objArr) {
        if (objArr == null) {
            return null;
        }
        MJLyricInfo[] mJLyricInfoArr = new MJLyricInfo[objArr.length];
        for (int i16 = 0; i16 < objArr.length; i16++) {
            mJLyricInfoArr[i16] = (MJLyricInfo) objArr[i16];
        }
        return mJLyricInfoArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29724a.equals(((MJMusicInfo) obj).f29724a);
    }

    public String getCoverImageURL() {
        return this.f29727d;
    }

    public MJTime getDuration() {
        return this.f29728e;
    }

    public MJLyricInfo[] getLyricObjs() {
        return this.f29730g;
    }

    public String getMusicID() {
        return this.f29724a;
    }

    public String getSingerNames() {
        return this.f29726c;
    }

    public String getSongName() {
        return this.f29725b;
    }

    public MJTime getStartTime() {
        return this.f29729f;
    }

    public int hashCode() {
        return this.f29724a.hashCode();
    }

    public String toString() {
        return "MJMusicInfo{musicID='" + this.f29724a + "', songName='" + this.f29725b + "'}";
    }

    public MJMusicInfo(String str, String str2, String str3, Object[] objArr) {
        this.f29724a = str;
        this.f29725b = str2;
        this.f29726c = str3;
        MJTime mJTime = MJTime.InvalidTime;
        this.f29729f = mJTime;
        this.f29728e = mJTime;
        this.f29730g = a(objArr);
    }

    public MJMusicInfo(String str, String str2, String str3, MJTime mJTime, Object[] objArr) {
        this.f29724a = str;
        this.f29725b = str2;
        this.f29726c = str3;
        this.f29729f = MJTime.ZeroTime;
        this.f29728e = mJTime;
        this.f29730g = a(objArr);
    }

    public MJMusicInfo(String str, String str2, String str3, String str4, MJTime mJTime, MJTime mJTime2, Object[] objArr) {
        this.f29724a = str;
        this.f29725b = str2;
        this.f29726c = str3;
        this.f29727d = str4;
        this.f29728e = mJTime;
        this.f29729f = mJTime2;
        this.f29730g = a(objArr);
    }
}
