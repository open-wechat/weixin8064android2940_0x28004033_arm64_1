package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/multitask/h0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class h0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String string;
        Bundle bundle = (Bundle) obj;
        if (bundle == null || (string = bundle.getString(d4.COL_ID)) == null) {
            string = "";
        }
        return ((i1) bv4.n0.c(i1.class)).ya(string, bundle != null ? bundle.getInt("type") : 0);
    }
}
