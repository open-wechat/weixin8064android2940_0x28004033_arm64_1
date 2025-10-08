package o82;

import androidx.lifecycle.j0;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import di5.p;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends j0 {

    /* renamed from: d, reason: collision with root package name */
    public p f317312d;

    public d(p pVar, int i16, i iVar) {
        this.f317312d = (i16 & 1) != 0 ? null : pVar;
    }

    @Override // androidx.lifecycle.g0
    public void observe(y owner, k0 observer) {
        o.g(owner, "owner");
        o.g(observer, "observer");
        super.observe(owner, new c(this, observer));
    }

    @Override // androidx.lifecycle.g0
    public void observeForever(k0 observer) {
        o.g(observer, "observer");
        super.observeForever(new c(this, observer));
    }
}
