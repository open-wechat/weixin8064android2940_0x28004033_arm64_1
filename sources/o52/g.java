package o52;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class g extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f316635n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ k f316636o;

    public g(k kVar, String str) {
        this.f316636o = kVar;
        this.f316635n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "DeleteFinderFollowTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f316635n;
        m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "delete we app info id=%s", str);
        this.f316636o.f316644f.e0(es2.d.f223659f, str);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{id: %s}", this.f316635n);
    }
}
