package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import java.security.NoSuchAlgorithmException;
import nt0.y7;

/* loaded from: classes8.dex */
public class e0 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f172804a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f172805b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f172806c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172807d;

    public e0(h0 h0Var, String str, Context context, String str2) {
        this.f172804a = h0Var;
        this.f172805b = str;
        this.f172806c = context;
        this.f172807d = str2;
    }

    @Override // nt0.y7
    public void a(String str, boolean z16) throws NoSuchAlgorithmException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewShrotcutManager", "getContactCallBack, suc = %b", Boolean.valueOf(z16));
        h0 h0Var = this.f172804a;
        String str2 = this.f172805b;
        if (!z16) {
            if (h0Var != null) {
                h0Var.a(str2, false);
                return;
            }
            return;
        }
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str2, true);
        if (d3VarN == null || x8.K0(d3VarN.k2())) {
            if (h0Var != null) {
                h0Var.a(str2, false);
            }
        } else {
            j0.b(this.f172806c, str2, this.f172807d, d3VarN.k2(), h0Var);
        }
    }
}
