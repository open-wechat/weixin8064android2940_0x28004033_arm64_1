package us4;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f375428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f375429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(y yVar, LifecycleScope lifecycleScope) {
        super(0);
        this.f375428d = yVar;
        this.f375429e = lifecycleScope;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f375428d;
        if (yVar.getLifecycle().b() != androidx.lifecycle.n.DESTROYED) {
            yVar.getLifecycle().a(this.f375429e);
        } else {
            m2.j("MicroMsg.Mvvm.LifecycleScope", "leak this scope, because lifecycle is already destroy", null);
        }
        return f0.f319900a;
    }
}
