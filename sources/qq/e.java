package qq;

import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f338856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f338857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(j jVar, String str) {
        super(0);
        this.f338856d = jVar;
        this.f338857e = str;
    }

    @Override // di5.a
    public Object invoke() {
        p pVar;
        j jVar = this.f338856d;
        c cVar = jVar.f338870c;
        if (cVar != null && (pVar = cVar.f338853c) != null) {
            pVar.invoke(cVar.f338851a, this.f338857e);
        }
        jVar.f338869b = false;
        j.a(jVar);
        return f0.f319900a;
    }
}
