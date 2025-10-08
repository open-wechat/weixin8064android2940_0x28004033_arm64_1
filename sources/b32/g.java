package b32;

import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.d2;
import dz0.pa;
import nt0.b2;
import nt0.w1;
import org.json.JSONObject;
import wq4.a6;
import wq4.du0;
import wq4.jr0;
import wq4.mj;
import wq4.na4;
import wq4.uq5;

/* loaded from: classes9.dex */
public final class g {
    public g(kotlin.jvm.internal.i iVar) {
    }

    public static boolean h(g gVar, String str, String str2, boolean z16, boolean z17, int i16, Object obj) {
        mj mjVarA;
        String string = null;
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        boolean z18 = false;
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        if ((i16 & 8) != 0) {
            z17 = false;
        }
        s1 s1VarB = gVar.b(str);
        boolean z19 = (str == null || s1VarB == null || s1VarB.field_follow_Flag != s1.G2) ? false : true;
        if (z16) {
            return z19;
        }
        if (str2 != null) {
            string = str2;
        } else if (s1VarB != null && (mjVarA = d.a(s1VarB, z17)) != null) {
            string = mjVarA.getString(0);
        }
        if (string == null) {
            return z19;
        }
        if (b2.E(string) && b2.H(string)) {
            z18 = true;
        }
        return z18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(g gVar, FinderContact finderContact, boolean z16, int i16, Object obj) {
        String headUrl;
        String nickname;
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        gVar.getClass();
        if (finderContact != null) {
            String username = finderContact.getUsername();
            oh5.f0 f0Var = null;
            if ((username == null || username.length() == 0) != true) {
                String username2 = finderContact.getUsername();
                if (username2 == null) {
                    username2 = "";
                }
                s1 s1VarB = gVar.b(username2);
                if (s1VarB == null) {
                    s1VarB = new s1();
                }
                mj mjVarB = d.b(finderContact, false);
                String username3 = finderContact.getUsername();
                if (username3 == null) {
                    username3 = "";
                }
                s1VarB.field_username = username3;
                if ((mjVarB == null || (headUrl = mjVarB.getString(2)) == null) && (headUrl = finderContact.getHeadUrl()) == null) {
                    headUrl = "";
                }
                s1VarB.field_avatarUrl = headUrl;
                s1VarB.field_nickname = ((mjVarB == null || (nickname = mjVarB.getString(1)) == null) && (nickname = finderContact.getNickname()) == null) ? "" : nickname;
                FinderAuthInfo finderAuthInfo = s1VarB.field_authInfo;
                if (finderAuthInfo != null) {
                    if (finderContact.getAuthInfo() != null) {
                        FinderAuthInfo authInfo = finderContact.getAuthInfo();
                        finderAuthInfo.setAppName(authInfo != null ? authInfo.getAppName() : null);
                        FinderAuthInfo authInfo2 = finderContact.getAuthInfo();
                        finderAuthInfo.setAuthProfession(authInfo2 != null ? authInfo2.getAuthProfession() : null);
                        FinderAuthInfo authInfo3 = finderContact.getAuthInfo();
                        finderAuthInfo.setAuthIconType(authInfo3 != null ? authInfo3.getAuthIconType() : 0);
                        FinderAuthInfo authInfo4 = finderContact.getAuthInfo();
                        finderAuthInfo.setDetailLink(authInfo4 != null ? authInfo4.getDetailLink() : null);
                        FinderAuthInfo authInfo5 = finderContact.getAuthInfo();
                        finderAuthInfo.setRealName(authInfo5 != null ? authInfo5.getRealName() : null);
                        FinderAuthInfo authInfo6 = finderContact.getAuthInfo();
                        finderAuthInfo.setAuthIconUrl(authInfo6 != null ? authInfo6.getAuthIconUrl() : null);
                    }
                    f0Var = oh5.f0.f319900a;
                }
                if (f0Var == null) {
                    s1VarB.field_authInfo = finderContact.getAuthInfo();
                }
                s1VarB.field_extInfo = finderContact.getExtInfo();
                jr0 jr0Var = new jr0();
                jr0Var.set(0, finderContact.getBind_info());
                s1VarB.field_bindInfoList = jr0Var;
                g gVar2 = h.f11556a;
                StringBuilder sb6 = new StringBuilder("replaceMinContact result %s onlyMemory ");
                sb6.append(z16);
                sb6.append(", ");
                boolean z17 = x8.f182599a;
                sb6.append(new c4());
                m2.j("Finder.FinderContactLogic", sb6.toString(), s1VarB.S0());
                gVar.n(s1VarB);
                if (z16) {
                    return true;
                }
                gVar.l(s1VarB);
                return true;
            }
            g gVar3 = h.f11556a;
            StringBuilder sb7 = new StringBuilder("error FinderContact username is null ");
            boolean z18 = x8.f182599a;
            sb7.append(new c4());
            m2.e("Finder.FinderContactLogic", sb7.toString(), null);
        }
        return false;
    }

    public final c a() {
        return (c) ((oh5.n) h.f11557b).getValue();
    }

    public final s1 b(String str) {
        if (str == null) {
            return null;
        }
        k12.b bVar = k12.b.f285577e;
        if (kotlin.jvm.internal.o.b(str, bVar.A())) {
            return e();
        }
        if (kotlin.jvm.internal.o.b(str, w1.l())) {
            return f();
        }
        s1 s1VarA = a().a(str);
        boolean z16 = false;
        if (s1VarA != null) {
            String str2 = s1VarA.field_username;
            if (!(str2 == null || str2.length() == 0) && !kotlin.jvm.internal.o.b(str, bVar.A())) {
                z16 = true;
            }
        }
        if (z16) {
            return a().a(str);
        }
        s1 s1VarC = c(str);
        if (s1VarC != null) {
            n(s1VarC);
        }
        return a().a(str);
    }

    public final s1 c(String str) {
        s1 s1VarSa = ((d2) ((pa) bv4.n0.c(pa.class))).sa(str);
        g gVar = h.f11556a;
        Object[] objArr = new Object[2];
        objArr[0] = str;
        objArr[1] = s1VarSa != null ? s1VarSa.R0() : null;
        m2.j("Finder.FinderContactLogic", "get contact %s %s", objArr);
        return s1VarSa;
    }

    public final boolean d(String entrance) {
        boolean zOptBoolean;
        kotlin.jvm.internal.o.g(entrance, "entrance");
        boolean zY = ah0.v.y((int) e().field_liveSwitchFlag, 32);
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_live_task_sub_switch, "", true);
        kotlin.jvm.internal.o.d(strFa);
        if (strFa.length() == 0) {
            zOptBoolean = true;
        } else {
            try {
                zOptBoolean = new JSONObject(strFa).optBoolean(entrance);
            } catch (Exception unused) {
            }
        }
        return zY && zOptBoolean;
    }

