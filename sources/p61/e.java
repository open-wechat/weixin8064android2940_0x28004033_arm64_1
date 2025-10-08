package p61;

import com.tencent.mm.plugin.appbrand.appusage.c1;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiGetRecentUsageList$Companion$Parameter;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;

/* loaded from: classes8.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiGetRecentUsageList$Companion$Parameter f324583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f324584e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f324585f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(JsApiGetRecentUsageList$Companion$Parameter jsApiGetRecentUsageList$Companion$Parameter, di5.l lVar, com.tencent.mm.ipcinvoker.r rVar) {
        super(2);
        this.f324583d = jsApiGetRecentUsageList$Companion$Parameter;
        this.f324584e = lVar;
        this.f324585f = rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        boolean zQ0 = c1.q0();
        di5.l lVar = this.f324584e;
        if (zQ0 || zBooleanValue) {
            c1 c1VarG0 = c1.G0();
            boolean z16 = x8.f182599a;
            c1VarG0.t0(System.currentTimeMillis(), false, null, 3, 0, this.f324583d.f77987d, jLongValue, new d(lVar, jLongValue, this.f324585f), null);
        } else {
            lVar.invoke(Long.valueOf(jLongValue));
        }
        return f0.f319900a;
    }
}
