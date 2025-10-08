package wy;

import com.tencent.wechat.mm.brand_service.l1;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;
import ox.y1;
import urgen.ur_E2DE.UR_C62C;
import wk5.n0;
import zx.v;

/* loaded from: classes.dex */
public final class k extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f418097d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(a aVar) {
        super(1);
        this.f418097d = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!n0.K(it)) {
            v vVar = (v) this.f418097d;
            vVar.getClass();
            gy.b[] bVarArr = gy.b.f256997d;
            et1.d dVarA = et1.f.B.a();
            String strUR_A5D3 = dVarA != null ? UR_C62C.UR_A5D3(((et1.f) dVarA).getCppPointer(), it) : null;
            if (strUR_A5D3 == null || strUR_A5D3.length() == 0) {
                com.tencent.wechat.aff.brand_service.a.f202667b.d(l1.EcsShareUserNameDecryptFail, 0, "genEncryptUserName empty, userName=".concat(it));
                strUR_A5D3 = "";
            }
            vVar.a(1002, strUR_A5D3);
            y1 y1Var = vVar.f447867b;
            if (y1Var != null) {
                y1Var.c(null);
            }
        }
        return f0.f319900a;
    }
}
