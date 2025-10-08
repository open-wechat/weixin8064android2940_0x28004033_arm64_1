package bx0;

import android.text.TextUtils;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import rg0.j1;
import wq4.y93;
import wq4.z93;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f18610f = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public final o f18611d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f18612e;

    public a() {
        this.f18611d = null;
        l lVar = new l();
        lVar.f66577d = 6238;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getnetworkinfo";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66585l = 0;
        lVar.f66587n = null;
        lVar.f66574a = new y93();
        lVar.f66575b = new z93();
        lVar.f66587n = null;
        this.f18611d = lVar.a();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f18612e = u0Var;
        o oVar = this.f18611d;
        y93 y93Var = (y93) oVar.f66620a.f66594a;
        try {
            String[] strArrE0 = j1.n().f345592b.f66669d.E0("newdns");
            if (strArrE0 == null || strArrE0.length != 3) {
                y93Var.f415008d = "";
                y93Var.f415009e = "";
                y93Var.f415010f = "";
            } else {
                y93Var.f415008d = TextUtils.isEmpty(strArrE0[0]) ? "" : strArrE0[0];
                y93Var.f415009e = TextUtils.isEmpty(strArrE0[1]) ? "" : strArrE0[1];
                y93Var.f415010f = TextUtils.isEmpty(strArrE0[2]) ? "" : strArrE0[2];
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.MMNetIdRequest", e16.getLocalizedMessage(), null);
            y93Var.f415008d = "";
            y93Var.f415009e = "";
            y93Var.f415010f = "";
        }
        f18610f.set(true);
        m2.j("MicroMsg.MMNetIdRequest", "net id from newdns " + y93Var.f415008d + " client ip " + y93Var.f415010f, null);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 6238;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.MMNetIdRequest", "ErrType:" + i17 + "   errCode:" + i18 + " error msg " + str, null);
        f18610f.set(false);
        if (i18 == 0 && i17 == 0) {
            z93 z93Var = (z93) ((o) v0Var).f66621b.f66604a;
            try {
                s sVar = j1.n().f345592b.f66669d;
                if (sVar != null && z93Var != null) {
                    sVar.h1(z93Var.f415850d, String.valueOf(z93Var.f415852f), z93Var.f415853g);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.MMNetIdRequest", e16.getLocalizedMessage(), null);
            }
        }
        this.f18612e.onSceneEnd(i17, i18, str, this);
    }
}
