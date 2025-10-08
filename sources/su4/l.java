package su4;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.r83;

/* loaded from: classes10.dex */
public final class l implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f359252a;

    public l(j jVar) {
        this.f359252a = jVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        m2.j("MicroMsg.GetLensListTask", "cgi callback : " + fVar.f66520a + ' ' + fVar.f66521b, null);
        j jVar = this.f359252a;
        if (jVar == null) {
            return null;
        }
        jVar.a(fVar.f66520a, fVar.f66521b, (r83) fVar.f66523d);
        return f0.f319900a;
    }
}
