package rf3;

import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class i extends q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f344948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar) {
        super(1);
        this.f344948d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        j jVar = this.f344948d;
        if (iIntValue < jVar.f344950e.size()) {
            return (h) jVar.f344950e.get(iIntValue);
        }
        h hVar = jVar.f344951f;
        return hVar == null ? new h(null, null, null, null, null, 1, 31, null) : hVar;
    }
}
