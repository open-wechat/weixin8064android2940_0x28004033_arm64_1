package km;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.s1;
import nt0.w1;
import r53.i3;
import wq4.k60;
import wq4.l60;
import wq4.oh5;
import wq4.r94;
import wq4.s94;
import yy0.j1;

/* loaded from: classes4.dex */
public class o extends n1 implements com.tencent.mm.network.l0, ls4.a {

    /* renamed from: d, reason: collision with root package name */
    public u0 f291407d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f291408e;

    /* renamed from: f, reason: collision with root package name */
    public final List f291409f;

    /* renamed from: g, reason: collision with root package name */
    public final List f291410g;

    /* renamed from: h, reason: collision with root package name */
    public final List f291411h;

    /* renamed from: i, reason: collision with root package name */
    public final List f291412i;

    /* renamed from: m, reason: collision with root package name */
    public final List f291413m;

    /* renamed from: n, reason: collision with root package name */
    public final List f291414n;

    /* renamed from: o, reason: collision with root package name */
    public String f291415o;

    /* renamed from: p, reason: collision with root package name */
    public int f291416p = 0;

    public o(String str, List list, String str2, String str3) {
        if (list != null && list.size() > 0) {
        }
        list.size();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new k60();
        lVar.f66575b = new l60();
        lVar.f66576c = "/cgi-bin/micromsg-bin/createchatroom";
        lVar.f66577d = 119;
        lVar.f66578e = 37;
        lVar.f66579f = 1000000037;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f291408e = oVarA;
        k60 k60Var = (k60) oVarA.f66620a.f66594a;
        k60Var.f402924d = j1.i(str);
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str4 = (String) it.next();
            r94 r94Var = new r94();
            r94Var.f408894d = j1.i(str4);
            linkedList.add(r94Var);
        }
        k60Var.f402926f = linkedList;
        k60Var.f402925e = linkedList.size();
        k60Var.f402930m = str2;
        k60Var.f402929i = str3;
        this.f291409f = new LinkedList();
        this.f291410g = new LinkedList();
        this.f291411h = new LinkedList();
        this.f291412i = new LinkedList();
        this.f291413m = new LinkedList();
        this.f291414n = new LinkedList();
        this.f291415o = "";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f291407d = u0Var;
        return dispatch(sVar, this.f291408e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 119;
    }

    @Override // ls4.a
    public ns4.b n(ns4.b bVar) {
        if (!(bVar instanceof ns4.d)) {
            return bVar;
        }
        ns4.d dVar = (ns4.d) bVar;
        dVar.f314064i = this.f291415o;
        dVar.f314057b = this.f291409f;
        dVar.f314063h = this.f291416p;
        dVar.f314056a = this.f291413m;
        dVar.f314058c = this.f291410g;
        dVar.f314059d = this.f291411h;
        dVar.f314061f = new LinkedList();
        dVar.f314060e = this.f291412i;
        dVar.f314062g = this.f291414n;
        return dVar;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.o oVar = this.f291408e;
        l60 l60Var = (l60) oVar.f66621b.f66604a;
        this.f291415o = j1.g(l60Var.f403791i);
        int retCode = oVar.f66621b.getRetCode();
        this.f291416p = l60Var.f403789g;
        LinkedList linkedList = l60Var.f403790h;
        for (int i19 = 0; i19 < linkedList.size(); i19++) {
            int i26 = ((s94) linkedList.get(i19)).f409717e;
            if (i26 == 0) {
                ((LinkedList) this.f291413m).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 3) {
                oh5 oh5Var = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291410g).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 1) {
                oh5 oh5Var2 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291411h).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 2) {
                oh5 oh5Var3 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291409f).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 == 4) {
                oh5 oh5Var4 = ((s94) linkedList.get(i19)).f409716d;
                ((LinkedList) this.f291412i).add(j1.g(((s94) linkedList.get(i19)).f409716d));
            } else if (i26 != 5 && i26 != 6) {
                if (i26 == 10) {
                    oh5 oh5Var5 = ((s94) linkedList.get(i19)).f409716d;
                    ((LinkedList) this.f291414n).add(j1.g(((s94) linkedList.get(i19)).f409716d));
                } else {
                    m2.s("MicroMsg.NetSceneCreateChatRoom", "unknown member status : status = " + i26, null);
                }
            }
        }
        if (!x8.K0(this.f291415o) && retCode == 0) {
            if (!j1.g(l60Var.f403791i).toLowerCase().endsWith("@chatroom") || l60Var.f403789g == 0) {
                m2.e("MicroMsg.NetSceneCreateChatRoom", "CreateChatroom: room:[" + l60Var.f403791i + "] listCnt:" + l60Var.f403789g, null);
            } else {
                d3 d3Var = new d3();
                d3Var.U1(j1.g(l60Var.f403786d));
                d3Var.W1(j1.g(l60Var.f403787e));
                d3Var.X1(j1.g(l60Var.f403788f));
                d3Var.c2(j1.g(l60Var.f403791i));
                o3 o3VarFa = ((u1) ((i3) rg0.j1.s(i3.class))).fa();
                if (!o3VarFa.j0(d3Var.h1())) {
                    o3VarFa.h0(d3Var);
                }
                q0 q0Var = new q0();
                q0Var.f66410a = d3Var.h1();
                q0Var.f66414e = l60Var.f403793n;
                q0Var.f66413d = l60Var.f403794o;
                q0Var.f66411b = 3;
                q0Var.f66415f = 0;
                q0Var.f66418i = -1;
                ((com.tencent.mm.feature.avatar.w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                b1.ma().x0(q0Var);
                ArrayList arrayList = new ArrayList();
                for (int i27 = 0; i27 < linkedList.size(); i27++) {
                    if (((s94) linkedList.get(i27)).f409717e == 0) {
                        d3 d3VarN = o3VarFa.n(j1.g(((s94) linkedList.get(i27)).f409716d), true);
                        if (((int) d3VarN.f61774x2) != 0) {
                            d3VarN.J2();
                            o3VarFa.o0(d3VarN.h1(), d3VarN);
                        } else {
                            s1.G(d3VarN, (s94) linkedList.get(i27));
                            o3VarFa.h0(d3VarN);
                        }
                        arrayList.add(d3VarN.h1());
                    }
                }
                if (!arrayList.contains(w1.s())) {
                    arrayList.add(w1.s());
                    arrayList.contains(w1.s());
                }
                s1.t(d3Var.h1(), arrayList, w1.s());
            }
        }
        this.f291407d.onSceneEnd(i17, i18, str, this);
    }
}
