package qq;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes4.dex */
public final class i extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f338864d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f338865e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f338866f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f338867g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(c cVar, j jVar, String str, k kVar) {
        super(2);
        this.f338864d = cVar;
        this.f338865e = jVar;
        this.f338866f = str;
        this.f338867g = kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String identifier = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        o.g(identifier, "identifier");
        j jVar = this.f338865e;
        c cVar = this.f338864d;
        if (zBooleanValue) {
            m2.j("EmoticonThumbImageMgr", "remote thumb img downloaded. md5:" + cVar.f338851a, null);
            jVar.getClass();
            v.V(new e(jVar, this.f338866f));
        } else {
            m2.e("EmoticonThumbImageMgr", "failed to load thumb img. fallback to local gen. md5:" + cVar.f338851a + ", url:" + this.f338867g.f338871a, null);
            jVar.c(cVar.f338852b);
        }
        return f0.f319900a;
    }
}
