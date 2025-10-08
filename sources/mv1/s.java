package mv1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import rg0.j1;

/* loaded from: classes10.dex */
public class s implements u0 {

    /* renamed from: g */
    public static s f307316g;

    /* renamed from: e */
    public final q3 f307318e;

    /* renamed from: d */
    public final HashMap f307317d = new HashMap();

    /* renamed from: f */
    public final HashMap f307319f = new HashMap();

    public s() {
        this.f307318e = null;
        this.f307318e = new m(this, j1.e().a());
    }

    public static s a() {
        s sVar = f307316g;
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s();
        f307316g = sVar2;
        return sVar2;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.exdevice.MMSendDataToManufacturerLogic", "******onSceneEnd******\r\n errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        n nVar = new n(null);
        nVar.f307304a = i17;
        nVar.f307305b = i16;
        nVar.f307306c = str;
        nVar.f307307d = n1Var;
        this.f307318e.obtainMessage(2, nVar).sendToTarget();
    }
}
