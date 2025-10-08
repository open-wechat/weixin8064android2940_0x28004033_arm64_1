package pm1;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.plugin.card.sharecard.model.ShareCardInfo;
import com.tencent.mm.plugin.report.service.g0;
import gm1.t0;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class l implements cm1.i {

    /* renamed from: a, reason: collision with root package name */
    public k f328759a;

    public l(k kVar) {
        this.f328759a = kVar;
    }

    @Override // cm1.i
    public cm1.j getItem(int i16) {
        k kVar = this.f328759a;
        if (kVar != null) {
            return (ShareCardInfo) kVar.getItem(i16);
        }
        return null;
    }

    @Override // cm1.i
    public void onCreate() {
        if (this.f328759a != null) {
            t0.Ka().add(this.f328759a);
        }
    }

    @Override // cm1.i
    public void onDestroy() {
        if (this.f328759a != null) {
            t0.Ka().remove(this.f328759a);
            k kVar = this.f328759a;
            ((u) kVar.f328755p).release();
            kVar.f328755p = null;
            kVar.c();
            int i16 = (int) (kVar.f328758s - kVar.f328757r);
            ArrayList arrayList = new ArrayList();
            IDKey iDKey = new IDKey();
            iDKey.SetID(281);
            iDKey.SetKey(24);
            iDKey.SetValue(1L);
            IDKey iDKey2 = new IDKey();
            iDKey2.SetID(281);
            iDKey2.SetKey(25);
            iDKey2.SetValue(i16);
            arrayList.add(iDKey);
            arrayList.add(iDKey2);
            g0.INSTANCE.j(arrayList, true, false);
            this.f328759a = null;
        }
    }

    @Override // cm1.i
    public void onNotify() {
        k kVar = this.f328759a;
        if (kVar != null) {
            kVar.f();
        }
    }
}
