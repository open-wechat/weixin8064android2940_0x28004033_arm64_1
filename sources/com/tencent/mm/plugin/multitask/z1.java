package com.tencent.mm.plugin.multitask;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.multitask.ui.floatball.MultiTaskNewFloatBallView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/multitask/z1;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-multitask_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
final class z1 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        MultiTaskNewFloatBallView multiTaskNewFloatBallView;
        u83.t tVar;
        s1.f141691d.a();
        l93.d dVar = l93.t.f296880o.a().f296882d;
        return new IPCBoolean((dVar == null || (multiTaskNewFloatBallView = dVar.f296846a) == null || (tVar = multiTaskNewFloatBallView.f141728g) == null || (!tVar.e() && !tVar.d())) ? false : true);
    }
}
