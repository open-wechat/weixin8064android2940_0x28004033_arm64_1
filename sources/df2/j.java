package df2;

import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f210919d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f210919d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f210919d;
        return new i(kVar, kVar.C3());
    }
}
