package qd1;

import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class l extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f335552d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m mVar) {
        super(0);
        this.f335552d = mVar;
    }

    @Override // di5.a
    public Object invoke() {
        m mVar = this.f335552d;
        if (mVar.f335563i == null) {
            return null;
        }
        return new k(mVar);
    }
}
