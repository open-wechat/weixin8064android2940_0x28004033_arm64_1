package nl1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import tq4.jg;
import tq4.kg;
import tq4.rh;

/* loaded from: classes9.dex */
public final class c implements tf1.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f312645d;

    public c(d dVar) {
        this.f312645d = dVar;
    }

    @Override // tf1.j
    public void onAuthResponse(jg jgVar, kg kgVar, boolean z16) {
        m2.j("Byp.BypService", "[onAuthResponse] autoAuth=" + z16, null);
        l lVar = this.f312645d.f312646d;
        if (lVar == null) {
            kotlin.jvm.internal.o.o("syncExtension");
            throw null;
        }
        List list = a.f312642a;
        l.b(lVar, a.f312643b, g.f312651e, false, 0, 12, null);
    }

    @Override // tf1.j
    public void onRegResponse(rh rhVar, String str, int i16, String str2, String str3, int i17) {
    }
}
