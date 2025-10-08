package jo;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.InvocationTargetException;
import yy0.o1;

/* loaded from: classes4.dex */
public class t implements so4.a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f281554a = 0;

    static {
        so4.b.b(new t(), "//warpgate");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // so4.a
    public boolean a(Context context, String[] strArr, String str) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (m2.g() > 1) {
            return false;
        }
        if (strArr.length < 2) {
            return true;
        }
        String str2 = strArr[1];
        str2.getClass();
        switch (str2) {
            case "on":
                boolean z16 = o1.f440449a;
                return true;
            case "off":
                boolean z17 = o1.f440449a;
                return true;
            case "stop":
                try {
                    Class.forName("com.tencent.mm.plugin.sl_warpgate.server.WarpGateHttpServer").getMethod("stopServer", new Class[0]).invoke(null, new Object[0]);
                    co.a.makeText(a3.f181960a, "stop server", 1).show();
                } catch (Exception e16) {
                    m2.n("MicroMsg.WarpgateCommand", e16, "", new Object[0]);
                }
                return true;
            case "start":
                int iO = strArr.length >= 3 ? x8.O(strArr[2], 8888) : 8888;
                try {
                    Class.forName("com.tencent.mm.plugin.sl_warpgate.server.WarpGateHttpServer").getMethod("startServer", Integer.TYPE).invoke(null, Integer.valueOf(iO));
                    co.a.makeText(a3.f181960a, "start server on " + iO, 1).show();
                } catch (Exception e17) {
                    m2.n("MicroMsg.WarpgateCommand", e17, "", new Object[0]);
                }
                return true;
            default:
                return true;
        }
    }
}
