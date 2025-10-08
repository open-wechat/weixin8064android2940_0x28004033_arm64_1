package t10;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import kotlin.jvm.internal.o;
import r53.b4;
import wq4.fk0;

/* loaded from: classes8.dex */
public final class e implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (o.b(str, "mmsearch_fts_reddot")) {
            fk0 fk0Var = new fk0();
            if (map != null) {
                fk0Var.f399128d = x8.D1((String) map.get(".sysmsg.mmsearch_fts_reddot.android_cli_version"), 0);
                fk0Var.f399129e = x8.z1((String) map.get(".sysmsg.mmsearch_fts_reddot.msgid"), new Object[0]);
                fk0Var.f399130f = x8.E1((String) map.get(".sysmsg.mmsearch_fts_reddot.h5_version"));
                fk0Var.f399131g = x8.E1((String) map.get(".sysmsg.mmsearch_fts_reddot.biz_type"));
                fk0Var.f399132h = x8.E1((String) map.get(".sysmsg.mmsearch_fts_reddot.expose_expire_time"));
                fk0Var.f399133i = x8.D1((String) map.get(".sysmsg.mmsearch_fts_reddot.reddot_action"), 0);
            }
        }
    }
}
