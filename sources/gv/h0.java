package gv;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes8.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f256275d;

    public h0(v0 v0Var) {
        this.f256275d = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zR0 = x8.R0(a3.f181960a, z9.f182655g);
        v0 v0Var = this.f256275d;
        v0Var.C = zR0;
        boolean z16 = v0Var.C;
    }
}
