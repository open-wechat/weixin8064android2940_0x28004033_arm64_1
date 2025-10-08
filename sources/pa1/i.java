package pa1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import gl.d4;

/* loaded from: classes8.dex */
public class i extends na1.c {

    /* renamed from: a, reason: collision with root package name */
    public static h f326128a;

    @Override // na1.a
    public int a() {
        return 3;
    }

    @Override // na1.c
    public void b(lf0.g gVar, na1.d dVar) {
        if (f326128a == null) {
            return;
        }
        try {
            int i16 = gVar.getInt(d4.COL_ID);
            int i17 = gVar.getInt("key");
            int iOptInt = gVar.optInt(TPReportParams.JSON_KEY_VAL, 1);
            ((ma1.b) f326128a).getClass();
            g0.INSTANCE.B(i16, i17, iOptInt);
        } catch (lf0.f e16) {
            m2.e("MicroMsg.NodeReportIDKey", "execute exception : %s", e16);
            dVar.b(2);
        }
    }
}
