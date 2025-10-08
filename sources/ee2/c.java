package ee2;

import com.tencent.mm.plugin.finder.assist.s8;
import com.tencent.mm.plugin.finder.assist.u8;
import com.tencent.mm.plugin.finder.assist.z8;

/* loaded from: classes3.dex */
public final class c extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f220598d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar) {
        super(5);
        this.f220598d = gVar;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String errMsg = (String) obj4;
        xd2.b bVar = (xd2.b) obj5;
        kotlin.jvm.internal.o.g(errMsg, "errMsg");
        g gVar = this.f220598d;
        ah0.v.V(new b(zBooleanValue, bVar, gVar, iIntValue));
        com.tencent.mm.sdk.platformtools.m2.j(gVar.f220617g, "finish live result:" + zBooleanValue + ',' + bVar, null);
        if (zBooleanValue) {
            u8 u8Var = u8.f97112a;
            if (s8.f97066b == 3) {
                s8.f97066b = 0;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.z(u8.f97115d, 1140L);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorFlowStats", "reportExternalManualClose but not record live!", null);
            }
            z8.f97262a.b(gVar.f389186a, com.tencent.mm.plugin.appbrand.jsapi.wccoin.u.CTRL_INDEX, 0, "externalManualClose", "0-vBitrate:" + sh0.w.f356156c);
        }
        return oh5.f0.f319900a;
    }
}
