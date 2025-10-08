package aw0;

import com.tencent.mm.modelcontrol.VideoTransPara;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final VideoTransPara f9694a;

    /* renamed from: b, reason: collision with root package name */
    public final long f9695b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9696c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9697d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f9698e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9699f;

    /* renamed from: g, reason: collision with root package name */
    public final v1 f9700g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f9701h;

    /* renamed from: i, reason: collision with root package name */
    public int f9702i;

    /* renamed from: j, reason: collision with root package name */
    public b2 f9703j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f9704k;

    public c(VideoTransPara videoParam) {
        kotlin.jvm.internal.o.g(videoParam, "videoParam");
        this.f9694a = videoParam;
        this.f9695b = -1L;
        this.f9696c = -1L;
        this.f9699f = true;
        this.f9700g = new v1(false, 0, 3, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && kotlin.jvm.internal.o.b(this.f9694a, ((c) obj).f9694a);
    }

    public int hashCode() {
        return this.f9694a.hashCode();
    }

    public String toString() {
        return "CompositionVideoTranscodeParam(videoParam=" + this.f9694a + ')';
    }
}
