package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/multitask/i0;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class i0 implements com.tencent.mm.ipcinvoker.k0 {
    public i0() {
        m2.j("MicroMsg.MultiTask.GetTaskInfo", "create has task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String string;
        Bundle bundle = (Bundle) obj;
        if (bundle == null || (string = bundle.getString(d4.COL_ID)) == null) {
            string = "";
        }
        return new IPCBoolean(((i1) bv4.n0.c(i1.class)).Ma(string, bundle != null ? bundle.getInt("type") : 0));
    }
}
