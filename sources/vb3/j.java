package vb3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import java.util.LinkedList;
import wq4.r60;
import wq4.rv3;
import wq4.s60;

/* loaded from: classes10.dex */
public class j extends n1 implements l0 {

    /* renamed from: d */
    public final o f380858d;

    /* renamed from: e */
    public u0 f380859e;

    /* renamed from: f */
    public String f380860f;

    public j(String str, String str2, String str3, rv3 rv3Var, int i16, LinkedList linkedList, String str4, String str5) {
        l lVar = new l();
        lVar.f66574a = new r60();
        lVar.f66575b = new s60();
        lVar.f66576c = "/cgi-bin/micromsg-bin/createpoi";
        lVar.f66577d = a71.c.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f380858d = oVarA;
        str4 = str4 == null ? "" : str4;
        str5 = str5 == null ? "" : str5;
        r60 r60Var = (r60) oVarA.f66620a.f66594a;
        r60Var.f408783d = str;
        r60Var.f408784e = str2;
        r60Var.f408786g = rv3Var;
        r60Var.f408787h = i16;
        if (linkedList != null) {
            r60Var.f408788i = linkedList;
        }
        r60Var.f408789m = str4;
        r60Var.f408790n = str5;
        r60Var.f408785f = str3;
        float f16 = rv3Var.f409328e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f380859e = u0Var;
        return dispatch(sVar, this.f380858d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return a71.c.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        n nVar = this.f380858d.f66621b;
        s60 s60Var = (s60) nVar.f66604a;
        if (nVar.getRetCode() != 0) {
            this.f380859e.onSceneEnd(i17, i18, str, this);
        } else {
            this.f380860f = s60Var.f409622d;
            this.f380859e.onSceneEnd(i17, i18, str, this);
        }
    }
}
