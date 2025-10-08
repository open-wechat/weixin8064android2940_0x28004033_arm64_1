package kotlinx.coroutines.sync;

import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f293300d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f293301e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, Object obj) {
        super(1);
        this.f293300d = kVar;
        this.f293301e = obj;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f293300d.d(this.f293301e);
        return f0.f319900a;
    }
}
