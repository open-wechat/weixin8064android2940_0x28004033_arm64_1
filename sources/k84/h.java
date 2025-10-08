package k84;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import vj.ba;

/* loaded from: classes9.dex */
public final class h extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j f287712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar) {
        super(0);
        this.f287712d = jVar;
    }

    @Override // di5.a
    public Object invoke() {
        j jVar = this.f287712d;
        Boolean bool = jVar.f287719h;
        if (bool == null || o.b(bool, Boolean.FALSE)) {
            m2.j("MicroMsg.TingPlayAppMinimizeModule", "onEnterForeground", null);
            jVar.f287719h = Boolean.TRUE;
            f fVar = jVar.f287717f;
            if (fVar != null) {
                fVar.j2(false, ba.f382966g);
            }
        }
        return f0.f319900a;
    }
}
