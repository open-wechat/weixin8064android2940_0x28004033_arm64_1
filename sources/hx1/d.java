package hx1;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.pm3;

/* loaded from: classes13.dex */
public class d implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        b bVarA;
        Bundle bundle = (Bundle) obj;
        if (bundle != null) {
            try {
                byte[] byteArray = bundle.getByteArray("key_hell_msg");
                if (byteArray != null) {
                    pm3 pm3Var = new pm3();
                    pm3Var.parseFrom(byteArray);
                    bVarA = f.a(pm3Var);
                } else {
                    bVarA = null;
                }
                if (bVarA != null) {
                    e eVarA = e.a();
                    eVarA.getClass();
                    if (a3.q() || !eVarA.b()) {
                        eVarA.f265560a.b(bVarA);
                    } else {
                        eVarA.c(bVarA);
                    }
                    m2.j("MicroMsg.CallMsgToMainProcess", "other process msg send type = [%d]", Integer.valueOf(bVarA.f265554a));
                }
            } catch (Exception unused) {
                m2.e("MicroMsg.CallMsgToMainProcess", "get other process hellMsg err", null);
            }
        }
        return null;
    }
}
