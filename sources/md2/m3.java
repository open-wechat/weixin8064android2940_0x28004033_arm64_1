package md2;

import wq4.a21;

/* loaded from: classes3.dex */
public final class m3 implements s00.u0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f304122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f304123b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f304124c;

    public m3(long j16, String str, int i16) {
        this.f304122a = j16;
        this.f304123b = str;
        this.f304124c = i16;
    }

    @Override // s00.u0
    public void onLiveStatusCallback(long j16, int i16, Object obj) {
        long j17 = this.f304122a;
        if (j17 == j16 && (obj instanceof a21)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "tryToNotifyLiveEnd liveStatus:" + i16, null);
            if (i16 == 2) {
                k4.f304092a.C2(this.f304122a, this.f304123b, 2, this.f304124c);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveUtil", "tryToNotifyLiveEnd, local liveId:" + j17 + " resp live id " + j16 + '!', null);
    }
}
