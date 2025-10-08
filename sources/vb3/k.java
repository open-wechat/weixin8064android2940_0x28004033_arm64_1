package vb3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import wq4.m83;
import wq4.n83;
import wq4.nh5;
import wq4.oh5;
import wq4.qv3;
import wq4.rv3;

/* loaded from: classes10.dex */
public class k extends n1 implements l0 {

    /* renamed from: p */
    public static final Vector f380861p = new Vector();

    /* renamed from: d */
    public u0 f380862d;

    /* renamed from: e */
    public final o f380863e;

    /* renamed from: f */
    public final int f380864f;

    /* renamed from: g */
    public final String f380865g;

    /* renamed from: h */
    public String f380866h;

    /* renamed from: i */
    public String f380867i;

    /* renamed from: m */
    public List f380868m;

    /* renamed from: n */
    public int f380869n;

    /* renamed from: o */
    public final boolean f380870o;

    public k(int i16, int i17, float f16, float f17, int i18, int i19, String str, String str2, nh5 nh5Var, String str3, int i26, boolean z16, boolean z17, boolean z18) {
        this.f380864f = 0;
        this.f380865g = "";
        this.f380866h = "";
        this.f380867i = "";
        this.f380865g = str3;
        if (i16 != 0 && i16 != 1) {
            m2.e("MicroMsg.NetSceneGetLbsLifeList", "OpCode Error :" + i16, null);
        }
        this.f380864f = i16;
        l lVar = new l();
        lVar.f66574a = new m83();
        lVar.f66575b = new n83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlbslifelist";
        lVar.f66577d = 603;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f380863e = oVarA;
        m83 m83Var = (m83) oVarA.f66620a.f66594a;
        rv3 rv3Var = new rv3();
        rv3Var.f409331h = str2;
        rv3Var.f409332i = i19;
        rv3Var.f409328e = f17;
        rv3Var.f409327d = f16;
        rv3Var.f409330g = str;
        rv3Var.f409329f = i18;
        m83Var.f404759g = rv3Var;
        m83Var.f404760h = str3;
        m83Var.f404757e = i17;
        m83Var.f404761i = i26;
        if (nh5Var == null) {
            nh5 nh5Var2 = new nh5();
            nh5Var2.d(new byte[0]);
            m83Var.f404758f = nh5Var2;
        } else {
            m83Var.f404758f = nh5Var;
        }
        m83Var.f404756d = i16;
        m83Var.f404762m = z17 ? 1 : 0;
        m83Var.f404765p = z18 ? 1 : 0;
        this.f380870o = z16;
        int i27 = m83Var.f404758f.f405658d;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f380862d = u0Var;
        return dispatch(sVar, this.f380863e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 603;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        n83 n83Var = (n83) ((o) v0Var).f66621b.f66604a;
        this.f380867i = n83Var.f405494n;
        this.f380869n = n83Var.f405495o;
        boolean z16 = i18 == 0 || i18 == 101;
        if (i17 != 0 && !z16) {
            this.f380862d.onSceneEnd(i17, i18, str, this);
            return;
        }
        String str2 = n83Var.f405493m;
        boolean z17 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        this.f380866h = str2;
        this.f380868m = new ArrayList();
        LinkedList linkedList = n83Var.f405491h;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            this.f380868m.add(new i(n83Var.f405494n, (qv3) it.next()));
        }
        if (n83Var.f405490g > 0) {
            qv3 qv3Var = (qv3) linkedList.get(0);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(" Bid " + qv3Var.f408526d);
            stringBuffer.append(" title " + qv3Var.f408527e);
            stringBuffer.append(" link " + qv3Var.f408534o);
            stringBuffer.append(" price " + qv3Var.f408528f);
            stringBuffer.append(" rate " + qv3Var.f408533n);
            stringBuffer.append(" type " + qv3Var.f408535p);
            stringBuffer.append(" desc : ");
            Iterator it5 = qv3Var.f408532m.iterator();
            while (it5.hasNext()) {
                stringBuffer.append(((oh5) it5.next()).f406577d + "-");
            }
        }
        this.f380862d.onSceneEnd(i17, i18, str, this);
    }

    public k(int i16, int i17, rv3 rv3Var) {
        this.f380864f = 0;
        this.f380865g = "";
        this.f380866h = "";
        this.f380867i = "";
        if (i16 != 0 && i16 != 1) {
            m2.e("MicroMsg.NetSceneGetLbsLifeList", "OpCode Error :" + i16, null);
        }
        this.f380864f = i16;
        l lVar = new l();
        lVar.f66574a = new m83();
        lVar.f66575b = new n83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlbslifelist";
        lVar.f66577d = 603;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f380863e = oVarA;
        m83 m83Var = (m83) oVarA.f66620a.f66594a;
        m83Var.f404759g = rv3Var;
        m83Var.f404760h = "";
        m83Var.f404757e = i17;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        m83Var.f404758f = nh5Var;
        m83Var.f404756d = i16;
    }
}
