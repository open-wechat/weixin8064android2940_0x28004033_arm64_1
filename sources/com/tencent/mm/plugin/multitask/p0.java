package com.tencent.mm.plugin.multitask;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/multitask/p0;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class p0 implements com.tencent.mm.ipcinvoker.j {
    public p0() {
        m2.j("MicroMsg.MultiTask.HideMultiTaskUIC", "create add task info", null);
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle != null ? bundle.getString(d4.COL_ID) : null;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt("type")) : null;
        Integer numValueOf2 = bundle != null ? Integer.valueOf(bundle.getInt("event_type")) : null;
        if (string == null || numValueOf == null || numValueOf2 == null) {
            return;
        }
        ah0.v.V(new o0(numValueOf.intValue(), string, numValueOf2.intValue()));
    }
}
