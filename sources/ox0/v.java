package ox0;

import android.util.Pair;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import io.flutter.embedding.android.KeyboardMap;
import java.util.LinkedList;
import r53.i3;
import wq4.co4;
import wq4.fo4;
import wq4.ka3;
import wq4.la3;

/* loaded from: classes7.dex */
public class v extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f322971d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f322972e;

    /* renamed from: f, reason: collision with root package name */
    public final String f322973f;

    /* renamed from: g, reason: collision with root package name */
    public final int f322974g;

    public v(String str, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ka3();
        lVar.f66575b = new la3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getopenimchatroommemberdetail";
        lVar.f66577d = 942;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f322972e = oVarA;
        this.f322973f = str;
        this.f322974g = i16;
        ka3 ka3Var = (ka3) oVarA.f66620a.f66594a;
        ka3Var.f402999d = str;
        ka3Var.f403000e = i16;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomMemberDetail", "get roomname:%s, version=%d", str, Integer.valueOf(i16));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f322971d = u0Var;
        return dispatch(sVar, this.f322972e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 942;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        Integer numValueOf = Integer.valueOf(i17);
        Integer numValueOf2 = Integer.valueOf(i18);
        int i19 = this.f322974g;
        Integer numValueOf3 = Integer.valueOf(i19);
        String str2 = this.f322973f;
        m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomMemberDetail", "onGYNetEnd : errType : %d, errCode : %d, errMsg : %s, roomname:%s, %d", numValueOf, numValueOf2, str, str2, numValueOf3);
        if (i18 == 0) {
            la3 la3Var = (la3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            com.tencent.mm.storage.e2 e2VarG1 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().g1(str2);
            int i26 = la3Var.f403888d;
            long j16 = i26 & KeyboardMap.kValueMask;
            m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomMemberDetail", "updateMemberDetail svrVer:%d, localVer:%d", Integer.valueOf(i26), Integer.valueOf(i19));
            if (i19 < j16) {
                e2VarG1.c1(la3Var.f403888d);
                co4 co4Var = la3Var.f403889e;
                LinkedList linkedList = co4Var == null ? null : co4Var.f396611d;
                boolean z16 = true;
                Object[] objArr = new Object[1];
                objArr[0] = Integer.valueOf(linkedList == null ? -1 : linkedList.size());
                m2.j("MicroMsg.Openim.NetSceneGetOpenIMChatroomMemberDetail", "updateMemberDetail memInfoList size[%d]", objArr);
                e2VarG1.W0(nt0.w1.s(), vx0.f.a(linkedList), null, null);
                ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().replace(e2VarG1);
                co4 co4Var2 = la3Var.f403889e;
                vx0.h hVar = new vx0.h();
                if (co4Var2 != null) {
                    LinkedList<fo4> linkedList2 = co4Var2.f396611d;
                    o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa();
                    com.tencent.mm.modelavatar.r0 r0VarMa = com.tencent.mm.modelavatar.b1.ma();
                    LinkedList linkedList3 = new LinkedList();
                    LinkedList linkedList4 = new LinkedList();
                    int size = linkedList2 != null ? linkedList2.size() : -1;
                    m2.j("OpenIMChatRoomContactLogic", "updateMemberDetail memInfoList size[%d]", Integer.valueOf(size));
                    if (size >= 0) {
                        hVar.f387070b = size > WXHardCoderJNI.getInstance().getHcUpdateChatroomMemberCount() ? 0 : WXHardCoderJNI.getInstance().startPerformance(WXHardCoderJNI.getInstance().getHcUpdateChatroomEnable(), WXHardCoderJNI.getInstance().getHcUpdateChatroomDelay(), WXHardCoderJNI.getInstance().getHcUpdateChatroomCPU(), WXHardCoderJNI.getInstance().getHcUpdateChatroomIO(), WXHardCoderJNI.getInstance().getHcUpdateChatroomThr() ? rg0.j1.e().c() : 0, WXHardCoderJNI.getInstance().getHcUpdateChatroomTimeout(), 401, WXHardCoderJNI.getInstance().getHcUpdateChatroomAction(), "PerfTrace");
                        for (fo4 fo4Var : linkedList2) {
                            if (co4Var2.f396612e == 0 && !x8.K0(fo4Var.f399248d) && !x8.K0(fo4Var.f399252h)) {
                                com.tencent.mm.modelavatar.q0 q0VarQ0 = r0VarMa.q0(fo4Var.f399248d);
                                if (q0VarQ0 == null) {
                                    q0VarQ0 = new com.tencent.mm.modelavatar.q0();
                                    q0VarQ0.f66410a = fo4Var.f399248d;
                                }
                                String str3 = fo4Var.f399251g;
                                q0VarQ0.f66414e = str3;
                                q0VarQ0.f66413d = fo4Var.f399252h;
                                q0VarQ0.f66411b = 3;
                                q0VarQ0.f66415f = (x8.K0(str3) ? 1 : 0) ^ (z16 ? 1 : 0);
                                linkedList4.add(q0VarQ0);
                            }
                            d3 d3VarN = o3VarFa.n(fo4Var.f399248d, z16);
                            if (d3VarN == null) {
                                m2.e("OpenIMChatRoomContactLogic", "updateMemberDetail memberlist username is null", null);
                            } else {
                                if (d3VarN.t2()) {
                                    d3VarN.U1(fo4Var.f399249e);
                                    linkedList3.add(new Pair(fo4Var.f399248d, d3VarN));
                                }
                                if (!x8.K0(fo4Var.f399254m)) {
                                    d3VarN.V1(fo4Var.f399254m);
                                }
                                if (!x8.K0(fo4Var.f399255n)) {
                                    d3VarN.L1(fo4Var.f399255n);
                                }
                                o3VarFa.l0(d3VarN);
                                if (!x8.K0(fo4Var.f399254m)) {
                                    ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).aa(fo4Var.f399254m, com.tencent.mm.sdk.platformtools.k2.f(a3.f181960a), fo4Var.f399255n, 0);
                                }
                                z16 = true;
                            }
                        }
                        linkedList4.size();
                        linkedList3.size();
                        if (!linkedList4.isEmpty()) {
                            hVar.f387069a |= 1;
                            new e4(rg0.j1.e().a(), (d4) new vx0.a(linkedList4, hVar, r0VarMa), true).c(100L, 100L);
                        }
                        if (!linkedList3.isEmpty()) {
                            hVar.f387069a |= 2;
                            new e4(rg0.j1.e().a(), (d4) new vx0.b(linkedList3, hVar, o3VarFa), true).c(100L, 100L);
                        }
                    }
                }
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f322971d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
