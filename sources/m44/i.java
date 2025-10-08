package m44;

import com.tencent.tmassistantsdk.downloadservice.Downloads;

/* loaded from: classes7.dex */
public final class i implements l44.d {

    /* renamed from: d, reason: collision with root package name */
    public static final i f302511d = new i();

    @Override // l44.d
    public boolean b(long j16, long j17) {
        return j17 - j16 > 3600000;
    }

    @Override // l44.d
    public boolean f(long j16, long j17) {
        long j18 = Downloads.MAX_RETYR_AFTER;
        return j17 / j18 != j16 / j18;
    }
}