    public final s1 e() {
        String str;
        String str2;
        String str3;
        uq5 uq5Var;
        a6 a6Var;
        du0 du0Var;
        na4 na4Var;
        du0 du0Var2;
        na4 na4Var2;
        du0 du0Var3;
        du0 du0Var4;
        String str4;
        k12.b bVar = k12.b.f285577e;
        String strA = bVar.A();
        s1 s1VarA = a().a(strA);
        if (s1VarA == null) {
            s1VarA = new s1();
            s1VarA.field_username = strA;
        }
        ht4.e0 e0Var = s1.E2;
        s1VarA.field_follow_Flag = s1.G2;
        q12.b bVarV2 = k12.a.v2(bVar, false, 1, null);
        String str5 = "";
        if (bVarV2 == null || (str = bVarV2.field_nickname) == null) {
            str = "";
        }
        s1VarA.field_nickname = str;
        if (bVarV2 == null || (str2 = bVarV2.field_avatarUrl) == null) {
            str2 = "";
        }
        s1VarA.field_avatarUrl = str2;
        if (bVarV2 == null || (str3 = bVarV2.field_signature) == null) {
            str3 = "";
        }
        s1VarA.field_signature = str3;
        s1VarA.field_originalFlag = bVarV2 != null ? bVarV2.field_originalFlag : 0;
        s1VarA.field_originalEntranceFlag = bVarV2 != null ? bVarV2.field_originalEntranceFlag : 0;
        s1VarA.field_extFlag = bVarV2 != null ? bVarV2.field_extFlag : 0;
        s1VarA.field_authInfo = bVarV2 != null ? bVarV2.field_authInfo : null;
        if (bVarV2 != null && (str4 = bVarV2.field_liveCoverImgUrl) != null) {
            str5 = str4;
        }
        s1VarA.field_liveCoverImg = str5;
        long j16 = 0;
        s1VarA.field_liveAnchorStatusFlag = (bVarV2 == null || (du0Var4 = bVarV2.field_liveInfo) == null) ? 0L : du0Var4.getLong(0);
        s1VarA.field_liveSwitchFlag = (bVarV2 == null || (du0Var3 = bVarV2.field_liveInfo) == null) ? 0L : du0Var3.getInteger(1);
        s1VarA.field_liveMicSetting = (bVarV2 == null || (du0Var2 = bVarV2.field_liveInfo) == null || (na4Var2 = (na4) du0Var2.getCustom(3)) == null) ? 0L : na4Var2.f405535d;
        if (bVarV2 != null && (du0Var = bVarV2.field_liveInfo) != null && (na4Var = (na4) du0Var.getCustom(3)) != null) {
            j16 = na4Var.f405536e;
        }
        s1VarA.field_liveMicSettingSwitch = j16;
        if (bVarV2 == null || (uq5Var = (uq5) bVarV2.D0().getCustom(13)) == null) {
            uq5Var = new uq5();
        }
        s1VarA.field_settlementInfo = uq5Var;
        if (bVarV2 == null || (a6Var = (a6) bVarV2.D0().getCustom(15)) == null) {
            a6Var = new a6();
        }
        s1VarA.field_agencyCollaborateInfo = a6Var;
        return s1VarA;
    }

