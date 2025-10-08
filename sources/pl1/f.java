package pl1;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import nl1.g;
import rg0.j1;
import wq4.hp;
import wq4.ip;
import wq4.jp;
import wq4.kd;
import wq4.kp;
import wq4.oh5;

/* loaded from: classes4.dex */
public final class f extends i {

    /* renamed from: m, reason: collision with root package name */
    public final g f328136m;

    /* renamed from: n, reason: collision with root package name */
    public final jp f328137n;

    public f(List selector, g source) {
        o.g(selector, "selector");
        o.g(source, "source");
        this.f328136m = source;
        jp jpVar = new jp();
        this.f328137n = jpVar;
        l lVar = new l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : selector) {
            int iIntValue = ((Number) obj).intValue();
            List list = nl1.a.f312642a;
            if (nl1.a.f312643b.contains(Integer.valueOf(iIntValue))) {
                arrayList.add(obj);
            }
        }
        jpVar.f402606d = new LinkedList(arrayList);
        Object objM = j1.u().d().m(y2.USERINFO_BYP_KEY_BUFF_STRING_SYNC, "");
        o.e(objM, "null cannot be cast to non-null type kotlin.String");
        byte[] bArrH = x8.h((String) objM);
        jp jpVar2 = this.f328137n;
        hp hpVar = new hp();
        hpVar.parseFrom(bArrH);
        jpVar2.f402607e = hpVar;
        jp jpVar3 = this.f328137n;
        jpVar3.f402608f = this.f328136m.f312658d;
        lVar.f66574a = jpVar3;
        kp kpVar = new kp();
        kpVar.setBaseResponse(new kd());
        kpVar.getBaseResponse().f403045e = new oh5();
        lVar.f66575b = kpVar;
        lVar.f66576c = "/cgi-bin/micromsg-bin/bypsync";
        lVar.f66577d = 3673;
        k(lVar.a());
        m2.j("Byp.CgiBypSync", "[CgiBypSync] selector=" + this.f328137n.f402606d + " scene=" + this.f328136m.f312658d + " size=" + bArrH.length, null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        boolean z16;
        boolean z17;
        LinkedList<ip> linkedList;
        Object next;
        kp resp = (kp) fVar;
        o.g(resp, "resp");
        StringBuilder sb6 = new StringBuilder("[onCgiBack] errType=");
        sb6.append(i16);
        sb6.append(" errCode=");
        sb6.append(i17);
        sb6.append(" errMsg=");
        sb6.append(str);
        sb6.append(" selector=");
        jp jpVar = this.f328137n;
        sb6.append(jpVar.f402606d);
        m2.j("Byp.CgiBypSync", sb6.toString(), null);
        if (i16 != 0 || i17 != 0) {
            m2.j("Byp.CgiBypSync", "[onFailed] " + jpVar.f402606d, null);
            return;
        }
        hp hpVar = resp.f403323e;
        hp hpVar2 = jpVar.f402607e;
        o.d(hpVar2);
        boolean z18 = hpVar != null ? hpVar.f400945e : false;
        m2.j("Byp.CgiBypSync", "[onSuccessfully] isReset=" + z18 + ", item size=" + resp.f403324f.size(), null);
        if (z18) {
            j1.u().d().x(y2.USERINFO_BYP_KEY_BUFF_STRING_SYNC, "");
            return;
        }
        StringBuilder sb7 = new StringBuilder("[mergeSyncKey] req: ");
        sb7.append(p(hpVar2));
        sb7.append(" resp: ");
        sb7.append(hpVar != null ? p(hpVar) : null);
        m2.j("Byp.CgiBypSync", sb7.toString(), null);
        if (hpVar == null || (linkedList = hpVar.f400944d) == null) {
            z16 = false;
            z17 = false;
        } else {
            boolean z19 = false;
            boolean z26 = false;
            for (ip ipVar : linkedList) {
                LinkedList sync_key_pair_list = hpVar2.f400944d;
                o.f(sync_key_pair_list, "sync_key_pair_list");
                Iterator it = sync_key_pair_list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ip) next).f401792d == ipVar.f401792d) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ip ipVar2 = (ip) next;
                if (ipVar2 != null) {
                    long j16 = ipVar2.f401793e;
                    boolean z27 = z26;
                    long j17 = ipVar.f401793e;
                    if (j16 < j17) {
                        ipVar2.f401793e = j17;
                        m2.j("Byp.CgiBypSync", "[mergeSyncKey] modify " + ipVar.f401792d + '=' + ipVar.f401793e, null);
                        z26 = z27;
                        z19 = true;
                    } else {
                        m2.e("Byp.CgiBypSync", "[mergeSyncKey] value(" + ipVar.f401793e + ") is invalid, client value=" + ipVar2.f401793e + ' ', null);
                        z26 = z27;
                    }
                } else {
                    m2.j("Byp.CgiBypSync", "[mergeSyncKey] insert " + ipVar.f401792d + '=' + ipVar.f401793e, null);
                    sync_key_pair_list.add(ipVar);
                    z26 = true;
                }
            }
            z16 = z26;
            z17 = z19;
        }
        if (z17 || z16) {
            j1.u().d().x(y2.USERINFO_BYP_KEY_BUFF_STRING_SYNC, x8.l(hpVar2.toByteArray()));
        }
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        g0.INSTANCE.B(1465L, this.f328136m.f312658d, 1L);
        ma5.g gVarJ = super.j();
        o.f(gVarJ, "run(...)");
        return gVarJ;
    }

    public final String p(hp hpVar) {
        o.g(hpVar, "<this>");
        StringBuilder sb6 = new StringBuilder();
        LinkedList<ip> sync_key_pair_list = hpVar.f400944d;
        o.f(sync_key_pair_list, "sync_key_pair_list");
        for (ip ipVar : sync_key_pair_list) {
            sb6.append(ipVar.f401792d);
            sb6.append("=");
            sb6.append(ipVar.f401793e);
            sb6.append(", ");
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        return string;
    }
}
