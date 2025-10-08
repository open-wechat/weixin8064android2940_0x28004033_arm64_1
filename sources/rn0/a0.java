package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class a0 implements bu0.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f347187a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e65.b f347188b;

    public a0(String str, e65.b bVar) {
        this.f347187a = str;
        this.f347188b = bVar;
    }

    @Override // bu0.c
    public final void a(boolean z16, String str) {
        m2.j("MicroMsg.AppMsgBizClickHandler", "flush bizInfo callback, username: %s, success: %b, isUpdatingBizInfo: %b", str, Boolean.valueOf(z16), Boolean.valueOf(e0.f347254b));
        boolean z17 = e0.f347254b;
        e65.b bVar = this.f347188b;
        if (!z17) {
            m2.j("MicroMsg.AppMsgBizClickHandler", "callback when request interrupted by user", null);
            bVar.a(new n0(2, "flush bizInfo fail"));
            return;
        }
        boolean z18 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        if (!kotlin.jvm.internal.o.b(str, this.f347187a) || !z16) {
            bVar.a(new n0(2, "flush bizInfo fail"));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 13, 1L, false);
            bVar.c(Boolean.TRUE);
        }
    }
}
