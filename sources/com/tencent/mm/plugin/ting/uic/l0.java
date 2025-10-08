package com.tencent.mm.plugin.ting.uic;

import android.os.Bundle;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import f74.v4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/ting/uic/l0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-ting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class l0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        v4.g("onMultiTaskItemClick TingHandleClickTask...", "TingMultiTaskRegisterUIC");
        MultiTaskInfo multiTaskInfo = (MultiTaskInfo) data.getParcelable("tingTaskInfo");
        if (multiTaskInfo == null) {
            multiTaskInfo = new MultiTaskInfo();
        }
        data.remove("tingTaskInfo");
        k0.a(m0.f164817d, multiTaskInfo, null);
        return null;
    }
}
