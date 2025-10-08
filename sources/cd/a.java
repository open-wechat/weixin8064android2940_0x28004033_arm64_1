package cd;

import di5.p;
import e65.f;
import kotlin.jvm.internal.o;
import wq4.gj3;

/* loaded from: classes8.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f22924a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f22925b;

    public a(c cVar, p pVar) {
        this.f22924a = cVar;
        this.f22925b = pVar;
    }

    @Override // e65.f
    public void a(Object obj) {
        gj3 gj3Var = (gj3) obj;
        o.d(gj3Var);
        c cVar = this.f22924a;
        cVar.getClass();
        cVar.f22928b = gj3Var;
        this.f22925b.invoke(Boolean.TRUE, null);
    }
}
