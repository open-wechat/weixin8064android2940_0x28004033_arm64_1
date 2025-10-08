package rw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import qy1.d;
import ym5.l;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a */
    public final Map f350291a = new HashMap();

    public a() {
        String[] strArrSplit;
        String[] strArrSplit2;
        r4 r4VarH = r4.H("mmkv_name_edge_computing_run_record_" + d.g().m());
        if (r4VarH == null) {
            return;
        }
        String string = r4VarH.getString("mmkv_key_run_record", "");
        if (l.e(string) || (strArrSplit = string.split(";")) == null || strArrSplit.length <= 0) {
            return;
        }
        for (String str : strArrSplit) {
            try {
                if (!l.e(str) && (strArrSplit2 = str.split(",")) != null && strArrSplit2.length > 0) {
                    ((HashMap) this.f350291a).put(strArrSplit2[0], Long.valueOf(x8.U(strArrSplit2[1], 0L)));
                }
            } catch (Exception e16) {
                m2.e("EdgeComputingRunRecord", "[EdgeComputingConfigRecord] initRecord throw Exception : " + e16.getMessage() + ", rr : " + str, null);
            }
        }
    }

    public final void a() {
        r4 r4VarH = r4.H("mmkv_name_edge_computing_run_record_" + d.g().m());
        if (r4VarH == null) {
            return;
        }
        StringBuilder sb6 = new StringBuilder();
        HashMap map = (HashMap) this.f350291a;
        for (String str : map.keySet()) {
            sb6.append(str);
            sb6.append(",");
            sb6.append(map.get(str));
            sb6.append(";");
        }
        r4VarH.putString("mmkv_key_run_record", sb6.toString());
    }
}
