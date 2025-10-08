package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.util.List;
import java.util.Objects;

@ym.c(exportInterface = hx4.z.class)
/* loaded from: classes7.dex */
public final class j6 extends a implements hx4.z {

    /* renamed from: e */
    public LifecycleScope f187572e;

    /* renamed from: f */
    public i6 f187573f;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        LifecycleScope lifecycleScope = this.f187572e;
        if (lifecycleScope != null) {
            lifecycleScope.onDestroy();
        }
        this.f187573f = null;
    }

    @Override // ym.d
    public void P(pb3.o0 pendingData) {
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        i6 i6Var = this.f187573f;
        if (i6Var != null) {
            List list = pendingData.f326468c;
            boolean z16 = !list.isEmpty();
            pb3.k kVar = pb3.k.f326438m;
            List list2 = pendingData.f326469d;
            boolean z17 = list2.contains(kVar) && list2.size() == 1;
            list.size();
            Objects.toString(list2);
            if (z17 || i6Var.f187532a) {
                return;
            }
            i6Var.f187532a = true;
            if (z16) {
            } else {
                ((oh5.n) i6Var.f187533b).getValue();
            }
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187572e = new LifecycleScope("MicroMsg.ChattingScopeComponent", null, 1);
        this.f187573f = new i6(this);
    }

    @Override // hx4.z
    public LifecycleScope z() {
        return this.f187572e;
    }
}
