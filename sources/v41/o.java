package v41;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lv41/o;", "Lcom/tencent/mm/ipcinvoker/i;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class o implements com.tencent.mm.ipcinvoker.i<Bundle, IPCInteger> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            if (rVar != null) {
                rVar.a(new IPCInteger(0));
            }
        } else {
            int iA = vt0.d.a(bundle.getString("KEY_CHAT_TOOL_ROOM", ""));
            if (rVar != null) {
                rVar.a(new IPCInteger(iA));
            }
        }
    }
}
