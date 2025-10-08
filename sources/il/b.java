package il;

import android.content.Context;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class b extends w implements l {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        a aVarE3 = a.E3();
        aVarE3.getClass();
        boolean zB3 = aVarE3.B3(j1.u().h() + "Basis-1.db");
        StringBuilder sb6 = new StringBuilder("create basisDB result: ");
        sb6.append(zB3);
        m2.j("MicroMsg.BasisDBService", sb6.toString(), null);
    }
}
