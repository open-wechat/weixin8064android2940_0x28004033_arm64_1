package com.tencent.mm.booter;

import android.content.Intent;
import java.util.List;

/* loaded from: classes11.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ gu4.l f60531d;

    /* renamed from: e */
    public final /* synthetic */ List f60532e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(gu4.l lVar, List list) {
        super(1);
        this.f60531d = lVar;
        this.f60532e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        l0 pending = (l0) obj;
        kotlin.jvm.internal.o.g(pending, "pending");
        StringBuilder sb6 = new StringBuilder("exe pending ");
        sb6.append(pending.f60499a);
        sb6.append(" startService: syncNum=");
        Intent intent = pending.f60501c;
        sb6.append(intent.getLongExtra("notfiy_sync_num", 0L));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.MMServiceHelperKt", sb6.toString(), null);
        try {
            this.f60531d.startService(intent);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.PushToMain.MMServiceHelperKt", "exe pending err: " + e16.getMessage(), null);
            if (pending.f60502d) {
                intent.putExtra("notify_service_retry", intent.getIntExtra("notify_service_retry", 0) + 1);
                this.f60532e.add(pending);
                gu4.j0.a(5L, 1L, false);
            }
        }
        return Boolean.TRUE;
    }
}
