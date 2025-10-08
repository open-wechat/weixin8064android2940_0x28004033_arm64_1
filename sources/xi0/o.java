package xi0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import rn0.q;

/* loaded from: classes7.dex */
public final class o extends rn0.h {

    /* renamed from: b */
    public String f423964b = "";

    /* renamed from: c */
    public String f423965c = "";

    /* renamed from: d */
    public String f423966d = "";

    @Override // rn0.h
    public rn0.h a() {
        return new o();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
        boolean z16 = false;
        if (qVar != null && qVar.f347435i == 60) {
            z16 = true;
        }
        if (!z16 || sb6 == null) {
            return;
        }
        sb6.append("<mmlive>");
        sb6.append("<live_id>");
        sb6.append(q.g(this.f423964b));
        sb6.append("</live_id>");
        sb6.append("</mmlive>");
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        boolean z16 = false;
        if (qVar != null && qVar.f347435i == 60) {
            z16 = true;
        }
        if (z16) {
            kotlin.jvm.internal.o.d(map);
            String str = (String) map.get(".msg.appmsg.mmlive.live_id");
            boolean z17 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            this.f423964b = str;
            String str2 = (String) map.get(".msg.appmsg.title");
            if (str2 == null) {
                str2 = "";
            }
            this.f423965c = str2;
            String str3 = (String) map.get(".msg.appmsg.thumburl");
            this.f423966d = str3 != null ? str3 : "";
            m2.j("MicroMsg.ShareLiveAppMsgPiece", toString(), null);
        }
    }

    public String toString() {
        return "ShareLiveAppMsgPiece(liveId='" + this.f423964b + "', liveName='" + this.f423965c + "', thumbUrl='" + this.f423966d + "')";
    }
}
