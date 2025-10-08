package com.tencent.mm.plugin.biz;

import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;
import rg0.j1;
import rj1.f0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/biz/s;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-biz_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
final class s implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        ((f0) ((sj1.u) j1.s(sj1.u.class))).L(a3.f181960a, new r(callback));
    }
}
