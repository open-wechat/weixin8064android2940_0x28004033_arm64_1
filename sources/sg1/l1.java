package sg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import gf5.f40;
import gf5.g40;
import java.security.NoSuchAlgorithmException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sa4;

/* loaded from: classes7.dex */
public final class l1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f355865d;

    /* renamed from: e, reason: collision with root package name */
    public Object f355866e;

    /* renamed from: f, reason: collision with root package name */
    public int f355867f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f355868g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m1 f355869h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f355870i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(String str, m1 m1Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f355868g = str;
        this.f355869h = m1Var;
        this.f355870i = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l1(this.f355868g, this.f355869h, this.f355870i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException {
        sa4 accountInfo;
        String str;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f355867f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String strK1 = x8.K1(i0.f355834a.e());
            kotlin.jvm.internal.o.d(strK1);
            if ((strK1.length() > 0) && !kotlin.jvm.internal.o.b(strK1, this.f355868g)) {
                m2.e(this.f355869h.f355884a, "[RSEWUA] currentHash=" + strK1 + ", hashUsername=" + this.f355868g, null);
                com.tencent.wechat.aff.migration.a aVar2 = this.f355869h.f355887d;
                if (aVar2 != null) {
                    aVar2.g(this.f355870i, gf5.r.MATCH_FAIL);
                }
                return oh5.f0.f319900a;
            }
            accountInfo = ((t) ((tt.u) bv4.n0.c(tt.u.class))).da(this.f355868g);
            if (accountInfo == null) {
                m2.s(this.f355869h.f355884a, "[RSEWUA] Target account(sha256=" + this.f355868g + ") doesn't have chat history on the current device.", null);
                com.tencent.wechat.aff.migration.a aVar3 = this.f355869h.f355887d;
                if (aVar3 != null) {
                    aVar3.g(this.f355870i, gf5.r.NO_CHAT_LOG);
                }
                return oh5.f0.f319900a;
            }
            String str2 = i0.f355844k;
            m1 m1Var = this.f355869h;
            long j16 = this.f355870i;
            if (str2.length() == 0) {
                m2.s(m1Var.f355884a, "[RSEWUA] qrcode is empty", null);
                com.tencent.wechat.aff.migration.a aVar4 = m1Var.f355887d;
                if (aVar4 != null) {
                    aVar4.g(j16, gf5.r.OTHER_ERROR);
                }
                return oh5.f0.f319900a;
            }
            hg1.z zVar = hg1.z.f261454a;
            f40 f40Var = new f40();
            f40Var.f239832d = str2;
            f40Var.f239833e[2] = true;
            g40 g40Var = new g40();
            k1 k1Var = k1.f355859d;
            this.f355865d = accountInfo;
            this.f355866e = str2;
            this.f355867f = 1;
            Object objA = zVar.a(17573, "/cgi-bin/micromsg-bin/migratemsggetbindinfo", f40Var, g40Var, k1Var, this);
            if (objA == aVar) {
                return aVar;
            }
            str = str2;
            obj = objA;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) this.f355866e;
            accountInfo = (sa4) this.f355865d;
            ResultKt.throwOnFailure(obj);
        }
        hg1.j jVar = (hg1.j) obj;
        g40 g40Var2 = (g40) jVar.f261369a;
        if (jVar.f261370b != 0 || jVar.f261371c != 0 || g40Var2 == null) {
            m2.e(this.f355869h.f355884a, "[RSEWUA] errType=" + jVar.f261370b + ", errCode=" + jVar.f261371c + ", errMsg=" + jVar.f261372d, null);
            com.tencent.wechat.aff.migration.a aVar5 = this.f355869h.f355887d;
            if (aVar5 != null) {
                aVar5.g(this.f355870i, gf5.r.OTHER_ERROR);
            }
            return oh5.f0.f319900a;
        }
        long j17 = g40Var2.f240239e;
        if (j17 == 1) {
            m2.s(this.f355869h.f355884a, "[RSEWUA] qrcode=" + str + " is expired", null);
            com.tencent.wechat.aff.migration.a aVar6 = this.f355869h.f355887d;
            if (aVar6 != null) {
                aVar6.g(this.f355870i, gf5.r.QRCODE_EXPIRED);
            }
            return oh5.f0.f319900a;
        }
        if (j17 != 0) {
            m2.s(this.f355869h.f355884a, "[RSEWUA] flag=" + g40Var2.f240239e, null);
            com.tencent.wechat.aff.migration.a aVar7 = this.f355869h.f355887d;
            if (aVar7 != null) {
                aVar7.g(this.f355870i, gf5.r.OTHER_ERROR);
            }
            return oh5.f0.f319900a;
        }
        if (!kotlin.jvm.internal.o.b(g40Var2.f240240f[2] ? g40Var2.f240238d : "", this.f355868g)) {
            String str3 = this.f355869h.f355884a;
            StringBuilder sb6 = new StringBuilder("[RSEWUA] Account mismatch. resp.sha256Username=");
            sb6.append(g40Var2.f240240f[2] ? g40Var2.f240238d : "");
            sb6.append(", hashUsername=");
            sb6.append(this.f355868g);
            m2.e(str3, sb6.toString(), null);
            com.tencent.wechat.aff.migration.a aVar8 = this.f355869h.f355887d;
            if (aVar8 != null) {
                aVar8.g(this.f355870i, gf5.r.MATCH_FAIL);
            }
            return oh5.f0.f319900a;
        }
        i0 i0Var = i0.f355834a;
        synchronized (i0Var) {
            kotlin.jvm.internal.o.g(accountInfo, "accountInfo");
            m2.j("MM.Mig.MigrationGlobalHolder", "[reInitWithAccountInfo] Ready to reinit with account=" + accountInfo.f409755d, null);
            nh5.a.g("Migration must be initialized before", i0Var.f());
            nh5.a.b("Status must be equal.", Boolean.valueOf(i0Var.e().length() > 0), Boolean.valueOf(rg0.j1.a()));
            if (i0Var.e().length() > 0) {
                String str4 = accountInfo.f409755d;
                String strE = i0Var.e();
                if (str4 == null || !str4.equals(strE)) {
                    throw new nh5.d("Account must be equal.", str4, strE);
                }
                m2.j("MM.Mig.MigrationGlobalHolder", "Account=" + i0Var.e() + " has already logged in.", null);
            } else {
                String username = accountInfo.f409755d;
                kotlin.jvm.internal.o.f(username, "username");
                i0.f355846m = username;
                i0.f355847n = true;
                m2.j("MMKernel.CoreAccount", "[!] markVirtualLogin", null);
                r4.H("system_config_prefs").C("virtual_login_mark", true);
                rg0.j1.b().f345546d = accountInfo.f409755d;
                rg0.j1.i().k(accountInfo.f409756e);
                String strB = i0Var.b();
                String strO = new r6(new r6(q7.b("roam_backup"), "migration").o(), "cache").o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                m2.j("MM.Mig.RoamMigrationService", "[getCachePath] migrationCache=".concat(strO), null);
                if (!w6.k(strO)) {
                    w6.v(strO);
                }
                i0.f355845l = strO;
                com.tencent.wechat.aff.migration.f.f202951b.d(accountInfo.f409755d, i0Var.b());
                m2.j("MM.Mig.MigrationGlobalHolder", "Reinit backup storage model with ".concat(i0Var.e()), null);
                ig1.f.f().b();
                ig1.f.f().c();
                ((rd5.t0) rd5.t0.f344539d).p(new h0(strB));
            }
        }
        com.tencent.wechat.aff.migration.a aVar9 = this.f355869h.f355887d;
        if (aVar9 != null) {
            aVar9.g(this.f355870i, gf5.r.SUCCESS);
        }
        return oh5.f0.f319900a;
    }
}
