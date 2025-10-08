package us4;

import androidx.lifecycle.y;
import com.tencent.mm.sdk.coroutines.SequenceLifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f375435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SequenceLifecycleScope f375436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(y yVar, SequenceLifecycleScope sequenceLifecycleScope) {
        super(0);
        this.f375435d = yVar;
        this.f375436e = sequenceLifecycleScope;
    }

    @Override // di5.a
    public Object invoke() {
        y yVar = this.f375435d;
        androidx.lifecycle.n nVarB = yVar.getLifecycle().b();
        androidx.lifecycle.n nVar = androidx.lifecycle.n.DESTROYED;
        SequenceLifecycleScope sequenceLifecycleScope = this.f375436e;
        if (nVarB != nVar) {
            yVar.getLifecycle().a(sequenceLifecycleScope);
        } else {
            sequenceLifecycleScope.getClass();
            m2.j("MicroMsg.Mvvm.SequenceLifecycleScope", sequenceLifecycleScope.hashCode() + " run empty block and trigger destroy", null);
        }
        return f0.f319900a;
    }
}
