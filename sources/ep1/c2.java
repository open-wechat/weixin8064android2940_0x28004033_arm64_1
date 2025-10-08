package ep1;

import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.List;
import r53.j4;
import wq4.b4;

/* loaded from: classes7.dex */
public final class c2 implements j4 {

    /* renamed from: a */
    public boolean f222723a;

    /* renamed from: b */
    public final List f222724b = new ArrayList();

    /* renamed from: c */
    public final /* synthetic */ d2 f222725c;

    public c2(d2 d2Var) {
        this.f222725c = d2Var;
    }

    @Override // r53.j4
    public void a(i8 i8Var, b4 b4Var) {
        d2 d2Var = this.f222725c;
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "[notifyNewMsg] msg=" + i8Var + " addMsg=" + b4Var, null);
        nl.w.e("PayMsg");
        if (!d2.u(d2Var)) {
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "enable byp notify false", null);
            return;
        }
        if (ol1.c.f320431g == null) {
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "notify is null", null);
            return;
        }
        boolean z16 = false;
        if (i8Var != null && i8Var.J0() == 0) {
            if (i8Var != null && i8Var.S0() == 4) {
                z16 = true;
            }
            if (!z16) {
                if (this.f222723a) {
                    com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "add to newmsg list", null);
                    ((ArrayList) this.f222724b).add(i8Var);
                    return;
                } else {
                    this.f222723a = true;
                    com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "notifyFirst", null);
                    new q3(ol1.c.f320431g.getLooper()).post(new b2(i8Var));
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "not new msg, ignore", null);
        nl.w.f("notNewMsg");
    }

    @Override // r53.j4
    public void b() {
        d2 d2Var = this.f222725c;
        com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "flushNotifyAllMsg", null);
        if (!d2.u(d2Var)) {
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "enable byp notify false", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        List list = this.f222724b;
        arrayList.addAll(list);
        ((ArrayList) list).clear();
        if (arrayList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "lastClone is empty", null);
        } else if (ol1.c.f320431g != null) {
            com.tencent.mm.sdk.platformtools.m2.j(d2Var.f222729h, "notifyOther", null);
            new q3(ol1.c.f320431g.getLooper()).post(new a2(arrayList));
        }
    }
}
