package eg5;

import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class d extends f {
    public d(String str, String str2, ig5.a aVar) {
        int iD = XWalkEnvironment.d();
        int i16 = iD >= 100000000 ? iD + 1 : 100000000;
        e eVar = new e();
        eVar.f221232e = null;
        eVar.f221228a = false;
        eVar.f221229b = false;
        eVar.f221233f = i16;
        eVar.f221234g = gg5.a.b();
        eVar.f221230c = 0;
        eVar.f221236i = aVar;
        super(eVar);
        this.f221238b = false;
        this.f221240d = false;
        this.f221245i = "local:" + str2;
    }

    @Override // eg5.f
    public boolean a() {
        return true;
    }
}
