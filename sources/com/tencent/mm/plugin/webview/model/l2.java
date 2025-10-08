package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class l2 implements kb1.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f172940a;

    public l2(u2 u2Var) {
        this.f172940a = u2Var;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList select, int i17, boolean z16) {
        a3 a3Var;
        kotlin.jvm.internal.o.g(select, "select");
        u2 u2Var = this.f172940a;
        if (i16 != 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthDialog.revnListener] REJECT, scope = " + ((String) select.get(0)), null);
            a3 a3Var2 = u2Var.f173067d;
            if (a3Var2 != null) {
                a3Var2.b();
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthMultiAccountMgr", "[OauthDialog.revnListener] ACCEPT, scope = " + ((String) select.get(0)), null);
        if (!x8.L0(select) && (a3Var = u2Var.f173067d) != null) {
            Object obj = select.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            a3Var.f172735h.add((String) obj);
        }
        a3 a3Var3 = u2Var.f173067d;
        if (a3Var3 != null) {
            a3Var3.b();
        }
    }
}
