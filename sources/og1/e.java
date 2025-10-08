package og1;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import tq4.bi;
import wq4.h13;
import wq4.i13;

/* loaded from: classes2.dex */
public class e extends n1 implements l0 {

    /* renamed from: d */
    public u0 f319473d;

    /* renamed from: e */
    public final o f319474e;

    /* renamed from: f */
    public final String f319475f;

    /* renamed from: g */
    public byte[] f319476g;

    public e(String str) {
        l lVar = new l();
        lVar.f66574a = new h13();
        lVar.f66575b = new i13();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getbakchatkey";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66577d = 596;
        o oVarA = lVar.a();
        this.f319474e = oVarA;
        h13 h13Var = (h13) oVarA.f66620a.f66594a;
        h13Var.f400455d = str;
        bi.a();
        h13Var.f400456e = 199;
        this.f319475f = str;
        m2.j("MicroMsg.NetSceneGetBakchatkey", "init id:%s, ver:0x%x", h13Var.f400455d, 199);
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        super.cancel();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f319473d = u0Var;
        return dispatch(sVar, this.f319474e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 596;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetBakchatkey", "errType %d,  errCode %d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (i17 == 0 && i18 == 0) {
            byte[] bArr2 = ((i13) this.f319474e.f66621b.f66604a).f401249d.f405660f.f181696a;
            this.f319476g = bArr2;
            Object[] objArr = new Object[2];
            objArr[0] = this.f319475f;
            objArr[1] = Integer.valueOf(bArr2 == null ? 0 : bArr2.length);
            m2.j("MicroMsg.NetSceneGetBakchatkey", "id:%s,  key len:%d", objArr);
            byte[] bArr3 = this.f319476g;
            if (bArr3 != null) {
                String str2 = "";
                for (byte b16 : bArr3) {
                    str2 = str2 + Integer.toHexString(b16 & 255) + " ";
                }
                m2.j("MicroMsg.NetSceneGetBakchatkey", "dump bakchat: %s", str2);
            }
        }
        this.f319473d.onSceneEnd(i17, i18, str, this);
    }
}
