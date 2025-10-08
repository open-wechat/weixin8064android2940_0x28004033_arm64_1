package d63;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ n1 f208394d;

    /* renamed from: e */
    public final /* synthetic */ int f208395e;

    /* renamed from: f */
    public final /* synthetic */ int f208396f;

    /* renamed from: g */
    public final /* synthetic */ k f208397g;

    public i(k kVar, n1 n1Var, int i16, int i17) {
        this.f208397g = kVar;
        this.f208394d = n1Var;
        this.f208395e = i16;
        this.f208396f = i17;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public void run() {
        String uri;
        n1 n1Var = this.f208394d;
        int type = n1Var.getType();
        v0 reqResp = n1Var.getReqResp();
        int i16 = (type == 1616 || type == 1518 || type == 385 || !(reqResp == null || (uri = reqResp.getUri()) == null || !uri.startsWith("/cgi-bin/mmpay-bin/"))) ? 1 : 0;
        if (i16 == 1) {
            this.f208397g.getClass();
            try {
                if (w4.t(a3.f181960a) && u3.j.a(a3.f181960a, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                    int i17 = this.f208395e;
                    int i18 = this.f208396f;
                    boolean z16 = (i17 == 0 && i18 == 0) ? 1 : 0;
                    LinkedList linkedList = (LinkedList) k.aa(a3.f181960a);
                    if (linkedList.size() == 0) {
                        return;
                    }
                    j jVar = (j) linkedList.get(0);
                    Iterator it = linkedList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        j jVar2 = (j) it.next();
                        if (jVar2.f208404g) {
                            jVar = jVar2;
                            break;
                        }
                    }
                    String str = jVar.f208398a;
                    String str2 = jVar.f208399b;
                    String str3 = jVar.f208401d;
                    String str4 = jVar.f208400c;
                    String str5 = jVar.f208402e;
                    int i19 = jVar.f208403f;
                    int i26 = i16 == 1 ? 3 : z16 == 0 ? 2 : 1;
                    m2.j("MicroMsg.NetworkOptReport", "reportCellInfo mcc[%s] mnc[%s] lac[%s] cellid[%s] netType[%s] dbm[%d] type[%d] success[%s] errType[%d] errCode[%d] cmdid[%d] reportType[%d]", str, str2, str3, str4, str5, Integer.valueOf(i19), Integer.valueOf(i16), Boolean.valueOf(z16), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(type), Integer.valueOf(i26));
                    ql3.f fVar = ql3.f.INSTANCE;
                    fVar.n(15608, i26, fVar.r(str, str2, str3, str4, str5, Integer.valueOf(i16), Integer.valueOf(1 ^ z16), 0, Integer.valueOf(i19), Integer.valueOf(i17), Integer.valueOf(i18), Integer.valueOf(type), Integer.valueOf(i26)), false, false);
                }
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.NetworkOptReport", "getNetType : %s", c4.c(e16));
            }
        }
    }
}