    public final s1 f() {
        c cVarA = a();
        String strL = w1.l();
        kotlin.jvm.internal.o.f(strL, "getMyFinderAliasUsername(...)");
        s1 s1VarA = cVarA.a(strL);
        if (s1VarA == null) {
            s1VarA = new s1();
            s1VarA.field_username = w1.l();
        }
        Object objM = rg0.j1.u().d().m(y2.USERINFO_MY_FINDER_ALIAS_NICKNAME_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        s1VarA.field_nickname = (String) objM;
        Object objM2 = rg0.j1.u().d().m(y2.USERINFO_MY_FINDER_ALIAS_AVATAR_URL_STRING_SYNC, "");
        kotlin.jvm.internal.o.e(objM2, "null cannot be cast to non-null type kotlin.String");
        s1VarA.field_avatarUrl = (String) objM2;
        return s1VarA;
    }

    public final boolean g(String str) {
        g gVar = h.f11556a;
        if (str == null || x8.K0(str)) {
            return false;
        }
        return (a().a(str) == null && c(str) == null) ? false : true;
    }

    public final void i(String finderUserName, int i16) {
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        g gVar = h.f11556a;
        StringBuilder sb6 = new StringBuilder("operationSetFollow ");
        sb6.append(finderUserName);
        sb6.append(' ');
        sb6.append(i16);
        sb6.append(" and cacheItem ");
        s1 s1VarA = a().a(finderUserName);
        sb6.append(s1VarA != null ? s1VarA.R0() : null);
        m2.j("Finder.FinderContactLogic", sb6.toString(), null);
        f fVar = new f(i16);
        s1 s1VarB = b(finderUserName);
        if (s1VarB == null) {
            s1VarB = new s1();
            s1VarB.field_username = finderUserName;
        }
        s1 s1Var = (s1) fVar.invoke(s1VarB);
        n(s1Var);
        l(s1Var);
    }

    public final boolean j(s1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        n(contact);
        return l(contact);
    }

    public final boolean k(FinderContact contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        String username = contact.getUsername();
        if (username == null || username.length() == 0) {
            g gVar = h.f11556a;
            StringBuilder sb6 = new StringBuilder("error FinderContact username is null ");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.e("Finder.FinderContactLogic", sb6.toString(), null);
            return false;
        }
        String username2 = contact.getUsername();
        if (username2 == null) {
            username2 = "";
        }
        s1 s1VarG = d.g(contact, b(username2), true);
        g gVar2 = h.f11556a;
        m2.j("Finder.FinderContactLogic", "replaceContact contact %s result %s", s1VarG.O0(), s1VarG.R0());
        n(s1VarG);
        l(s1VarG);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean l(b32.s1 r22) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.g.l(b32.s1):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(b32.s1 r11) {
        /*
            Method dump skipped, instructions count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b32.g.n(b32.s1):void");
    }

    public final boolean o(s1 contact) {
        kotlin.jvm.internal.o.g(contact, "contact");
        g gVar = h.f11556a;
        m2.j("Finder.FinderContactLogic", "update contact " + contact.O0() + ' ' + contact.R0() + ' ' + ((Object) ""), null);
        if (!g(contact.O0())) {
            return false;
        }
        n(contact);
        if (c(contact.O0()) == null) {
            return true;
        }
        h.f11556a.l(contact);
        return true;
    }
}
