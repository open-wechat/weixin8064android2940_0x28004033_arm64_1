package com.tencent.mm.plugin.appbrand.widget.input;

import android.os.SystemClock;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public class a0 implements o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86018a;

    public a0(p0 p0Var) {
        this.f86018a = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public void a(int i16) {
        long j16 = this.f86018a.f86344t;
        boolean z16 = x8.f182599a;
        if (SystemClock.elapsedRealtime() - j16 > 50) {
            com.tencent.mm.sdk.platformtools.x3.i(new z(this), 50L);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public EditText b() {
        return this.f86018a.f86341q;
    }
}
