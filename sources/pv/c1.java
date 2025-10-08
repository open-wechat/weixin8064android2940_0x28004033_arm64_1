package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;

/* loaded from: classes12.dex */
public final class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FlutterBizPlugin f330842d;

    /* renamed from: e */
    public final /* synthetic */ long f330843e;

    public c1(FlutterBizPlugin flutterBizPlugin, long j16) {
        this.f330842d = flutterBizPlugin;
        this.f330843e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f330842d.f62144d;
        StringBuilder sb6 = new StringBuilder("deleteMsg: delete in db msgId=");
        long j16 = this.f330843e;
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        bu0.x2.Ra().G0(j16);
    }
}
