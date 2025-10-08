package o52;

import b32.s1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class h extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f316637n;

    /* renamed from: o, reason: collision with root package name */
    public String f316638o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k f316639p;

    public h(k kVar, String str) {
        this.f316639p = kVar;
        this.f316637n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertFinderFollowTask";
    }

    @Override // fs2.c
    public boolean i() {
        k kVar = this.f316639p;
        kVar.f316644f.h();
        e eVar = kVar.f316644f;
        int[] iArr = es2.d.f223659f;
        String str = this.f316637n;
        eVar.e0(iArr, str);
        s1 s1VarJ = k.j(kVar, str);
        if (s1VarJ != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strO0 = s1VarJ.O0();
            long jHashCode = strO0.hashCode();
            kVar.f316644f.s(589824, 1, jHashCode, strO0, jCurrentTimeMillis, s1VarJ.G0());
            kVar.f316644f.s(589824, 2, jHashCode, strO0, jCurrentTimeMillis, es2.n.i(s1VarJ.G0(), false));
            kVar.f316644f.s(589824, 3, jHashCode, strO0, jCurrentTimeMillis, es2.n.i(s1VarJ.G0(), true));
            this.f316638o = s1VarJ.G0();
            m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "inserted we app info id = %s", strO0);
        }
        kVar.f316644f.j();
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{name: %s id: %s}", this.f316638o, this.f316637n);
    }
}
