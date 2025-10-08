package ih3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import wq4.ru2;
import wq4.su2;

/* loaded from: classes8.dex */
public class d extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f270054d;

    /* renamed from: e, reason: collision with root package name */
    public final o f270055e;

    /* renamed from: f, reason: collision with root package name */
    public final String f270056f;

    /* renamed from: g, reason: collision with root package name */
    public final String f270057g;

    public d(String str, String str2, String str3, String str4, String str5) {
        this.f270056f = str2;
        this.f270057g = str3;
        l lVar = new l();
        lVar.f66574a = new ru2();
        lVar.f66575b = new su2();
        lVar.f66576c = "/cgi-bin/mmpay-bin/flowdatarechargepreinquery";
        lVar.f66577d = 1555;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f270055e = oVarA;
        ru2 ru2Var = (ru2) oVarA.f66620a.f66594a;
        ru2Var.f409286d = str;
        ru2Var.f409287e = str2;
        ru2Var.f409288f = str3;
        ru2Var.f409289g = str4;
        ru2Var.f409290h = str5;
        ru2Var.f409291i = sf4.f.b().c(str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f270054d = u0Var;
        return dispatch(sVar, this.f270055e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1555;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        this.f270054d.onSceneEnd(i17, i18, str, this);
    }
}
