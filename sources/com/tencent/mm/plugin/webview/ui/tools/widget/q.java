package com.tencent.mm.plugin.webview.ui.tools.widget;

import java.util.HashMap;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vk4.m0 f177334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f177335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.core.q0 f177336f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(vk4.m0 m0Var, di5.l lVar, com.tencent.mm.plugin.webview.core.q0 q0Var) {
        super(1);
        this.f177334d = m0Var;
        this.f177335e = lVar;
        this.f177336f = q0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String username = (String) obj;
        kotlin.jvm.internal.o.g(username, "username");
        vk4.m0 m0Var = this.f177334d;
        m0Var.f384069b = 3;
        HashMap map = new HashMap();
        map.put("sourUserName", username);
        m0Var.f384068a = username;
        di5.l lVar = this.f177335e;
        if (lVar != null) {
            lVar.invoke(username);
        } else {
            gj4.m mVarG0 = this.f177336f.g0();
            if (mVarG0 != null) {
                mVarG0.i("sendAppMessage", true);
                mVarG0.h0(map, 2);
            }
        }
        return oh5.f0.f319900a;
    }
}
