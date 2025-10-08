package com.tencent.maas.model;

/* loaded from: classes6.dex */
public class MJTemplateMetadata {

    /* renamed from: a, reason: collision with root package name */
    public final String f29774a;

    /* renamed from: b, reason: collision with root package name */
    public final long f29775b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29776c;

    /* renamed from: d, reason: collision with root package name */
    public final long f29777d;

    /* renamed from: e, reason: collision with root package name */
    public final long f29778e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29779f;

    public MJTemplateMetadata(String str, long j16, String str2, long j17, long j18) {
        this(str, j16, str2, j17, j18, "");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f29774a.equals(((MJTemplateMetadata) obj).f29774a);
    }

    public String getAIModelType() {
        return this.f29779f;
    }

    public String getDescDownloadURL() {
        return this.f29776c;
    }

    public long getDescVersion() {
        return this.f29775b;
    }

    public long getMinimumAndroidSDKVersion() {
        return this.f29778e;
    }

    public long getMinimumiOSSDKVersion() {
        return this.f29777d;
    }

    public String getTemplateID() {
        return this.f29774a;
    }

    public int hashCode() {
        return this.f29774a.hashCode();
    }

    public String toString() {
        return "MJTemplateMetadata{templateID='" + this.f29774a + "', descVersion=" + this.f29775b + '}';
    }

    public MJTemplateMetadata(String str, long j16, String str2, long j17, long j18, String str3) {
        this.f29774a = str;
        this.f29775b = j16;
        this.f29776c = str2;
        this.f29777d = j17;
        this.f29778e = j18;
        this.f29779f = str3;
    }
}
