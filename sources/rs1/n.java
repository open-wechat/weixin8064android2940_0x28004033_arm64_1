package rs1;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.plugin.downloader.model.m0;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lrs1/n;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-downloader_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class n implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16;
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        String string = data.getString("appid");
        Bundle bundle = new Bundle();
        if (string == null || string.length() == 0) {
            bundle.putBoolean("isDownloaded", false);
        } else {
            os1.a aVarD = m0.d(string);
            if (aVarD != null && ((i16 = aVarD.field_status) == 3 || i16 == 2 || i16 == 1)) {
                bundle.putBoolean("isDownloaded", true);
            }
        }
        return bundle;
    }
}
