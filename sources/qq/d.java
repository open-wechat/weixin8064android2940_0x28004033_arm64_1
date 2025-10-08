package qq;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f338855d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar) {
        super(0);
        this.f338855d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar;
        j jVar = this.f338855d;
        c cVar = jVar.f338870c;
        if (cVar != null && (lVar = cVar.f338854d) != null) {
            lVar.invoke(cVar.f338851a);
        }
        jVar.f338869b = false;
        j.a(jVar);
        return f0.f319900a;
    }
}
