package gu;

import com.tencent.mm.feature.brandecs.FlutterBrandEcsPlugin;

/* loaded from: classes12.dex */
public final class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FlutterBrandEcsPlugin f255991d;

    /* renamed from: e */
    public final /* synthetic */ long f255992e;

    public o2(FlutterBrandEcsPlugin flutterBrandEcsPlugin, long j16) {
        this.f255991d = flutterBrandEcsPlugin;
        this.f255992e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f255991d.f62086d;
        StringBuilder sb6 = new StringBuilder("deleteMsg: delete in db msgId=");
        long j16 = this.f255992e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        bu0.x2.Ra().G0(j16);
    }
}
