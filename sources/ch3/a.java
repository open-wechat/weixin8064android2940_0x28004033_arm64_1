package ch3;

import bv4.n0;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelavatar.q0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import rt.a0;
import wq4.n65;
import wq4.o65;
import wq4.p65;

/* loaded from: classes8.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f23808d;

    /* renamed from: e, reason: collision with root package name */
    public final float f23809e;

    /* renamed from: f, reason: collision with root package name */
    public final float f23810f;

    /* renamed from: g, reason: collision with root package name */
    public final int f23811g;

    /* renamed from: h, reason: collision with root package name */
    public final int f23812h;

    /* renamed from: i, reason: collision with root package name */
    public final String f23813i;

    /* renamed from: m, reason: collision with root package name */
    public final String f23814m;

    /* renamed from: n, reason: collision with root package name */
    public u0 f23815n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f23816o;

    public a(int i16, float f16, float f17, int i17, int i18, String macAddr, String cellId) {
        kotlin.jvm.internal.o.g(macAddr, "macAddr");
        kotlin.jvm.internal.o.g(cellId, "cellId");
        this.f23808d = i16;
        this.f23809e = f16;
        this.f23810f = f17;
        this.f23811g = i17;
        this.f23812h = i18;
        this.f23813i = macAddr;
        this.f23814m = cellId;
        if (i16 == 0) {
            m2.e("MicroMsg.NetSceneRadarSearch", "opcode is wrong!", null);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f23815n = callback;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o65();
        lVar.f66575b = new p65();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmradarsearch";
        lVar.f66577d = 425;
        lVar.f66578e = 209;
        lVar.f66579f = 1000000209;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f23816o = oVarA;
        com.tencent.mm.protobuf.f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.RadarSearchRequest");
        o65 o65Var = (o65) fVar;
        o65Var.f406344d = this.f23808d;
        o65Var.f406349i = this.f23814m;
        o65Var.f406350m = this.f23812h;
        o65Var.f406346f = this.f23809e;
        o65Var.f406345e = this.f23810f;
        o65Var.f406348h = this.f23813i;
        o65Var.f406347g = this.f23811g;
        return dispatch(dispatcher, this.f23816o, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 425;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        LinkedList<n65> linkedList;
        if (this.f23808d == 1 && i17 == 0) {
            ArrayList arrayList = new ArrayList();
            com.tencent.mm.modelbase.o oVar = this.f23816o;
            Object obj = oVar != null ? oVar.f66621b.f66604a : null;
            p65 p65Var = obj instanceof p65 ? (p65) obj : null;
            if (p65Var != null && (linkedList = p65Var.f407157g) != null) {
                for (n65 n65Var : linkedList) {
                    q0 q0Var = new q0();
                    kotlin.jvm.internal.o.d(n65Var);
                    String str2 = n65Var.f405437d;
                    if (str2 == null && (str2 = n65Var.f405441h) == null) {
                        str2 = "";
                    }
                    q0Var.f66410a = str2;
                    q0Var.f66413d = n65Var.f405440g;
                    q0Var.f66415f = 1;
                    arrayList.add(q0Var);
                }
            }
            ((com.tencent.mm.feature.avatar.w) ((a0) n0.c(a0.class))).getClass();
            b1.ma().e0(arrayList);
        }
        u0 u0Var = this.f23815n;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
