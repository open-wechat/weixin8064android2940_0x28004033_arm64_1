package com.tencent.maas.export;

import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes4.dex */
public class MJExportRequest {

    /* renamed from: a, reason: collision with root package name */
    public final String f29508a;

    /* renamed from: b, reason: collision with root package name */
    public final MJTimeRange f29509b;

    /* renamed from: c, reason: collision with root package name */
    public final MJExportSettings f29510c;

    public MJExportSettings getExportSettings() {
        return this.f29510c;
    }

    public MJTimeRange getExportTimeRange() {
        return this.f29509b;
    }

    public String getInputClipbundleId() {
        return this.f29508a;
    }

    private MJExportRequest(String str, MJTimeRange mJTimeRange, MJExportSettings mJExportSettings) {
        this.f29508a = str;
        this.f29509b = mJTimeRange;
        this.f29510c = mJExportSettings;
    }
}
