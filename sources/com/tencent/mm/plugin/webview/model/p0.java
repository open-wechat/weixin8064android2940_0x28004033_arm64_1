package com.tencent.mm.plugin.webview.model;

import android.content.ContentValues;
import com.tencent.mm.sdk.platformtools.r6;
import com.tencent.mm.sdk.platformtools.s6;
import com.tencent.mm.sdk.platformtools.t6;
import gl.n6;

/* loaded from: classes10.dex */
public class p0 implements s6 {

    /* renamed from: g, reason: collision with root package name */
    public static final String[] f172982g = {ht4.l0.getCreateSQLs(n6.initAutoDBInfo(n6.class), "JsLogBlockList")};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f172983d;

    /* renamed from: e, reason: collision with root package name */
    public final t6 f172984e = new t6(this, rg0.j1.e().a(), 100, 20, 300000, 1000);

    /* renamed from: f, reason: collision with root package name */
    public long f172985f;

    public p0(xu4.a0 a0Var) {
        this.f172983d = a0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public void U(t6 t6Var, r6 r6Var) {
        int i16 = r6Var.f182474a;
        xu4.a0 a0Var = this.f172983d;
        if (i16 == 1) {
            ContentValues contentValues = new ContentValues(2);
            contentValues.put("logId", (Integer) r6Var.f182475b);
            contentValues.put("liftTime", (Long) r6Var.f182476c);
            a0Var.d("JsLogBlockList", "logId", contentValues);
            return;
        }
        if (i16 != 2) {
            return;
        }
        a0Var.delete("JsLogBlockList", "logId=" + r6Var.f182475b, null);
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public void q() {
        long j16 = this.f172985f;
        if (j16 > 0) {
            this.f172983d.h(j16);
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.s6
    public boolean s() {
        xu4.a0 a0Var = this.f172983d;
        if (a0Var.v()) {
            return false;
        }
        long jB = a0Var.b(Thread.currentThread().getId());
        this.f172985f = jB;
        return jB > 0;
    }
}
