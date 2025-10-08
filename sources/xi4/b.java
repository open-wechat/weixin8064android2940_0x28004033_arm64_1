package xi4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f424030d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f424031e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f424032f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f424033g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f424034h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f424035i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f424036m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f424037n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c f424038o;

    public b(c cVar, long j16, String str, long j17, String str2, String str3, String str4, String str5, String str6) {
        this.f424038o = cVar;
        this.f424030d = j16;
        this.f424031e = str;
        this.f424032f = j17;
        this.f424033g = str2;
        this.f424034h = str3;
        this.f424035i = str4;
        this.f424036m = str5;
        this.f424037n = str6;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16 = this.f424030d;
        long j17 = this.f424032f;
        String str = this.f424031e;
        c cVar = this.f424038o;
        if (j16 > 0) {
            ((HashMap) cVar.f424041b).put(str, Long.valueOf(j17 - cVar.d().O0(str, j16)));
        } else {
            ((HashMap) cVar.f424041b).put(str, Long.valueOf(j17));
        }
        boolean zK0 = x8.K0(this.f424033g);
        String str2 = this.f424036m;
        String str3 = this.f424035i;
        if (zK0) {
            d dVarD = cVar.d();
            String str4 = this.f424031e;
            String str5 = this.f424034h;
            String str6 = str3 == null ? "1" : str3;
            long jU = x8.U(str2, 604800L);
            dVarD.g1(str4, str5, "", str6, jU > 2592000 ? 2592000L : jU, this.f424037n);
        } else {
            d dVarD2 = cVar.d();
            String str7 = this.f424031e;
            String str8 = this.f424034h;
            String str9 = this.f424033g;
            String str10 = str3 == null ? "1" : str3;
            long jU2 = x8.U(str2, 604800L);
            dVarD2.g1(str7, str8, str9, str10, jU2 > 2592000 ? 2592000L : jU2, "");
        }
        d dVarD3 = cVar.d();
        Map map = cVar.f424041b;
        dVarD3.e1(str, ((HashMap) map).get(str) == null ? 0L : ((Long) ((HashMap) map).get(str)).longValue());
        d dVarD4 = cVar.d();
        dVarD4.getClass();
        Cursor cursorRawQuery = dVarD4.rawQuery(String.format("select * from %s where %s<%s", "WebViewData", "expireTime", Long.valueOf(System.currentTimeMillis() / 1000)), new String[0]);
        if (cursorRawQuery == null) {
            return;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                a aVar = new a();
                aVar.convertFrom(cursorRawQuery);
                if (!x8.K0(aVar.field_localFile)) {
                    z7 z7VarA = z7.a(d.d1() + aVar.field_localFile);
                    String str11 = z7VarA.f199965f;
                    if (str11 != null) {
                        String strK = e8.k(str11, false, false);
                        if (!str11.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    m2.j("MicroMsg.WebViewDataStorage", "clearExpireTimeData(), delete data file:%s, ret:%b", aVar.field_localFile, Boolean.valueOf(z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)));
                }
                m2.j("MicroMsg.WebViewDataStorage", "clearExpireTimeData(), delete data appIdKey:%s, ret:%b", aVar.field_appIdKey, Boolean.valueOf(dVarD4.delete(aVar, new String[0])));
                String str12 = aVar.field_appId;
                long jS0 = dVarD4.S0(str12) - aVar.field_size;
                m2.j("MicroMsg.WebViewDataStorage", "clearExpireTimeData(), currSize:%d", Long.valueOf(jS0));
                if (jS0 < 0) {
                    jS0 = 0;
                }
                dVarD4.e1(str12, jS0);
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
    }
}
