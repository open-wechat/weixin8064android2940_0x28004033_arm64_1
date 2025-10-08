package t54;

import android.util.Base64;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.TextStatePublishExtInfoSizeStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigStatusDeleteBusiBuf;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigStatusSetBusiBufMaxByteSize;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusBusiBufSwitch;
import com.tencent.mm.repairer.config.textstatus.RepairerConfigTextStatusPostError;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import e64.g2;
import e64.h2;
import e64.j0;
import e64.o0;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oh5.f0;
import p64.f1;
import ph5.n0;
import rg0.j1;
import s44.r1;
import v55.c1;
import wk5.i0;

/* loaded from: classes10.dex */
public final class b extends n1 implements l0 {

    /* renamed from: d */
    public final g2 f361600d;

    /* renamed from: e */
    public u0 f361601e;

    /* renamed from: f */
    public final com.tencent.mm.modelbase.o f361602f;

    /* renamed from: g */
    public e64.p f361603g;

    /* renamed from: h */
    public String f361604h = "";

    public b(g2 g2Var) {
        Long lValueOf;
        Long lValueOf2;
        String str;
        e64.b0 b0Var;
        e64.b0 b0Var2;
        o0 o0Var;
        LinkedList linkedList;
        e64.b0 b0Var3;
        e64.b0 b0Var4;
        o0 o0Var2;
        e64.c0 c0Var;
        LinkedList linkedList2;
        e64.b0 b0Var5;
        e64.b0 b0Var6;
        e64.b0 b0Var7;
        e64.b0 b0Var8;
        e64.b0 b0Var9;
        o0 o0Var3;
        LinkedList linkedList3;
        j0 j0Var;
        e64.b0 b0Var10;
        e64.b0 b0Var11;
        o0 o0Var4;
        LinkedList linkedList4;
        j0 j0Var2;
        String str2;
        e64.b0 b0Var12;
        o0 o0Var5;
        e64.c0 c0Var2;
        LinkedList linkedList5;
        j0 j0Var3;
        String str3;
        this.f361600d = g2Var;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5293;
        lVar.f66576c = "/cgi-bin/micromsg-bin/modtextstatus";
        lVar.f66574a = new e64.o();
        lVar.f66575b = new e64.p();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f361602f = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.ModTextStatusReq");
        e64.o oVar = (e64.o) fVar;
        int iC = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().c(new RepairerConfigStatusSetBusiBufMaxByteSize());
        boolean z16 = c1.f378898a.g(new RepairerConfigTextStatusBusiBufSwitch()) == 1;
        boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().c(new RepairerConfigStatusDeleteBusiBuf()) == 1;
        if (g2Var == null || (b0Var12 = g2Var.f219105d) == null || (o0Var5 = b0Var12.f219018g) == null || (c0Var2 = o0Var5.f219271o) == null || (linkedList5 = c0Var2.f219052m) == null || (j0Var3 = (j0) n0.Y(linkedList5, 0)) == null || (str3 = j0Var3.f219191f) == null) {
            lValueOf = null;
        } else {
            kotlin.jvm.internal.o.f(str3.getBytes(wk5.c.f393260a), "getBytes(...)");
            lValueOf = Long.valueOf(r11.length);
        }
        if (g2Var == null || (b0Var11 = g2Var.f219105d) == null || (o0Var4 = b0Var11.f219018g) == null || (linkedList4 = o0Var4.f219266g) == null || (j0Var2 = (j0) n0.Y(linkedList4, 0)) == null || (str2 = j0Var2.f219191f) == null) {
            lValueOf2 = null;
        } else {
            kotlin.jvm.internal.o.f(str2.getBytes(wk5.c.f393260a), "getBytes(...)");
            lValueOf2 = Long.valueOf(r12.length);
        }
        byte[] bArrEncode = Base64.encode((g2Var == null || (b0Var10 = g2Var.f219105d) == null) ? null : b0Var10.toByteArray(), 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        String str4 = new String(bArrEncode, UTF_8);
        Charset charset = wk5.c.f393260a;
        byte[] bytes = str4.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        long length = bytes.length;
        if (length >= iC || z17 || z16) {
            if (g2Var != null && (b0Var4 = g2Var.f219105d) != null && (o0Var2 = b0Var4.f219018g) != null && (c0Var = o0Var2.f219271o) != null && (linkedList2 = c0Var.f219052m) != null) {
                L(linkedList2);
            }
            byte[] bArrEncode2 = Base64.encode((g2Var == null || (b0Var3 = g2Var.f219105d) == null) ? null : b0Var3.toByteArray(), 2);
            kotlin.jvm.internal.o.f(bArrEncode2, "encode(...)");
            Charset UTF_82 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_82, "UTF_8");
            str = "";
            String str5 = new String(bArrEncode2, UTF_82);
            byte[] bytes2 = str5.getBytes(charset);
            kotlin.jvm.internal.o.f(bytes2, "getBytes(...)");
            if (bytes2.length >= iC || z17 || z16) {
                if (g2Var != null && (b0Var2 = g2Var.f219105d) != null && (o0Var = b0Var2.f219018g) != null && (linkedList = o0Var.f219266g) != null) {
                    L(linkedList);
                }
                byte[] bArrEncode3 = Base64.encode((g2Var == null || (b0Var = g2Var.f219105d) == null) ? null : b0Var.toByteArray(), 2);
                kotlin.jvm.internal.o.f(bArrEncode3, "encode(...)");
                Charset UTF_83 = StandardCharsets.UTF_8;
                kotlin.jvm.internal.o.f(UTF_83, "UTF_8");
                str4 = new String(bArrEncode3, UTF_83);
            } else {
                str4 = str5;
            }
        } else {
            str = "";
        }
        byte[] bytes3 = str4.getBytes(charset);
        kotlin.jvm.internal.o.f(bytes3, "getBytes(...)");
        long length2 = bytes3.length;
        String str6 = (g2Var == null || (b0Var9 = g2Var.f219105d) == null || (o0Var3 = b0Var9.f219018g) == null || (linkedList3 = o0Var3.f219266g) == null || (j0Var = (j0) n0.Y(linkedList3, 0)) == null) ? null : j0Var.f219189d;
        Long lValueOf3 = Long.valueOf(length);
        Long lValueOf4 = Long.valueOf(length2);
        TextStatePublishExtInfoSizeStruct textStatePublishExtInfoSizeStruct = new TextStatePublishExtInfoSizeStruct();
        textStatePublishExtInfoSizeStruct.f58219d = lValueOf3 != null ? lValueOf3.longValue() : 0L;
        textStatePublishExtInfoSizeStruct.f58220e = lValueOf4 != null ? lValueOf4.longValue() : 0L;
        textStatePublishExtInfoSizeStruct.f58222g = lValueOf != null ? lValueOf.longValue() : 0L;
        textStatePublishExtInfoSizeStruct.f58223h = lValueOf2 != null ? lValueOf2.longValue() : 0L;
        textStatePublishExtInfoSizeStruct.f58221f = textStatePublishExtInfoSizeStruct.b("StatusJumpInfoType", str6 == null ? str : str6, true);
        String strN = textStatePublishExtInfoSizeStruct.n();
        kotlin.jvm.internal.o.f(strN, "toShowString(...)");
        m2.j("MicroMsg.TextStatus.tsReport", "report%s %s", 29359, i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false));
        oVar.f219258d = str4;
        Integer numValueOf = (g2Var == null || (b0Var8 = g2Var.f219105d) == null) ? null : Integer.valueOf(b0Var8.f219023o);
        if ((numValueOf == null || numValueOf.intValue() != 2) && (numValueOf == null || numValueOf.intValue() != 1)) {
            if (numValueOf != null && numValueOf.intValue() == 3) {
                oVar.f219262h = g2Var.f219119u;
            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                oVar.f219259e = g2Var.f219106e;
            }
        }
        oVar.f219260f = g2Var != null ? g2Var.f219116r : null;
        oVar.f219261g = g2Var != null ? g2Var.f219118t : 0L;
        StringBuilder sb6 = new StringBuilder("rowId:");
        sb6.append(g2Var != null ? Long.valueOf(g2Var.f219112n) : null);
        sb6.append(" text:");
        sb6.append(x8.G1((g2Var == null || (b0Var7 = g2Var.f219105d) == null) ? null : b0Var7.f219014J));
        sb6.append(" statusId:");
        sb6.append(oVar.f219260f);
        sb6.append(" option:");
        sb6.append((g2Var == null || (b0Var6 = g2Var.f219105d) == null) ? null : Long.valueOf(b0Var6.f219029u));
        sb6.append(" request.mod_status_option = :");
        sb6.append(oVar.f219261g);
        sb6.append(" extInfo:");
        sb6.append((g2Var == null || (b0Var5 = g2Var.f219105d) == null) ? null : p64.l.a(b0Var5));
        m2.j("MicroMsg.TextStatus.NetSceneModTextStatus", sb6.toString(), null);
    }

    public final void K(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) it.next();
                if (s44.e.d(j0Var.f219189d) && x8.K0(j0Var.f219191f)) {
                    j0Var.f219191f = this.f361604h;
                    m2.j("MicroMsg.TextStatus.NetSceneModTextStatus", "addBusiBuf: " + this.f361604h.length(), null);
                }
            }
        }
    }

    public final void L(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                j0 j0Var = (j0) it.next();
                if (s44.e.d(j0Var.f219189d) && !x8.K0(j0Var.f219191f)) {
                    String busiBuf = j0Var.f219191f;
                    kotlin.jvm.internal.o.f(busiBuf, "busiBuf");
                    this.f361604h = busiBuf;
                    j0Var.f219191f = "";
                    m2.j("MicroMsg.TextStatus.NetSceneModTextStatus", "clearBusiBuf: " + this.f361604h.length(), null);
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        boolean z16;
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f361601e = callback;
        SimpleDateFormat simpleDateFormat = r1.f351856a;
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        if ((i16 == 788529167 || i16 == 788529166) || vs4.c.a()) {
            z16 = c1.f378898a.g(new RepairerConfigTextStatusPostError()) == 1;
            m2.j("MicroMsg.TextStatus.TextStatusSwitch", "isPostForceError: result:%s", Boolean.valueOf(z16));
        } else {
            z16 = false;
        }
        if (!z16) {
            return dispatch(dispatcher, this.f361602f, this);
        }
        onGYNetEnd(5293, -1, -1, "", this.f361602f, null);
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5293;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        e64.r rVar;
        Object[] objArr;
        f0 f0Var;
        String str2;
        e64.c0 c0Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneModTextStatus", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            com.tencent.mm.protobuf.f fVar = this.f361602f.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.ModTextStatusResp");
            e64.p pVar = (e64.p) fVar;
            this.f361603g = pVar;
            String str3 = pVar.f219283d;
            String str4 = pVar.f219284e;
            boolean z16 = true;
            if (!(str3 == null || str3.length() == 0)) {
                if (str4 != null && str4.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    e64.b0 b0Var = new e64.b0();
                    b0Var.parseFrom(Base64.decode(pVar.f219284e, 0));
                    o0 o0Var = b0Var.f219018g;
                    if (o0Var != null && (linkedList2 = o0Var.f219266g) != null) {
                        K(linkedList2);
                    }
                    o0 o0Var2 = b0Var.f219018g;
                    if (o0Var2 != null && (c0Var = o0Var2.f219271o) != null && (linkedList = c0Var.f219052m) != null) {
                        K(linkedList);
                    }
                    e64.p pVar2 = this.f361603g;
                    if (pVar2 == null || (str2 = pVar2.f219285f) == null) {
                        rVar = null;
                    } else {
                        com.tencent.mm.protobuf.f from = new e64.r().parseFrom(Base64.decode(str2, 0));
                        kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.PrivateInfo");
                        rVar = (e64.r) from;
                    }
                    r44.f0 f0Var2 = r44.f0.f341985a;
                    String strA = f1.a();
                    kotlin.jvm.internal.o.d(str3);
                    r44.b.p(f0Var2, strA, str3, b0Var, 4, null, 0L, 0.0f, null, rVar, false, 752, null);
                    g2 g2Var = this.f361600d;
                    if (g2Var != null) {
                        String str5 = g2Var.f219115q;
                        o0 o0Var3 = b0Var.f219018g;
                        String str6 = o0Var3 != null ? o0Var3.f219263d : null;
                        if (str6 == null) {
                            str6 = "";
                        }
                        String str7 = pVar.f219283d;
                        if (str5 != null) {
                            ((so3.r) ((qr.c1) bv4.n0.c(qr.c1.class))).fa(8, "StatusTextPost_".concat(str5), h2.class, new f64.l(str5, 1L, str6, str7));
                            f0Var = f0.f319900a;
                        } else {
                            f0Var = null;
                        }
                        if (f0Var == null) {
                            objArr = null;
                            m2.j("MicroMsg.TextStatus.tsReport", "postReport: cliPostID is null", null);
                        } else {
                            objArr = null;
                        }
                        d64.j.f208434a.e(g2Var.f219105d.f219025q);
                    } else {
                        objArr = null;
                    }
                    if (g2Var == null) {
                        m2.s("MicroMsg.TextStatus.NetSceneModTextStatus", "onSceneEnd mod statusId:" + pVar.f219283d + ", this is deleted", objArr);
                    }
                }
            }
        }
        u0 u0Var = this.f361601e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
