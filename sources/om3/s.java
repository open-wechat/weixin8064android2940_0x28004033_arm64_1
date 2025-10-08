package om3;

import android.content.SharedPreferences;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/s;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Landroid/os/Bundle;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class s implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String string;
        String string2;
        m2.j("MicroMsg.Rtos.IPCSyncInvokeTask_GetBindInfo", "invoke GetBindInfo", null);
        sm3.l lVar = (sm3.l) ((mm3.e) n0.c(mm3.e.class));
        SharedPreferences sharedPreferences = lVar.f357506d;
        String str = "";
        if (sharedPreferences == null || (string = sharedPreferences.getString(TPDownloadProxyEnum.USER_MAC, "")) == null) {
            string = "";
        }
        SharedPreferences sharedPreferences2 = lVar.f357506d;
        if (sharedPreferences2 != null && (string2 = sharedPreferences2.getString(d4.COL_USERNAME, "")) != null) {
            str = string2;
        }
        Bundle bundle = new Bundle();
        bundle.putString(TPDownloadProxyEnum.USER_MAC, string);
        bundle.putString(d4.COL_USERNAME, str);
        return bundle;
    }
}
