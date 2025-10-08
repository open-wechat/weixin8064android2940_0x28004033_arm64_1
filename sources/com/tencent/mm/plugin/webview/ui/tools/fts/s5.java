package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public class s5 {

    /* renamed from: e */
    public static s5 f174602e;

    /* renamed from: a */
    public wp4.d f174603a;

    /* renamed from: b */
    public long f174604b;

    /* renamed from: c */
    public boolean f174605c = false;

    /* renamed from: d */
    public boolean f174606d = false;

    public void a(r5 r5Var) {
        if (this.f174606d && this.f174603a != null) {
            com.tencent.mm.sdk.platformtools.m2.j("WebSearchShakeCheckingManager", "startCheck , isInitShake.", null);
            return;
        }
        this.f174606d = true;
        wp4.d dVar = new wp4.d(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f174603a = dVar;
        dVar.b(new q5(this, r5Var));
        boolean z16 = x8.f182599a;
        this.f174604b = SystemClock.elapsedRealtime();
    }
}
