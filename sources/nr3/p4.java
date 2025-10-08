package nr3;

import com.tencent.mm.plugin.sns.storage.AdSnsInfo;

/* loaded from: classes4.dex */
public class p4 {

    /* renamed from: a, reason: collision with root package name */
    public final long f313801a;

    /* renamed from: b, reason: collision with root package name */
    public final long f313802b;

    /* renamed from: c, reason: collision with root package name */
    public final String f313803c;

    /* renamed from: d, reason: collision with root package name */
    public final int f313804d;

    /* renamed from: e, reason: collision with root package name */
    public final int f313805e;

    public p4(long j16, long j17, String str, int i16, int i17) {
        this.f313801a = j16;
        this.f313802b = j17;
        this.f313803c = str;
        this.f313804d = i16;
        this.f313805e = i17;
    }

    public p4(long j16, long j17) {
        this(j16, j17, "", 0, 0);
    }

    public p4(AdSnsInfo adSnsInfo, int i16, int i17) {
        this(0L, adSnsInfo.field_snsId, adSnsInfo.getAdInfo().uxInfo, i16, i17);
    }
}
