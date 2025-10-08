package tn0;

import com.tencent.mm.sdk.platformtools.x8;
import dm.g;
import java.util.Map;
import kotlin.jvm.internal.o;
import rn0.h;
import rn0.q;
import wk5.n0;

/* loaded from: classes7.dex */
public final class e extends h {

    /* renamed from: b */
    public String f365975b;

    /* renamed from: c */
    public String f365976c;

    /* renamed from: d */
    public int f365977d;

    /* renamed from: e */
    public String f365978e;

    @Override // rn0.h
    public h a() {
        e eVar = new e();
        eVar.f365975b = this.f365975b;
        eVar.f365976c = this.f365976c;
        eVar.f365977d = this.f365977d;
        return eVar;
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, g gVar, int i16, int i17) {
        if (this.f365975b != null && sb6 != null) {
            sb6.append("<teenagerModeGuardianTicket>" + this.f365975b + "</teenagerModeGuardianTicket>");
        }
        if (this.f365977d > 0) {
            if (sb6 != null) {
                sb6.append("<teenagerModeTempAccessBizType>" + this.f365977d + "</teenagerModeTempAccessBizType>");
            }
            if (sb6 != null) {
                sb6.append("<teenagerModeTempAccessBizKey>" + this.f365976c + "</teenagerModeTempAccessBizKey>");
            }
            if (sb6 != null) {
                sb6.append("<refermsg>" + this.f365978e + "</refermsg>");
            }
        }
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        String strSubstring;
        this.f365975b = map != null ? (String) map.get(".msg.appmsg.teenagerModeGuardianTicket") : null;
        this.f365977d = x8.O(map != null ? (String) map.get(".msg.appmsg.teenagerModeTempAccessBizType") : null, 0);
        this.f365976c = map != null ? (String) map.get(".msg.appmsg.teenagerModeTempAccessBizKey") : null;
        String str = qVar != null ? qVar.E2 : null;
        try {
            o.d(str);
            strSubstring = str.substring(n0.I(str, "<refermsg>", 0, false, 4, null) + 10, n0.M(str, "</refermsg>", 0, false, 6, null));
            o.f(strSubstring, "substring(...)");
        } catch (Exception unused) {
            strSubstring = "";
        }
        this.f365978e = strSubstring;
    }
}
