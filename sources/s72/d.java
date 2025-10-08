package s72;

import com.tencent.mm.plugin.finder.feed.qf;
import com.tencent.mm.plugin.finder.video.FinderLivePlayView;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.dg1;
import wq4.ej1;
import wq4.ns1;
import wq4.ps1;
import wq4.th1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class d extends u42.c implements u42.h {

    /* renamed from: e, reason: collision with root package name */
    public final String f352865e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f352866f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f352867g;

    /* renamed from: h, reason: collision with root package name */
    public qb2.h4 f352868h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f352869i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352865e = "Finder.LiveConvertBattleController";
        this.f352869i = new ArrayList();
    }

    @Override // u42.c
    public void D3() {
        b2 b2Var = (b2) A3(b2.class);
        boolean z16 = false;
        if (b2Var != null && !b2Var.f352816s) {
            z16 = true;
        }
        this.f352866f = z16;
    }

    @Override // u42.c
    public void I3() {
        this.f352866f = false;
        this.f352868h = null;
    }

    public final boolean M3() {
        pp2.b7 liveFeedDecorator;
        v42.e eVar = (v42.e) B3(v42.e.class);
        pp2.k4 k4VarN3 = eVar != null ? ((v32.l) eVar).N3() : null;
        FinderLivePlayView finderLivePlayView = k4VarN3 instanceof FinderLivePlayView ? (FinderLivePlayView) k4VarN3 : null;
        if (((finderLivePlayView == null || (liveFeedDecorator = finderLivePlayView.getLiveFeedDecorator()) == null) ? this.f352869i.size() : ((qf) liveFeedDecorator).f().size()) != 0) {
            return true;
        }
        k kVar = (k) A3(k.class);
        if (kVar == null) {
            return false;
        }
        kVar.V3();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void N3(wq4.dg1 r38) {
        /*
            Method dump skipped, instructions count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.d.N3(wq4.dg1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0820  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0958  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0962  */
    /* JADX WARN: Removed duplicated region for block: B:458:0x0968  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0974  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x097d  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0988  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x099d  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x09a7  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x09bc  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x09d8  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x09f0  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x0a37  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x08d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:521:0x08d4 A[SYNTHETIC] */
    @Override // u42.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c2(wq4.g21 r52) {
        /*
            Method dump skipped, instructions count: 2625
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.d.c2(wq4.g21):void");
    }

    @Override // u42.h
    public void x3(v61 resp) {
        FinderContact finderContact;
        String headUrl;
        FinderContact finderContact2;
        String nickname;
        FinderContact finderContact3;
        String username;
        String headUrl2;
        FinderContact finderContact4;
        FinderContact finderContact5;
        String nickname2;
        FinderContact finderContact6;
        String username2;
        kotlin.jvm.internal.o.g(resp, "resp");
        if (this.f352866f) {
            ej1 ej1Var = (ej1) resp.getCustom(68);
            this.f352867g = ah0.v.z(ej1Var != null ? ej1Var.getLong(0) : 0L, 8);
            ns1 ns1Var = (ns1) resp.getCustom(4);
            ArrayList arrayList = this.f352869i;
            if (ns1Var != null) {
                ps1 ps1Var = (ps1) ns1Var.getCustom(7);
                if (ps1Var != null) {
                    String string = ps1Var.getString(2);
                    String str = string == null ? "" : string;
                    th1 th1Var = (th1) ps1Var.getCustom(3);
                    String str2 = (th1Var == null || (finderContact6 = (FinderContact) th1Var.getCustom(0)) == null || (username2 = finderContact6.getUsername()) == null) ? "" : username2;
                    th1 th1Var2 = (th1) ps1Var.getCustom(3);
                    String str3 = (th1Var2 == null || (finderContact5 = (FinderContact) th1Var2.getCustom(0)) == null || (nickname2 = finderContact5.getNickname()) == null) ? "" : nickname2;
                    th1 th1Var3 = (th1) ps1Var.getCustom(3);
                    if (th1Var3 == null || (finderContact4 = (FinderContact) th1Var3.getCustom(0)) == null || (headUrl2 = finderContact4.getHeadUrl()) == null) {
                        headUrl2 = "";
                    }
                    arrayList.add(new pp2.a(str, str2, false, str3, headUrl2));
                }
                LinkedList<ps1> list = ns1Var.getList(13);
                if (list != null) {
                    for (ps1 ps1Var2 : list) {
                        String string2 = ps1Var2.getString(2);
                        String str4 = string2 == null ? "" : string2;
                        th1 th1Var4 = (th1) ps1Var2.getCustom(3);
                        String str5 = (th1Var4 == null || (finderContact3 = (FinderContact) th1Var4.getCustom(0)) == null || (username = finderContact3.getUsername()) == null) ? "" : username;
                        th1 th1Var5 = (th1) ps1Var2.getCustom(3);
                        String str6 = (th1Var5 == null || (finderContact2 = (FinderContact) th1Var5.getCustom(0)) == null || (nickname = finderContact2.getNickname()) == null) ? "" : nickname;
                        th1 th1Var6 = (th1) ps1Var2.getCustom(3);
                        arrayList.add(new pp2.a(str4, str5, false, str6, (th1Var6 == null || (finderContact = (FinderContact) th1Var6.getCustom(0)) == null || (headUrl = finderContact.getHeadUrl()) == null) ? "" : headUrl));
                    }
                }
            }
            String str7 = "parseMicInfoFromJoinLive anchorPkSize: " + arrayList.size();
            String str8 = this.f352865e;
            com.tencent.mm.sdk.platformtools.m2.j(str8, str7, null);
            com.tencent.mm.sdk.platformtools.m2.j(str8, "processJoinLiveResp isNeedAnchorPkMic: " + this.f352867g, null);
            ns1 ns1Var2 = (ns1) resp.getCustom(4);
            dg1 dg1Var = ns1Var2 != null ? (dg1) ns1Var2.getCustom(8) : null;
            if (dg1Var == null || dg1Var.getInteger(13) != 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str8, "battleInfo.status:" + dg1Var.getInteger(2), null);
            if (dg1Var.getInteger(2) == 10) {
                String string3 = dg1Var.getString(0);
                long j16 = dg1Var.getLong(1);
                int integer = dg1Var.getInteger(3);
                int integer2 = dg1Var.getInteger(8);
                int integer3 = dg1Var.getInteger(10);
                LinkedList list2 = dg1Var.getList(9);
                kotlin.jvm.internal.o.f(list2, "getBattle_teams(...)");
                qb2.h4 h4Var = new qb2.h4(string3, j16, integer, -1, 2, null, integer2, integer3, null, list2, null, null, dg1Var.getInteger(13), 0, 0, 27936, null);
                h4Var.f334442i = h4Var.b(dg1Var.getInteger(10), dg1Var.getByteString(11));
                LinkedList list3 = dg1Var.getList(4);
                kotlin.jvm.internal.o.f(list3, "getPlayer_info(...)");
                h4Var.m(list3);
                this.f352868h = h4Var;
                k kVar = (k) A3(k.class);
                if (kVar != null) {
                    kVar.N3(true);
                }
            }
        }
    }
}
