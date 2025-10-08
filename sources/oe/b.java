package oe;

import kotlin.jvm.internal.o;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f318863a;

    /* renamed from: b, reason: collision with root package name */
    public final String f318864b;

    /* renamed from: c, reason: collision with root package name */
    public final String f318865c;

    /* renamed from: d, reason: collision with root package name */
    public final String f318866d;

    /* renamed from: e, reason: collision with root package name */
    public final String f318867e;

    /* renamed from: f, reason: collision with root package name */
    public final String f318868f;

    /* renamed from: g, reason: collision with root package name */
    public final int f318869g;

    public b(String deviceParameters, String customParameters, String applicationParameters, String dateTime, String context, String crashContent, int i16) {
        o.g(deviceParameters, "deviceParameters");
        o.g(customParameters, "customParameters");
        o.g(applicationParameters, "applicationParameters");
        o.g(dateTime, "dateTime");
        o.g(context, "context");
        o.g(crashContent, "crashContent");
        this.f318863a = deviceParameters;
        this.f318864b = customParameters;
        this.f318865c = applicationParameters;
        this.f318866d = dateTime;
        this.f318867e = context;
        this.f318868f = crashContent;
        this.f318869g = i16;
    }

    public String toString() {
        return "Report(deviceParameters='" + this.f318863a + "', customParameters='" + this.f318864b + "', applicationParameters='" + this.f318865c + "', dateTime='" + this.f318866d + "', context='" + this.f318867e + "', crashContent='" + this.f318868f + "', killSelf=" + this.f318869g + ')';
    }
}
