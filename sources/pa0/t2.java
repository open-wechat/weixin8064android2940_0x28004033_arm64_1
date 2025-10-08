package pa0;

import com.tencent.mm.repairer.config.ting.RepairerConfigTingWeChatUser;

/* loaded from: classes.dex */
public final class t2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f326077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(z2 z2Var) {
        super(0);
        this.f326077d = z2Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f326077d.getClass();
        int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ListenWhiteList", 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig ListenWhiteList: " + iB, null);
        if (iB != 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig isWeChatUser isInWhiteListFromDynConfig", null);
            return Boolean.FALSE;
        }
        boolean zX = nt0.b2.X();
        boolean z16 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("ListenBlacklist", 0) != 0;
        boolean z17 = v55.c1.f378898a.g(new RepairerConfigTingWeChatUser()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tingConfig isWeChatUser: " + zX + ", ListenBlacklist: " + z16 + ", fakeWeChatUser: " + z17, null);
        return Boolean.valueOf(zX || z16 || z17);
    }
}
