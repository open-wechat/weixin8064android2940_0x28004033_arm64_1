package com.tencent.maas.camstudio;

import com.tencent.maas.model.MJLyricInfo;
import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public class MJCamMusicDesc {

    /* renamed from: a, reason: collision with root package name */
    public boolean f29393a;

    /* renamed from: b, reason: collision with root package name */
    public String f29394b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29395c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29396d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29397e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29398f;

    /* renamed from: g, reason: collision with root package name */
    public MJTime f29399g;

    /* renamed from: h, reason: collision with root package name */
    public MJTime f29400h;

    /* renamed from: i, reason: collision with root package name */
    public final MJTime f29401i;

    /* renamed from: j, reason: collision with root package name */
    public final int f29402j;

    /* renamed from: k, reason: collision with root package name */
    public MJLyricInfo[] f29403k;

    public MJCamMusicDesc() {
        this.f29393a = false;
        MJTime mJTime = MJTime.InvalidTime;
        this.f29399g = mJTime;
        this.f29400h = mJTime;
        this.f29401i = mJTime;
        this.f29402j = 0;
        this.f29403k = null;
    }

    public MJTime getDurationOfMusic() {
        return this.f29400h;
    }

    public int getLoopCount() {
        return this.f29402j;
    }

    public MJLyricInfo[] getLyricObjs() {
        return this.f29403k;
    }

    public String getMusicFilePath() {
        return this.f29395c;
    }

    public String getMusicID() {
        return this.f29394b;
    }

    public String getMusicKey() {
        return this.f29396d;
    }

    public String getSingerNames() {
        return this.f29398f;
    }

    public String getSongName() {
        return this.f29397e;
    }

    public MJTime getStartTimeOfCamScene() {
        return this.f29401i;
    }

    public MJTime getStartTimeOfMusic() {
        return this.f29399g;
    }

    public boolean isMusicEnabled() {
        return this.f29393a;
    }

    public MJCamMusicDesc(boolean z16, String str, String str2) {
        this.f29393a = z16;
        this.f29394b = str;
        this.f29395c = str2;
        MJTime mJTime = MJTime.InvalidTime;
        this.f29399g = mJTime;
        this.f29400h = mJTime;
        this.f29401i = mJTime;
        this.f29402j = 0;
        this.f29403k = null;
    }

    public MJCamMusicDesc(String str, String str2, String str3, MJTime mJTime, MJTime mJTime2, int i16) {
        this.f29393a = true;
        this.f29396d = str;
        this.f29395c = str2;
        this.f29397e = str3;
        this.f29399g = mJTime;
        this.f29400h = MJTime.InvalidTime;
        this.f29401i = mJTime2;
        this.f29402j = i16;
        this.f29403k = null;
    }

    public MJCamMusicDesc(boolean z16, String str, String str2, String str3, String str4, MJTime mJTime, MJTime mJTime2, MJTime mJTime3, int i16) {
        this.f29393a = z16;
        this.f29394b = str;
        this.f29396d = str2;
        this.f29395c = str3;
        this.f29397e = str4;
        this.f29399g = mJTime;
        this.f29400h = mJTime2;
        this.f29401i = mJTime3;
        this.f29402j = i16;
        this.f29403k = null;
    }

    public MJCamMusicDesc(boolean z16, String str, String str2, String str3, String str4, String str5, MJTime mJTime, MJTime mJTime2, MJTime mJTime3, int i16, Object[] objArr) {
        MJLyricInfo[] mJLyricInfoArr;
        this.f29393a = z16;
        this.f29394b = str;
        this.f29396d = str2;
        this.f29395c = str3;
        this.f29397e = str4;
        this.f29398f = str5;
        this.f29399g = mJTime;
        this.f29400h = mJTime2;
        this.f29401i = mJTime3;
        this.f29402j = i16;
        if (objArr == null) {
            mJLyricInfoArr = null;
        } else {
            mJLyricInfoArr = new MJLyricInfo[objArr.length];
            for (int i17 = 0; i17 < objArr.length; i17++) {
                mJLyricInfoArr[i17] = (MJLyricInfo) objArr[i17];
            }
        }
        this.f29403k = mJLyricInfoArr;
    }
}
