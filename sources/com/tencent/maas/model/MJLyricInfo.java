package com.tencent.maas.model;

import com.tencent.maas.model.time.MJTime;

/* loaded from: classes6.dex */
public class MJLyricInfo {

    /* renamed from: a, reason: collision with root package name */
    public final MJTime f29717a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTime f29718b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29719c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29720d;

    public MJLyricInfo(MJTime mJTime, MJTime mJTime2, String str, String str2) {
        this.f29717a = mJTime;
        this.f29718b = mJTime2;
        this.f29719c = str;
        this.f29720d = str2;
    }

    public String getContent() {
        return this.f29719c;
    }

    public MJTime getEndTime() {
        return this.f29718b;
    }

    public MJTime getStartTime() {
        return this.f29717a;
    }

    public String getSubContent() {
        return this.f29720d;
    }
}
