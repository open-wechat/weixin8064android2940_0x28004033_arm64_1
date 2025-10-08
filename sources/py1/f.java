package py1;

import android.content.Intent;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes11.dex */
public final class f extends k2 {
    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        a3.q();
        o oVar = o.f331843a;
        Intent intent = new Intent();
        intent.setAction("com.tencent.mm.plugin.expt.resource.MMResReporter");
        intent.setPackage(a3.f181961b);
        a3.f181960a.sendBroadcast(intent);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
