package sl3;

import com.tencent.mm.app.z;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import wq4.om3;

/* loaded from: classes8.dex */
public class f {

    /* renamed from: a */
    public static final String f357236a = z.f51272c.replace(":", "").replace(a3.f181961b, "") + "heavy_user_id_mapping.dat";

    /* renamed from: b */
    public static final Object f357237b = new Object();

    public f(e eVar) {
    }

    public final om3 a() {
        String str;
        byte[] bArrO;
        synchronized (f357237b) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(z2.f184811a);
            str = f357236a;
            sb6.append(str);
            bArrO = w6.O(sb6.toString(), 0, -1);
        }
        if (bArrO == null) {
            m2.s("MicroMsg.HeavyUserIDMappingStg", "get file content fail, filename" + str, null);
            return null;
        }
        om3 om3Var = new om3();
        try {
            om3Var.parseFrom(bArrO);
            m2.j("MicroMsg.HeavyUserIDMappingStg", "svr_version:" + om3Var.f406674d + ", ret:" + om3Var.f406676f + ", size: " + om3Var.f406675e.size(), null);
            return om3Var;
        } catch (Throwable th6) {
            m2.n("MicroMsg.HeavyUserIDMappingStg", th6, "", new Object[0]);
            return null;
        }
    }

    public final int b(int i16) {
        om3 om3VarA = a();
        if (om3VarA == null) {
            return 0;
        }
        int i17 = om3VarA.f406674d;
        m2.j("MicroMsg.HeavyUserIDMappingStg", "version:" + i17, null);
        return i17;
    }

    public void c(om3 om3Var, int i16) {
        m2.j("MicroMsg.HeavyUserIDMappingStg", "saveIDMapping, channel:" + i16, null);
        if (om3Var == null) {
            m2.s("MicroMsg.HeavyUserIDMappingStg", "HeavyUserRespInfo is null", null);
            return;
        }
        if (om3Var.f406676f != 0) {
            StringBuilder sb6 = new StringBuilder("heavyUserRespInfo.RespType Unnormal, type:");
            int i17 = om3Var.f406676f;
            sb6.append(1 == i17 ? "\u670d\u52a1\u5668\u8fc7\u8f7d" : 2 == i17 ? "\u670d\u52a1\u5668\u6ca1\u6709\u914d\u7f6e\u8868" : 3 == i17 ? "\u670d\u52a1\u5668\u914d\u7f6e\u8868\u9519\u8bef" : "\u975e\u6cd5\u7684\u9519\u8bef\u7c7b\u578b");
            sb6.append(",version:");
            sb6.append(om3Var.f406674d);
            m2.e("MicroMsg.HeavyUserIDMappingStg", sb6.toString(), null);
            return;
        }
        int iB = b(i16);
        int i18 = om3Var.f406674d;
        if (iB == i18) {
            return;
        }
        m2.j("MicroMsg.HeavyUserIDMappingStg", "version changed, client:" + b(i16) + ", svr:" + i18, null);
        m2.j("MicroMsg.HeavyUserIDMappingStg", "svr_version:" + om3Var.f406674d + ", ret:" + om3Var.f406676f + ", size: " + om3Var.f406675e.size(), null);
        try {
            byte[] byteArray = om3Var.toByteArray();
            synchronized (f357237b) {
                m2.j("MicroMsg.HeavyUserIDMappingStg", "new version:" + om3Var.f406674d, null);
                w6.a(z2.f184811a + f357236a, byteArray);
            }
        } catch (IOException e16) {
            m2.n("MicroMsg.HeavyUserIDMappingStg", e16, "", new Object[0]);
        }
    }
}
