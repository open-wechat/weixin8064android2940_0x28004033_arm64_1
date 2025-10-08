package jy2;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.l8;
import com.tencent.mm.sdk.platformtools.m8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class a implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        if (f.f284690a.b("rpt_oat_status")) {
            l8 l8Var = new l8();
            for (e eVar : f.f284694e) {
                eVar.a(l8Var);
            }
            String str = z.f51272c;
            List<Map.Entry> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(l8Var.f182324a));
            StringBuilder sb6 = new StringBuilder(64);
            sb6.append('{');
            if (!listUnmodifiableList.isEmpty()) {
                boolean z16 = true;
                for (Map.Entry entry : listUnmodifiableList) {
                    if (z16) {
                        z16 = false;
                    } else {
                        sb6.append(',');
                    }
                    sb6.append('\"');
                    sb6.append((String) entry.getKey());
                    sb6.append("\":");
                    Object value = entry.getValue();
                    if ((value == null || (value instanceof Boolean) || (value instanceof Number)) ? false : true) {
                        sb6.append('\"');
                        sb6.append(value);
                        sb6.append('\"');
                    } else {
                        sb6.append(value);
                    }
                }
            }
            sb6.append('}');
            m8.a(str, CdnLogic.kAppTypeFestivalVideo, sb6.toString());
        }
    }
}
