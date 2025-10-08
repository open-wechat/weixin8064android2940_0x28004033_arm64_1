package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class zk implements nt0.b8 {

    /* renamed from: a */
    public final /* synthetic */ vk f188424a;

    public zk(vk vkVar) {
        this.f188424a = vkVar;
    }

    @Override // nt0.b8
    public void a(String str, long j16) {
        if (com.tencent.mm.storage.d3.y4(((com.tencent.mm.booter.notification.x) nt0.n8.f()).f60610b)) {
            vk vkVar = this.f188424a;
            tw4.e1.J(vkVar.f186947d.g(), false, str, vkVar.f186947d.q().getString(R.string.k_a), vkVar.f186947d.q().getString(R.string.k_8), vkVar.f186947d.q().getString(R.string.k__), new yk(this, j16), null);
        }
    }
}
