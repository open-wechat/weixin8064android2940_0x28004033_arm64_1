package com.tencent.maas.camerafun;

import yf.c;

/* loaded from: classes6.dex */
public class MJAuditCaptureSettings {

    /* renamed from: a, reason: collision with root package name */
    public final c f29323a;

    /* renamed from: b, reason: collision with root package name */
    public final double f29324b;

    /* renamed from: c, reason: collision with root package name */
    public final qf.c f29325c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29326d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29327e;

    public MJAuditCaptureSettings(c cVar, double d16, qf.c cVar2, String str, String str2) {
        this.f29323a = cVar;
        this.f29324b = d16;
        this.f29325c = cVar2;
        this.f29326d = str;
        this.f29327e = str2;
    }

    public int getCaptureDimensionLevel() {
        return this.f29323a.f435278d;
    }

    public double getCaptureFrameInterval() {
        return this.f29324b;
    }

    public String getOutputDirPath() {
        return this.f29326d;
    }

    public String getOutputFilenameBase() {
        return this.f29327e;
    }

    public int getOutputType() {
        return this.f29325c.f336396d;
    }
}
