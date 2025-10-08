package com.tencent.mm.network;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final /* synthetic */ class AccInfo$$d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AccInfo f67794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f67795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f67796f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f67797g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f67798h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f67799i;

    public /* synthetic */ AccInfo$$d(AccInfo accInfo, int i16, int i17, int i18, long j16, long j17) {
        this.f67794d = accInfo;
        this.f67795e = i16;
        this.f67796f = i17;
        this.f67797g = i18;
        this.f67798h = j16;
        this.f67799i = j17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f67795e;
        int i17 = this.f67797g;
        long j16 = this.f67798h;
        long j17 = this.f67799i;
        Integer numValueOf = Integer.valueOf(i16);
        AccInfo accInfo = this.f67794d;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) accInfo.f67787v;
        Boolean bool = (Boolean) concurrentHashMap.get(numValueOf);
        if (bool == null || Boolean.FALSE.equals(bool)) {
            return;
        }
        int i18 = i17 - 1;
        int i19 = this.f67796f;
        if (i19 >= i18) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AccInfo", "reset axAuthRequesting %s", Integer.valueOf(i16));
            ql3.f.INSTANCE.c(28982, "%s", Integer.valueOf(i16));
            concurrentHashMap.remove(Integer.valueOf(i16));
        } else {
            int i26 = i19 + 1;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AccInfo", "index:%s, max:%s, will reset axAuthRequesting", Integer.valueOf(i26), Integer.valueOf(i17));
            ((rd5.t0) rd5.t0.f344539d).k(new AccInfo$$d(accInfo, i16, i26, i17, j16, j17), j16, "MicroMsg.AccInfo");
        }
    }
}
