package pk1;

import di5.l;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes5.dex */
public final class i extends q implements p {

    /* renamed from: d */
    public final /* synthetic */ j f327974d;

    /* renamed from: e */
    public final /* synthetic */ l f327975e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, l lVar) {
        super(2);
        this.f327974d = jVar;
        this.f327975e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        l lVar = this.f327975e;
        if (zBooleanValue) {
            h hVar = new h(lVar, zBooleanValue);
            this.f327974d.f327978d = true;
            hVar.invoke();
        } else {
            lVar.invoke(Boolean.FALSE);
        }
        return f0.f319900a;
    }
}
