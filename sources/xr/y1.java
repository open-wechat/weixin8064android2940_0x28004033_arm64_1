package xr;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import r53.i3;
import yr.y3;

@cv4.b
/* loaded from: classes3.dex */
public final class y1 extends bv4.w implements y3 {
    public String aa(String str) {
        if (x8.K0(str)) {
            return "";
        }
        kotlin.jvm.internal.o.d(str);
        if (!wk5.n0.y(str, "<weappsourceUsername>", false)) {
            return "";
        }
        un4.b bVar = new un4.b();
        bVar.fromXml(str);
        String strX = bVar.x();
        return strX == null ? "" : strX;
    }

    public void da(i8 targetMsg, String weAppSourceUserName) {
        kotlin.jvm.internal.o.g(targetMsg, "targetMsg");
        kotlin.jvm.internal.o.g(weAppSourceUserName, "weAppSourceUserName");
        if (x8.K0(weAppSourceUserName)) {
            return;
        }
        un4.b bVar = new un4.b();
        String str = targetMsg.G;
        if (str != null) {
            kotlin.jvm.internal.o.f(str, "getMsgSource(...)");
            bVar.fromXml(str);
        }
        bVar.L(weAppSourceUserName);
        targetMsg.r3(bVar.toXml());
        if (targetMsg.getMsgId() != 0) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().vb(targetMsg.getMsgId(), targetMsg, true);
        }
        m2.j("MicroMsg.WxaInfoMsgSourceService", "tryInsertMsgSource " + targetMsg.G, null);
    }
}
