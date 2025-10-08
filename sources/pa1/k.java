package pa1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import gl.d4;

/* loaded from: classes8.dex */
public class k extends na1.c {

    /* renamed from: a, reason: collision with root package name */
    public static j f326129a;

    @Override // na1.a
    public int a() {
        return 8;
    }

    @Override // na1.c
    public void b(lf0.g gVar, na1.d dVar) {
        if (f326129a == null) {
            return;
        }
        try {
            int i16 = gVar.getInt(d4.COL_ID);
            String strOptString = gVar.optString(TPReportParams.JSON_KEY_VAL);
            ((ma1.a) f326129a).getClass();
            g0.INSTANCE.kvStat(i16, strOptString);
        } catch (lf0.f e16) {
            m2.e("MicroMsg.NodeReportKV", "execute exception : %s", e16);
            dVar.b(2);
        }
    }
}
