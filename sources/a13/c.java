package a13;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.eb5;
import wq4.fb5;
import wq4.lj6;
import wq4.py4;
import wq4.xa6;

/* loaded from: classes10.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f556d;

    /* renamed from: e, reason: collision with root package name */
    public final o f557e;

    /* renamed from: f, reason: collision with root package name */
    public String f558f;

    /* renamed from: g, reason: collision with root package name */
    public int f559g;

    /* renamed from: h, reason: collision with root package name */
    public xa6 f560h = null;

    /* renamed from: i, reason: collision with root package name */
    public fb5 f561i;

    /* renamed from: m, reason: collision with root package name */
    public final int f562m;

    public c(String str, int i16, lj6 lj6Var, int i17, xa6 xa6Var) {
        l lVar = new l();
        lVar.f66574a = new eb5();
        lVar.f66575b = new fb5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/refreshtrackroom";
        lVar.f66577d = q51.o.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f557e = oVarA;
        eb5 eb5Var = (eb5) oVarA.f66620a.f66594a;
        eb5Var.f398088d = str;
        eb5Var.f398089e = i16;
        eb5Var.f398090f = lj6Var;
        eb5Var.f398091g = i17;
        eb5Var.f398092h = xa6Var;
        this.f562m = i16;
        String str2 = lj6Var.f404111d;
        py4 py4Var = lj6Var.f404112e;
        double d16 = py4Var.f407788d;
        double d17 = py4Var.f407789e;
        double d18 = py4Var.f407790f;
        double d19 = xa6Var.f414173d;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f556d = u0Var;
        return dispatch(sVar, this.f557e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return q51.o.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        fb5 fb5Var = (fb5) ((o) v0Var).f66621b.f66604a;
        this.f561i = fb5Var;
        if (fb5Var != null) {
            this.f558f = fb5Var.f398957f;
        }
        if (i17 == 0 && i18 == 0) {
            this.f559g = fb5Var.f398958g;
            this.f560h = fb5Var.f398959h;
            LinkedList linkedList = fb5Var.f398956e;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(String.format("[ resp count %d ] ", Integer.valueOf(this.f561i.f398955d)));
            xa6 xa6Var = this.f560h;
            if (xa6Var != null) {
                stringBuffer.append(String.format("[ roomPoi  %f %f %s] ", Double.valueOf(xa6Var.f414173d), Double.valueOf(this.f560h.f414174e), this.f560h.f414175f));
            }
            LinkedList linkedList2 = new LinkedList();
            Iterator it = this.f561i.f398956e.iterator();
            while (it.hasNext()) {
                lj6 lj6Var = (lj6) it.next();
                if (lj6Var == null) {
                    linkedList2.add(lj6Var);
                } else {
                    if (lj6Var.f404112e == null) {
                        linkedList2.add(lj6Var);
                    }
                    if (Math.abs(lj6Var.f404112e.f407789e) > 180.0d || Math.abs(lj6Var.f404112e.f407788d) > 90.0d) {
                        m2.s("MicroMsg.NetSceneRefreshTrackRoom", "server lat lng invalid %s %f %f %f", lj6Var.f404111d, Double.valueOf(lj6Var.f404112e.f407788d), Double.valueOf(lj6Var.f404112e.f407789e), Double.valueOf(lj6Var.f404112e.f407790f));
                        linkedList2.add(lj6Var);
                    }
                }
            }
            fb5 fb5Var2 = this.f561i;
            fb5Var2.f398955d = fb5Var2.f398956e.size();
        }
        u0 u0Var = this.f556d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
