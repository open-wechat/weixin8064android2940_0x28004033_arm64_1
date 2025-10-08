package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes13.dex */
public class i9 {

    /* renamed from: a, reason: collision with root package name */
    public final String f69602a;

    /* renamed from: b, reason: collision with root package name */
    public final String f69603b;

    /* renamed from: c, reason: collision with root package name */
    public final String f69604c;

    /* renamed from: d, reason: collision with root package name */
    public final h9 f69605d;

    /* renamed from: e, reason: collision with root package name */
    public String f69606e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f69607f = false;

    public i9(h9 h9Var, String str, String str2, String str3) {
        this.f69602a = "";
        this.f69603b = "";
        this.f69604c = "";
        this.f69603b = str;
        this.f69602a = str3;
        this.f69604c = str2;
        this.f69605d = h9Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(com.tencent.mm.ui.MMActivity r8, int r9, int r10, java.lang.String r11, com.tencent.mm.modelbase.n1 r12) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.i9.a(com.tencent.mm.ui.MMActivity, int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    public void b(MMActivity mMActivity) {
        String str = this.f69602a;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = this.f69603b;
        }
        com.tencent.mm.modelsimple.v0 v0Var = new com.tencent.mm.modelsimple.v0(str, this.f69604c, 0, "", "", "", 0, "", false, true);
        rg0.j1.d().g(v0Var);
        this.f69605d.a(tw4.e1.P(mMActivity, mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.gic), true, true, new c9(this, v0Var)));
    }
}
