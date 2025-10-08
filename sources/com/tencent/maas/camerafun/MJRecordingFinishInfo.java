package com.tencent.maas.camerafun;

import android.graphics.Bitmap;
import com.tencent.maas.camstudio.MJRecordingResultTraits;
import com.tencent.maas.instamovie.base.asset.MJAssetInfo;
import com.tencent.maas.model.time.MJTime;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MJRecordingFinishInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29330a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29331b;

    /* renamed from: c, reason: collision with root package name */
    public final MJTime f29332c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29333d;

    /* renamed from: e, reason: collision with root package name */
    public final MJRecordingResultTraits f29334e;

    /* renamed from: f, reason: collision with root package name */
    public final MJTime f29335f;

    /* renamed from: g, reason: collision with root package name */
    public final List f29336g;

    public MJRecordingFinishInfo(String str, String str2, MJTime mJTime, String str3) {
        this.f29336g = new ArrayList();
        this.f29330a = str;
        this.f29331b = str2;
        this.f29332c = mJTime;
        this.f29333d = str3;
        this.f29334e = null;
        this.f29335f = null;
    }

    public String toString() {
        return "MJRecordingFinishInfo{outputFilePath='" + this.f29330a + "', recordingDuration=" + this.f29332c.toSeconds() + "s, originalImageSeqDirPath='" + this.f29333d + "'}";
    }

    public MJRecordingFinishInfo(String str, String str2, MJTime mJTime, String str3, Bitmap bitmap, Bitmap bitmap2, MJRecordingResultTraits mJRecordingResultTraits, MJTime mJTime2, Object[] objArr) {
        this.f29336g = new ArrayList();
        this.f29330a = str;
        this.f29331b = str2;
        this.f29332c = mJTime;
        this.f29333d = str3;
        this.f29334e = mJRecordingResultTraits;
        this.f29335f = mJTime2;
        if (objArr != null) {
            for (Object obj : objArr) {
                this.f29336g.add((MJAssetInfo) obj);
            }
        }
    }
}
