package in0;

import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f271213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pm0.c f271214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, pm0.c cVar) {
        super(0);
        this.f271213d = dVar;
        this.f271214e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        l lVar = this.f271213d.f271219e;
        if (lVar != null) {
            lVar.invoke(this.f271214e.g());
        }
        return f0.f319900a;
    }
}
