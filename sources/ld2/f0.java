package ld2;

import wq4.tx1;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f297609a = new f0();

    /* renamed from: b, reason: collision with root package name */
    public static final rj.l f297610b = new rj.l(1000);

    public final tx1 a(String coverUrl) {
        Object objG;
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        tx1 tx1Var = (tx1) f297610b.get(coverUrl);
        StringBuilder sb6 = new StringBuilder("[getStatus] status:");
        if (tx1Var == null || (objG = ah0.b0.g(tx1Var)) == null) {
            objG = "null";
        }
        sb6.append(objG);
        sb6.append(", url:");
        sb6.append(coverUrl);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveRedPacketCache", sb6.toString(), null);
        return tx1Var;
    }
}
