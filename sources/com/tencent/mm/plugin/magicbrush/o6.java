package com.tencent.mm.plugin.magicbrush;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/o6;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "mb-impl_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class o6 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        boolean z16;
        Bundle data = (Bundle) obj;
        kotlin.jvm.internal.o.g(data, "data");
        String string = data.getString("pkgId");
        u33.j jVarF = u33.j.f();
        if (jVarF.c(string)) {
            z16 = true;
            jVarF.d(string, "", true, null);
        } else {
            z16 = false;
        }
        return new IPCBoolean(z16);
    }
}
