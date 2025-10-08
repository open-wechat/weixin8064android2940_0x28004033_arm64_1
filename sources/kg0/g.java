package kg0;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes6.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f289155a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f289156b = q7.b("PublicResource") + "/kara/model";

    /* renamed from: c, reason: collision with root package name */
    public static final String f289157c = q7.b("PublicResource") + "/kara/fewshot/model";

    public static a a(String str) throws JSONException {
        if (tf0.a.b()) {
            if ((x8.O(qy1.d.g().j("clicfg_plugin_kara_can_use_fewshot_model", "1", false, true), 1) != 0) && w6.k(hg0.b.f261303b)) {
                z7 z7VarA = z7.a(f289157c + "/" + str + ".json");
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    return new b(str);
                }
            }
        }
        List listB = b(false);
        if (listB == null) {
            return null;
        }
        Iterator it = ((ArrayList) listB).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.f289149c.equals(str)) {
                return aVar;
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:9|(2:85|10)|(3:82|(1:23)(4:17|(3:19|20|21)|91|22)|24)|30|87|31|(3:48|49|50)(4:38|(5:89|40|83|41|42)|92|47)|(1:55)|(3:57|(1:59)(1:60)|(3:64|(3:66|(2:68|95)(3:69|(2:70|(2:72|(2:97|74)(1:98))(2:96|75))|(2:77|(2:79|94)(0))(0))|80)|93))|81) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01cd, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ce, code lost:
    
        r1 = null;
        r15 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List b(boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 622
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kg0.g.b(boolean):java.util.List");
    }
}
