package vz1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wxmm.v2helper;
import java.util.LinkedList;
import wq4.dd4;
import wq4.dl0;
import wq4.ed4;

/* loaded from: classes13.dex */
public class m4 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f387389d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f387390e;

    /* renamed from: f */
    public final int f387391f;

    /* renamed from: g */
    public final int f387392g;

    /* renamed from: h */
    public final y1 f387393h;

    /* renamed from: i */
    public final LinkedList f387394i;

    /* renamed from: m */
    public final LinkedList f387395m;

    /* renamed from: n */
    public final String f387396n;

    /* renamed from: o */
    public final int f387397o;

    public m4(int i16, LinkedList linkedList, LinkedList linkedList2, int i17) {
        this.f387390e = null;
        if (com.tencent.mm.sdk.platformtools.m2.k()) {
            boolean z16 = x8.f182599a;
            com.tencent.mm.sdk.platformtools.c4.b(true);
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dd4();
        lVar.f66575b = new ed4();
        lVar.f66576c = "/cgi-bin/micromsg-bin/modfavitem";
        lVar.f66577d = v2helper.EMethodSetAgcRxOn;
        lVar.f66578e = 216;
        lVar.f66579f = 1000000216;
        this.f387389d = lVar.a();
        this.f387394i = linkedList2;
        this.f387395m = linkedList;
        this.f387391f = i16;
        this.f387392g = i17;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        LinkedList linkedList = this.f387395m;
        int i16 = this.f387397o;
        if (i16 == 0 && (linkedList == null || linkedList.size() == 0)) {
            return -1;
        }
        com.tencent.mm.modelbase.o oVar = this.f387389d;
        dd4 dd4Var = (dd4) oVar.f66620a.f66594a;
        dd4Var.f397286e = linkedList.size();
        LinkedList linkedList2 = this.f387394i;
        if (linkedList2 != null) {
            dd4Var.f397288g = linkedList2.size();
            dd4Var.f397289h = linkedList2;
        } else {
            dd4Var.f397288g = 0;
            dd4Var.f397289h = new LinkedList();
        }
        String str = this.f387396n;
        if (!x8.K0(str)) {
            dd4Var.f397290i = str;
        }
        dd4Var.f397286e = linkedList.size();
        dd4Var.f397287f = linkedList;
        dd4Var.f397285d = this.f387391f;
        dd4Var.f397291m = i16;
        this.f387390e = u0Var;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return v2helper.EMethodSetAgcRxOn;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 == 4 && i18 != 0) {
            r1.f(10002, i18, str);
        }
        boolean z16 = i18 == 0;
        int i19 = this.f387391f;
        r1.e(i19, i17, i18, z16, 1);
        r1.b();
        this.f387390e.onSceneEnd(i17, i18, str, this);
        o1.f(((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ta().z7(i19));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public m4(int i16, y1 y1Var) {
        dl0 dl0Var = y1Var.field_modItem;
        this(i16, dl0Var.f397414d, dl0Var.f397415e, 1);
        this.f387393h = y1Var;
    }

    public m4(int i16, LinkedList linkedList, LinkedList linkedList2, String str) {
        this(i16, linkedList, linkedList2, 0);
        this.f387396n = str;
    }

    public m4(int i16, LinkedList linkedList, LinkedList linkedList2, String str, int i17) {
        this(i16, linkedList, linkedList2, 0);
        this.f387396n = str;
        this.f387397o = i17;
    }
}
