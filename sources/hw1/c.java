package hw1;

import android.os.Build;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedList;
import java.util.List;
import ql3.f;
import rg0.j1;
import vn.w0;
import wq4.ii0;
import wq4.nd5;
import wq4.od5;
import wq4.sa0;

/* loaded from: classes8.dex */
public class c extends n1 implements l0 {

    /* renamed from: d */
    public u0 f265396d;

    /* renamed from: e */
    public long f265397e;

    /* renamed from: f */
    public long f265398f;

    /* renamed from: g */
    public a f265399g;

    public final sa0 K() {
        sa0 sa0Var = new sa0();
        sa0Var.f409746d = Build.MANUFACTURER;
        sa0Var.f409747e = w0.m();
        sa0Var.f409748f = Build.VERSION.SDK_INT + "";
        sa0Var.f409749g = Build.CPU_ABI;
        return sa0Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f265396d = u0Var;
        this.f265399g = a.a();
        if (j1.a()) {
            j1.u().d().x(y2.USERINFO_REPORT_EXPT_APP_LAST_TIME_SEC_INT, Integer.valueOf((int) x8.i1()));
            long j16 = a.a().f265393a;
            this.f265397e = j16;
            if (j16 == 0) {
                m2.e("MicroMsg.ReportExptAppInfo", "acquisition did not start  [%d]", Long.valueOf(j16));
                return -1;
            }
            this.f265398f = System.currentTimeMillis();
            m2.j("MicroMsg.ReportExptAppInfo", "acquisition beginTime[%d] endTime[%d]", Long.valueOf(this.f265397e), Long.valueOf(this.f265398f));
            try {
                l lVar = new l();
                lVar.f66574a = new nd5();
                lVar.f66575b = new od5();
                lVar.f66576c = "/cgi-bin/mmfddataappsvr/reportexptappinfo";
                lVar.f66577d = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
                lVar.f66578e = 0;
                lVar.f66579f = 0;
                o oVarA = lVar.a();
                nd5 nd5Var = (nd5) oVarA.f66620a.f66594a;
                nd5Var.f405598d = this.f265397e;
                nd5Var.f405599e = this.f265398f;
                nd5Var.f405601g = K();
                if (b.f265394b == null) {
                    b.f265394b = new b();
                }
                List<ii0> listB = b.f265394b.b();
                if (((LinkedList) listB).size() > 0) {
                    nd5Var.f405600f = new LinkedList();
                    for (ii0 ii0Var : listB) {
                        ii0 ii0Var2 = new ii0();
                        ii0Var2.f401602d = ii0Var.f401602d;
                        ii0Var2.f401603e = ii0Var.f401603e;
                        ii0Var2.f401604f = ii0Var.f401604f;
                        ii0Var2.f401605g = ii0Var.f401605g;
                        nd5Var.f405600f.add(ii0Var2);
                    }
                    m2.j("MicroMsg.ReportExptAppInfo", "req local appInfoList [%d] ", Integer.valueOf(nd5Var.f405600f.size()));
                }
                f.INSTANCE.idkeyStat(863L, 160L, 1L, false);
                return dispatch(sVar, oVarA, this);
            } catch (Exception e16) {
                m2.n("MicroMsg.ReportExptAppInfo", e16, "get appInfo error", new Object[0]);
            }
        }
        return -1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00c2  */
    @Override // com.tencent.mm.network.l0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r22, int r23, int r24, java.lang.String r25, com.tencent.mm.network.v0 r26, byte[] r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 525
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hw1.c.onGYNetEnd(int, int, int, java.lang.String, com.tencent.mm.network.v0, byte[]):void");
    }
}
