package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/pluginsdk/ui/tools/g5;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "feature-attachment_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class g5 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null || !kotlin.jvm.internal.o.b(z9.f182649a, com.tencent.mm.ipcinvoker.y.a())) {
            return new IPCString("");
        }
        bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
        String str = iPCString.f64406d;
        ((as.a) vVar).getClass();
        return new IPCString(f.f(str, 0));
    }
}
