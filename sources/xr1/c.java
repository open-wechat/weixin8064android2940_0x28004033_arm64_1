package xr1;

import bv4.n0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.List;
import oy1.e;
import ym5.l;

/* loaded from: classes8.dex */
public class c implements oq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f427220a;

    /* renamed from: b, reason: collision with root package name */
    public final List f427221b = new ArrayList();

    public c() {
        this.f427220a = 16334;
        try {
            String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_data_report_logid_black_list, "", true);
            if (l.e(strFa)) {
                return;
            }
            int i16 = 0;
            int iIndexOf = 0;
            while (i16 >= 0 && i16 < strFa.length() && iIndexOf >= 0) {
                iIndexOf = strFa.indexOf(",", i16);
                try {
                    this.f427221b.add(Integer.valueOf(Integer.parseInt(iIndexOf >= 0 ? strFa.substring(i16, iIndexOf) : strFa.substring(i16))));
                } catch (Throwable unused) {
                }
                i16 = iIndexOf + 1;
            }
            if (((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_smc_max_log_item_size, 15) > 0) {
                this.f427220a = (r0 * 1024) - 50;
            }
        } catch (Exception unused2) {
        }
    }

    @Override // oq1.a
    public int a() {
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x021a  */
    @Override // oq1.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(long r20, java.lang.String r22, java.util.Map r23, final sq1.d r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xr1.c.b(long, java.lang.String, java.util.Map, sq1.d):boolean");
    }
}
