package mn2;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import y64.v;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f305952d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(j jVar) {
        super(2);
        this.f305952d = jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        v vVar;
        ((Number) obj2).intValue();
        j jVar = this.f305952d;
        m2.j(jVar.f305969c, "video download complete", null);
        jVar.f305974h = true;
        if (jVar.f305972f) {
            Object obj3 = jVar.f305971e.get(0);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            long j16 = ((g) obj3).f305958a;
            jVar.f305970d.f306001p = j16;
            if (jVar.f305974h && (vVar = jVar.f305973g) != null) {
                y64.b.g(vVar, (int) j16, true, null, 4, null);
            }
        } else {
            jVar.c();
        }
        return f0.f319900a;
    }
}
