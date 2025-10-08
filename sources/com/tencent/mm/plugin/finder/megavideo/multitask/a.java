package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/megavideo/multitask/a;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class a implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        if (bundle == null) {
            return new Bundle();
        }
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) bundle.getParcelable("multiTaskInfo");
        if (multiTaskInfo == null) {
            multiTaskInfo = new MultiTaskInfo();
        }
        return h.B.a(multiTaskInfo, bundle.getBoolean("isFromMultiTask"));
    }
}
