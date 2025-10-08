package dh1;

import android.os.Bundle;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i40.g0;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Ldh1/b;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class b implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle data = (Bundle) obj;
        o.g(data, "data");
        String string = data.getString("query", "");
        o.f(string, "getString(...)");
        ch1.b.f23801a = string;
        Bundle bundle = new Bundle();
        bundle.putString("appId", "wxalitee65dc317cc6dc1cf679d2f77cd6030be");
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, data.getString("pagePath", "pages/roam-main"));
        bundle.putString("query", ch1.b.f23801a);
        m2.j("MicroMsg.RoamBackupLiteAppManager", "try start LiteApp, page:" + bundle.getString(ConstantsKinda.INTENT_LITEAPP_PATH, "") + ", query:" + ch1.b.f23801a, null);
        ((i) ((g0) n0.c(g0.class))).ae(a3.f181960a, bundle, true, true, new ch1.a());
        return new IPCVoid();
    }
}
