package vz0;

import android.os.Bundle;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;
import rz0.z0;

/* loaded from: classes7.dex */
public abstract class j0 implements h0, u0 {
    @Override // vz0.h0
    public void a(int i16, String str) {
        m2.e("MicroMsg.RefreshTokenListener", "onError : errType = " + i16 + ", errMsg = " + str, null);
    }

    @Override // vz0.h0
    public void b(Bundle bundle) {
        String string = bundle.getString("access_token");
        String string2 = bundle.getString("expires");
        m2.j("MicroMsg.RefreshTokenListener", "onComplete : newToken = " + string + ", expires = " + string2, null);
        if (string2 != null) {
            j1.u().d().w(65832, string2);
        }
        j1.u().d().w(65830, string);
        j1.u().d().w(65831, Long.valueOf(System.currentTimeMillis()));
        j1.d().a(183, this);
        j1.d().g(new z0(2, string));
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 183) {
            return;
        }
        j1.d().s(183, this);
        if (i16 == 0 && i17 == 0) {
            m2.j("MicroMsg.RefreshTokenListener", "update token success", null);
        } else {
            m2.e("MicroMsg.RefreshTokenListener", "update token fail", null);
        }
    }
}
