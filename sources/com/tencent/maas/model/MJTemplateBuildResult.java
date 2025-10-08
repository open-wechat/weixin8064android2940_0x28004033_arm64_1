package com.tencent.maas.model;

import java.util.Arrays;

/* loaded from: classes6.dex */
public class MJTemplateBuildResult {

    /* renamed from: a, reason: collision with root package name */
    public final String f29742a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f29743b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29744c;

    /* renamed from: d, reason: collision with root package name */
    public final MJMusicInfo f29745d;

    /* renamed from: e, reason: collision with root package name */
    public final MJMusicInfo[] f29746e;

    /* renamed from: f, reason: collision with root package name */
    public final MJMusicInfo[] f29747f;

    public MJTemplateBuildResult(String str, boolean z16, String str2, MJMusicInfo mJMusicInfo, Object[] objArr, Object[] objArr2) {
        this.f29742a = str;
        this.f29743b = z16;
        this.f29744c = str2;
        this.f29745d = mJMusicInfo;
        this.f29746e = (MJMusicInfo[]) Arrays.copyOf(objArr, objArr.length, MJMusicInfo[].class);
        this.f29747f = (MJMusicInfo[]) Arrays.copyOf(objArr2, objArr2.length, MJMusicInfo[].class);
    }

    public MJMusicInfo[] getRecommendedMusicInfos() {
        return this.f29747f;
    }

    public String getResultId() {
        return this.f29742a;
    }

    public MJMusicInfo getSelectedMusicInfo() {
        return this.f29745d;
    }

    public String getTemplateId() {
        return this.f29744c;
    }

    public MJMusicInfo[] getTemplateMusicInfos() {
        return this.f29746e;
    }

    public boolean isBlank() {
        return this.f29743b;
    }
}
