package k84;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f287711d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(0);
        this.f287711d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f287711d;
        Boolean bool = jVar.f287719h;
        if (bool == null || o.b(bool, Boolean.TRUE)) {
            m2.j("MicroMsg.TingPlayAppMinimizeModule", "onEnterBackground", null);
            jVar.f287719h = Boolean.FALSE;
            f fVar = jVar.f287717f;
            if (fVar != null && fVar.f287701q != null) {
                fVar.T();
            }
        }
        return f0.f319900a;
    }
}
