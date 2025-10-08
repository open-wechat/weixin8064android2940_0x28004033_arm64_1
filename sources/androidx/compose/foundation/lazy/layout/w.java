package androidx.compose.foundation.lazy.layout;

import o2.e2;
import o2.n0;
import o2.p0;

/* loaded from: classes12.dex */
public final class w implements t {

    /* renamed from: a, reason: collision with root package name */
    public final int f6107a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6108b;

    /* renamed from: c, reason: collision with root package name */
    public e2 f6109c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f6110d;

    public w(int i16, long j16, kotlin.jvm.internal.i iVar) {
        this.f6107a = i16;
        this.f6108b = j16;
    }

    @Override // androidx.compose.foundation.lazy.layout.t
    public void cancel() {
        if (this.f6110d) {
            return;
        }
        this.f6110d = true;
        e2 e2Var = this.f6109c;
        if (e2Var != null) {
            n0 n0Var = (n0) e2Var;
            p0 p0Var = n0Var.f316016a;
            p0Var.b();
            q2.w wVar = (q2.w) p0Var.f316035h.remove(n0Var.f316017b);
            if (wVar != null) {
                if (!(p0Var.f316038k > 0)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                q2.w wVar2 = p0Var.f316028a;
                int iIndexOf = ((k1.f) wVar2.l()).indexOf(wVar);
                int i16 = ((k1.f) wVar2.l()).f285534d.f285542f;
                int i17 = p0Var.f316038k;
                if (!(iIndexOf >= i16 - i17)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                p0Var.f316037j++;
                p0Var.f316038k = i17 - 1;
                int i18 = (((k1.f) wVar2.l()).f285534d.f285542f - p0Var.f316038k) - p0Var.f316037j;
                wVar2.f332492q = true;
                wVar2.B(iIndexOf, i18, 1);
                wVar2.f332492q = false;
                p0Var.a(i18);
            }
        }
        this.f6109c = null;
    }
}
