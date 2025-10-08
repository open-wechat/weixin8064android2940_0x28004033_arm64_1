package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes.dex */
public class m4 implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q5 f172365a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f172366b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f172367c;

    public m4(j4 j4Var, q5 q5Var, String str, Context context) {
        this.f172365a = q5Var;
        this.f172366b = str;
        this.f172367c = context;
    }

    @Override // i40.x
    public void onActivityResult(int i16, int i17, Intent intent) {
        boolean z16;
        if (i16 == 2) {
            q5 q5Var = this.f172365a;
            if (i17 == -1) {
                q5Var.a(null, null);
                z16 = true;
            } else {
                z16 = false;
            }
            com.tencent.mm.game.report.l.c(com.tencent.mm.sdk.platformtools.a3.f181960a, 20, 2001, 3, z16 ? 48 : 56, 0, this.f172366b);
            ((i40.z) this.f172367c).U2(null);
            q5Var.a("cancel", null);
        }
    }
}
