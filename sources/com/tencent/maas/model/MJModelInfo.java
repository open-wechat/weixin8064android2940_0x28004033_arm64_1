package com.tencent.maas.model;

/* loaded from: classes4.dex */
public class MJModelInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29721a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29722b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29723c;

    public MJModelInfo(String str, String str2, String str3) {
        this.f29721a = str;
        this.f29722b = str2;
        this.f29723c = str3;
    }

    public String getModelFilePath() {
        return this.f29722b;
    }

    public String getModelName() {
        return this.f29721a;
    }

    public String getModelVersion() {
        return this.f29723c;
    }
}
