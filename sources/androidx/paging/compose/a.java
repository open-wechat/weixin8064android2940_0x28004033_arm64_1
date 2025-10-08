package androidx.paging.compose;

import j1.p4;
import kotlin.coroutines.Continuation;
import oh5.f0;
import z4.a0;

/* loaded from: classes12.dex */
public final class a implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f7385d;

    public a(e eVar) {
        this.f7385d = eVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ((p4) this.f7385d.f7394d).setValue((a0) obj);
        return f0.f319900a;
    }
}
