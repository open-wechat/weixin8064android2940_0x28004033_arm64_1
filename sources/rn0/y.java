package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.y7;

/* loaded from: classes4.dex */
public final class y implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f347546a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e65.b f347547b;

    public y(String str, e65.b bVar) {
        this.f347546a = str;
        this.f347547b = bVar;
    }

    @Override // nt0.y7
    public final void a(String retUsername, boolean z16) {
        kotlin.jvm.internal.o.g(retUsername, "retUsername");
        m2.j("MicroMsg.AppMsgBizClickHandler", "flush contact callback, username: %s, success: %b, isUpdatingBizInfo: %b", retUsername, Boolean.valueOf(z16), Boolean.valueOf(e0.f347254b));
        boolean z17 = e0.f347254b;
        e65.b bVar = this.f347547b;
        if (!z17) {
            m2.j("MicroMsg.AppMsgBizClickHandler", "callback when request interrupted by user", null);
            bVar.a(new n0(1, "flush contact fail"));
            return;
        }
        boolean z18 = x8.f182599a;
        String str = this.f347546a;
        if (str == null) {
            str = "";
        }
        if (!kotlin.jvm.internal.o.b(str, retUsername) || !z16) {
            bVar.a(new n0(1, "flush contact fail"));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1908L, 11, 1L, false);
            bVar.c(Boolean.TRUE);
        }
    }
}
