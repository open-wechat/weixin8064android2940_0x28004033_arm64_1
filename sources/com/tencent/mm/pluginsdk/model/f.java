package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.y3;

/* loaded from: classes6.dex */
public final class f implements sj1.q {

    /* renamed from: a */
    public final int f179002a;

    /* renamed from: b */
    public e4 f179003b;

    public f(int i16) {
        this.f179002a = i16;
    }

    public void a(String str) {
        if (str != null && this.f179003b == null) {
            z zVar = z.f179182a;
            int iP = y3.p(z.f179184c, "refreshInterval-".concat(str), 0, 2, null);
            if (iP < 10) {
                iP = 10;
            }
            e4 e4Var = new e4(str.concat("-live-UpdateTimer"), (d4) new e(this, str), true);
            this.f179003b = e4Var;
            e4Var.c(0L, (iP * 1000) / 2);
        }
    }

    public void b() {
        e4 e4Var = this.f179003b;
        if (e4Var != null) {
            if (e4Var != null) {
                e4Var.d();
            }
            this.f179003b = null;
        }
    }
}
