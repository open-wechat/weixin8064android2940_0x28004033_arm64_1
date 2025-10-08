package vu;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import kotlin.jvm.internal.f0;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f386168d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f386169e;

    public o(List list, long j16) {
        this.f386168d = list;
        this.f386169e = j16;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        List<String> list = this.f386168d;
        int size = list.size();
        f0 f0Var = new f0();
        for (String str : list) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() + (this.f386169e * 60 * 1000);
            long j16 = Long.parseLong(str);
            m2.j("BrandEcsNotifyTimerMgr", "[BRS BSNotifyTimerMgr]performUpdateWithTask Starting database update for " + str + "\uff0cmillisecond" + jCurrentTimeMillis + ' ', null);
            com.tencent.wechat.aff.brand_service.u.f202671b.w(j16, jCurrentTimeMillis, new n(f0Var, size));
        }
    }
}
