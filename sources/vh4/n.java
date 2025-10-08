package vh4;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import pp2.m4;

/* loaded from: classes.dex */
public final class n implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HashMap f381860a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.j f381861b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y2 f381862c;

    public n(HashMap map, gj4.j jVar, y2 y2Var) {
        this.f381860a = map;
        this.f381861b = jVar;
        this.f381862c = y2Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        oh5.f0 f0Var;
        m2.j("MicroMsg.WebSearch.OpenFinderViewJSApi", "onCallback callbackReportReadInfo", null);
        oh5.l lVar = obj instanceof oh5.l ? (oh5.l) obj : null;
        y2 y2Var = this.f381862c;
        gj4.j jVar = this.f381861b;
        if (lVar != null) {
            Object obj2 = lVar.f319907d;
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            int iIntValue = num != null ? num.intValue() : 0;
            Object obj3 = lVar.f319908e;
            String str = obj3 instanceof String ? (String) obj3 : null;
            if (str == null) {
                str = "";
            }
            Integer numValueOf = Integer.valueOf(iIntValue);
            HashMap map = this.f381860a;
            map.put("retCode", numValueOf);
            map.put("feed_read_info", str);
            if (iIntValue == 0) {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            } else {
                jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("MicroMsg.WebSearch.OpenFinderViewJSApi", "callbackReportReadInfo null", null);
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail open fail", null);
        }
    }
}
