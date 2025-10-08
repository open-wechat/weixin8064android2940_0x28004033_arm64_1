package p20;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.s2;

/* loaded from: classes.dex */
public final class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        s2 s2Var = event.f51400g;
        int i16 = s2Var.f214046a;
        if (i16 == 216) {
            m2.j("MicroMsg.WxPayWPHKUrlResUpdateListener", "WPHK get notify res download finish, type:%d subType:%d", Integer.valueOf(i16), Integer.valueOf(s2Var.f214047b));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1882, 114);
            try {
                String str = s2Var.f214048c;
                if (!x8.K0(str) && w6.k(str)) {
                    String strN = w6.N(str);
                    if (x8.K0(strN)) {
                        m2.j("MicroMsg.WxPayWPHKUrlResUpdateListener", "WPHK config content is null", null);
                    } else {
                        m2.j("MicroMsg.WxPayWPHKUrlResUpdateListener", "WPHK save config file to mmkv", null);
                        r4 r4VarH = r4.H("mmkv.wallet");
                        if (r4VarH != null) {
                            r4VarH.putString("MMKV_KEY_WPHK_CONFIG_DATA", strN);
                        }
                        if (r4VarH != null) {
                            r4VarH.putLong("MMKV_KEY_WPHK_CONFIG_TIMESTAMP", 0L);
                        }
                    }
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.WxPayWPHKUrlResUpdateListener", e16, "", new Object[0]);
            }
        }
        return false;
    }
}
