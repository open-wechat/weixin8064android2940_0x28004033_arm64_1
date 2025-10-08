package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/multitask/j;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class j implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) data.getParcelable("multiTaskInfo");
        if (multiTaskInfo == null) {
            multiTaskInfo = new MultiTaskInfo();
        }
        data.remove("multiTaskInfo");
        n.A.b(multiTaskInfo, data, data.getBoolean("megavideo_openFormMultiTask"), null);
        return null;
    }
}
