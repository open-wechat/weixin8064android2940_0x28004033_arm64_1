package com.tencent.mm.ui.chatting;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.component.vk;

/* loaded from: classes7.dex */
public class j4 implements com.tencent.mm.modelbase.e1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f189642a;

    public j4(d4 d4Var) {
        this.f189642a = d4Var;
    }

    @Override // com.tencent.mm.modelbase.e1
    public void a() {
        d4 d4Var = this.f189642a;
        ((com.tencent.mm.modelbase.g1) d4Var.f188438b.b()).reset();
        d4Var.f188454r.d();
        d4Var.f188456t.d();
        com.tencent.mm.sdk.platformtools.f3.b("keep_app_silent");
        d4Var.f188437a.E0(com.tencent.mm.pluginsdk.ui.chat.q4.Error);
        hx4.e2 e2Var = (hx4.e2) d4Var.f188446j.f315255c.a(hx4.e2.class);
        if (e2Var != null) {
            vk vkVar = (vk) e2Var;
            if (vkVar.k0() != null) {
                vkVar.l0().l();
            }
        }
        d4Var.f188446j.f315264l.enableOptionMenu(true);
        d4Var.f188446j.f315264l.enableBackMenu(true);
        co.a.makeText(d4Var.f188446j.g(), d4Var.f188446j.g().getString(R.string.b5c), 0).show();
    }
}
