package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.sdk.coroutines.LifecycleScope;

@ym.c(exportInterface = hx4.z.class)
/* loaded from: classes7.dex */
public final class je extends a implements hx4.z {

    /* renamed from: e, reason: collision with root package name */
    public LifecycleScope f187614e;

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void G() {
        LifecycleScope lifecycleScope = this.f187614e;
        if (lifecycleScope != null) {
            lifecycleScope.onDestroy();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        this.f187614e = new LifecycleScope("MicroMsg.MvvmChatLoadScopeComponent", null, 1);
    }

    @Override // hx4.z
    public LifecycleScope z() {
        return this.f187614e;
    }
}
