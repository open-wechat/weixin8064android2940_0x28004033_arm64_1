package com.tencent.maas.material;

import com.tencent.maas.moviecomposing.EqualizerPeakingFilterParams;
import java.util.Map;

/* loaded from: classes6.dex */
public class MJMaterialInfo {

    /* renamed from: a, reason: collision with root package name */
    public final g f29673a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29674b;

    /* renamed from: c, reason: collision with root package name */
    public final long f29675c;

    /* renamed from: d, reason: collision with root package name */
    public final String f29676d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29677e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29678f;

    /* renamed from: g, reason: collision with root package name */
    public final Map f29679g;

    /* renamed from: h, reason: collision with root package name */
    public final EqualizerPeakingFilterParams[] f29680h;

    public MJMaterialInfo(int i16, String str, long j16, String str2, String str3, String str4, Map<String, String> map) {
        this(i16, str, j16, str2, str3, str4, map, new EqualizerPeakingFilterParams[0]);
    }

    public String toString() {
        return "MJMaterialInfo{materialScene=" + this.f29673a + ", materialID='" + this.f29674b + "', version=" + this.f29675c + ", materialName='" + this.f29676d + "', previewImageURL='" + this.f29677e + "', downloadURL='" + this.f29678f + "', extraInfo='" + this.f29679g + "', vocalFilterParamsLength='" + this.f29680h.length + "'}";
    }

    public MJMaterialInfo(int i16, String str, long j16, String str2, String str3, String str4, Map<String, String> map, Object[] objArr) {
        this.f29673a = g.a(i16);
        this.f29674b = str;
        this.f29675c = j16;
        this.f29676d = str2;
        this.f29677e = str3;
        this.f29678f = str4;
        this.f29679g = map;
        this.f29680h = new EqualizerPeakingFilterParams[objArr.length];
        for (int i17 = 0; i17 < objArr.length; i17++) {
            this.f29680h[i17] = (EqualizerPeakingFilterParams) objArr[i17];
        }
    }
}
