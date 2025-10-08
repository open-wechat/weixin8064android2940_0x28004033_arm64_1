package jq;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Ljq/c1;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-emojisdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class c1 implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public final String f281916d = "MicroMsg.EmojiSyncLoaderIPC_data";

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String str = this.f281916d;
        m2.j(str, "invoke: get data", null);
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            if (rVar != null) {
                rVar.a(bundle2);
                return;
            }
            return;
        }
        int i16 = bundle.getInt("custom_type");
        bundle2.putParcelable("data", k0.f281943q.c(i16));
        m2.j(str, "invoke get data: " + i16, null);
        if (rVar != null) {
            rVar.a(bundle2);
        }
    }
}
