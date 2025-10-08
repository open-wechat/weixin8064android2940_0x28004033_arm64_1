package f41;

import java.util.List;

/* loaded from: classes8.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public int f225826a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f225827b;

    /* renamed from: c, reason: collision with root package name */
    public final List f225828c;

    /* renamed from: d, reason: collision with root package name */
    public final List f225829d;

    /* renamed from: e, reason: collision with root package name */
    public String f225830e;

    /* renamed from: f, reason: collision with root package name */
    public String f225831f;

    /* renamed from: g, reason: collision with root package name */
    public m f225832g;

    public k(int i16, boolean z16, List serviceUuids, List manufacturerData, String powerLevel, String deviceName, m mVar) {
        kotlin.jvm.internal.o.g(serviceUuids, "serviceUuids");
        kotlin.jvm.internal.o.g(manufacturerData, "manufacturerData");
        kotlin.jvm.internal.o.g(powerLevel, "powerLevel");
        kotlin.jvm.internal.o.g(deviceName, "deviceName");
        this.f225826a = i16;
        this.f225827b = z16;
        this.f225828c = serviceUuids;
        this.f225829d = manufacturerData;
        this.f225830e = powerLevel;
        this.f225831f = deviceName;
        this.f225832g = mVar;
    }
}
