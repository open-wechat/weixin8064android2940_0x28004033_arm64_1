package pu4;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sticker.loader.StickerLoadInfo;
import java.util.LinkedList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lpu4/l;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-sticker_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("MicroMsg.IPCStickerTask", "invoke: ", null);
        StickerLoadInfo stickerLoadInfo = (StickerLoadInfo) data.getParcelable("load_info");
        Bundle bundle = new Bundle();
        if (stickerLoadInfo == null) {
            bundle.putBoolean("task_result", false);
            if (rVar != null) {
                rVar.a(bundle);
                return;
            }
            return;
        }
        i iVar = i.f330806a;
        k kVar = new k(bundle, rVar);
        m2.j("MicroMsg.StickerFileManager", "loadFromRemote: " + stickerLoadInfo.a(), null);
        o qVar = stickerLoadInfo.f183205d == 1 ? new q(stickerLoadInfo) : new e(stickerLoadInfo);
        LinkedList linkedList = qVar.f330819g;
        if (!linkedList.contains(kVar)) {
            linkedList.add(kVar);
        }
        i.f330813h.put(stickerLoadInfo.a(), qVar);
        i.f330812g.a(qVar);
    }
}
