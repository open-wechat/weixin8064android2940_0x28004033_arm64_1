package c71;

import java.util.Map;

/* loaded from: classes8.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ e1 f19987d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(e1 e1Var) {
        super(3);
        this.f19987d = e1Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        String str;
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        long jLongValue2 = ((Number) obj3).longValue();
        com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.i iVar = (com.tencent.mm.plugin.appbrand.jsapi.video.jsapi.i) this.f19987d;
        iVar.getClass();
        Map mapJ = ph5.c1.j(new oh5.l("totalSize", Long.valueOf(jLongValue2)), new oh5.l("finishedSize", Long.valueOf(jLongValue)), new oh5.l("result", Integer.valueOf(iIntValue)));
        if (iIntValue >= 0) {
            str = "ok";
        } else {
            str = "fail:preDownload complete with result:" + iIntValue;
        }
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = (com.tencent.mm.plugin.appbrand.jsapi.l) iVar.f78710a.get();
        if (lVar != null) {
            lVar.a(iVar.f78711b, iVar.f78712c.r(str, mapJ));
        }
        return oh5.f0.f319900a;
    }
}
