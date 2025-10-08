package nk;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class h {

    /* renamed from: b, reason: collision with root package name */
    public static final Long f312442b = 172800000L;

    /* renamed from: c, reason: collision with root package name */
    public static final Long f312443c = 86400000L;

    /* renamed from: d, reason: collision with root package name */
    public static long f312444d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final List f312445a;

    public h(List list) {
        ArrayList arrayList = new ArrayList(10);
        this.f312445a = arrayList;
        if (list == null || list.isEmpty()) {
            return;
        }
        arrayList.addAll(list);
    }

    public final void a(String str) {
        boolean z16;
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.w()) {
            int i16 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "%s is not exist or not Directory", str);
            return;
        }
        String[] strArrB = r6Var.B();
        if (strArrB == null || strArrB.length == 0) {
            int i17 = uk.b.f373543a;
            m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "none files exist", null);
            return;
        }
        for (String str2 : strArrB) {
            Iterator it = ((ArrayList) this.f312445a).iterator();
            while (true) {
                if (it.hasNext()) {
                    if (str2.contains((String) it.next())) {
                        z16 = true;
                        break;
                    }
                } else {
                    z16 = false;
                    break;
                }
            }
            if (z16) {
                int i18 = uk.b.f373543a;
                m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "file is the block file, don't delete", null);
            } else {
                String str3 = str + "/" + str2;
                r6 r6Var2 = new r6(str3);
                if (!r6Var2.m()) {
                    int i19 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "file not exist", null);
                } else if (r6Var2.w()) {
                    int i26 = uk.b.f373543a;
                    m2.j("MicroMsg.Mix.AudioScanConvertCacheController", "file is directory, scan and delete subFilePath:%s", str3);
                    a(str3);
                } else if (System.currentTimeMillis() - r6Var2.y() > f312442b.longValue()) {
                    Object[] objArr = {r6Var2.getName(), r6Var2.o()};
                    int i27 = uk.b.f373543a;
                    m2.e("MicroMsg.Mix.AudioScanConvertCacheController", "Clean 2 days file in mix convert file name=%s, path:%s", objArr);
                    r6Var2.l();
                }
            }
        }
    }
}
