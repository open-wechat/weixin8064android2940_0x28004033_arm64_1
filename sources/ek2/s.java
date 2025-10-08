package ek2;

import java.lang.ref.SoftReference;
import xj2.l2;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f221925d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar) {
        super(0);
        this.f221925d = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new l2(new SoftReference(this.f221925d));
    }
}
