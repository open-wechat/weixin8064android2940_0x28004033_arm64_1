package dz0;

import android.content.Context;
import android.content.Intent;
import android.util.Pair;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.mmdata.rpt.LiveEntranceShowStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.kr2;
import wq4.lk2;
import wq4.st2;
import wq4.u06;
import wq4.yq4;

@cv4.b
/* loaded from: classes9.dex */
public final class a8 extends bv4.w implements pp2.i9 {

    /* renamed from: d */
    public final LinkedList f217062d = new LinkedList();

    /* JADX WARN: Can't wrap try/catch for region: R(18:641|946|642|(1:644)(1:645)|646|(2:648|649)(1:650)|(10:934|651|(1:653)(1:654)|(1:656)|657|(1:659)(1:660)|661|(1:663)(1:664)|(1:666)|667)|936|674|(1:676)(1:677)|(3:680|(1:682)(1:683)|(3:686|(1:688)(1:689)|(15:691|(1:693)(1:694)|695|(1:697)(1:698)|(1:700)|701|(1:703)(1:704)|705|(1:707)(1:708)|(1:710)(1:711)|712|(1:714)(1:715)|716|(1:718)(1:719)|720))(1:685))(1:679)|724|(1:726)|727|(1:729)|730|(1:735)(1:732)|736) */
    /* JADX WARN: Code restructure failed: missing block: B:722:0x031d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:723:0x031e, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("HABBYGE-MALI.SnsFeedMonitor", "_getHellFeed, crash-2: " + r0.getMessage(), null);
     */
    /* JADX WARN: Removed duplicated region for block: B:521:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:540:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:676:0x02ac A[Catch: Exception -> 0x031d, TryCatch #2 {Exception -> 0x031d, blocks: (B:674:0x02a8, B:676:0x02ac, B:680:0x02b6, B:682:0x02ba, B:686:0x02c7, B:688:0x02cb, B:691:0x02d3, B:693:0x02d7, B:695:0x02dd, B:697:0x02e1, B:701:0x02e8, B:703:0x02ee, B:705:0x02f4, B:707:0x02f8, B:712:0x0301, B:714:0x0309, B:716:0x030f, B:718:0x0313, B:720:0x0317), top: B:936:0x02a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:677:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x02b6 A[Catch: Exception -> 0x031d, TryCatch #2 {Exception -> 0x031d, blocks: (B:674:0x02a8, B:676:0x02ac, B:680:0x02b6, B:682:0x02ba, B:686:0x02c7, B:688:0x02cb, B:691:0x02d3, B:693:0x02d7, B:695:0x02dd, B:697:0x02e1, B:701:0x02e8, B:703:0x02ee, B:705:0x02f4, B:707:0x02f8, B:712:0x0301, B:714:0x0309, B:716:0x030f, B:718:0x0313, B:720:0x0317), top: B:936:0x02a8 }] */
    /* JADX WARN: Removed duplicated region for block: B:726:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:732:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:802:0x04cf A[Catch: Exception -> 0x0518, TryCatch #3 {Exception -> 0x0518, blocks: (B:800:0x04cb, B:802:0x04cf, B:804:0x04d8, B:806:0x04de), top: B:938:0x04cb }] */
    /* JADX WARN: Removed duplicated region for block: B:803:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:806:0x04de A[Catch: Exception -> 0x0518, TRY_LEAVE, TryCatch #3 {Exception -> 0x0518, blocks: (B:800:0x04cb, B:802:0x04cf, B:804:0x04d8, B:806:0x04de), top: B:938:0x04cb }] */
    /* JADX WARN: Removed duplicated region for block: B:808:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:811:0x04ec A[Catch: Exception -> 0x0516, TryCatch #4 {Exception -> 0x0516, blocks: (B:809:0x04e8, B:811:0x04ec, B:815:0x04f4, B:817:0x04fc, B:819:0x0502, B:821:0x0506, B:825:0x050d), top: B:940:0x04e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:812:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:814:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x04fc A[Catch: Exception -> 0x0516, TryCatch #4 {Exception -> 0x0516, blocks: (B:809:0x04e8, B:811:0x04ec, B:815:0x04f4, B:817:0x04fc, B:819:0x0502, B:821:0x0506, B:825:0x050d), top: B:940:0x04e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:818:0x0501  */
    /* JADX WARN: Removed duplicated region for block: B:821:0x0506 A[Catch: Exception -> 0x0516, TryCatch #4 {Exception -> 0x0516, blocks: (B:809:0x04e8, B:811:0x04ec, B:815:0x04f4, B:817:0x04fc, B:819:0x0502, B:821:0x0506, B:825:0x050d), top: B:940:0x04e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:824:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:834:0x0533 A[Catch: Exception -> 0x05a4, TryCatch #5 {Exception -> 0x05a4, blocks: (B:832:0x052f, B:834:0x0533, B:838:0x053d, B:840:0x0541, B:844:0x054e, B:846:0x0552, B:849:0x055a, B:851:0x055e, B:853:0x0564, B:855:0x0568, B:859:0x056f, B:861:0x0575, B:863:0x057b, B:865:0x057f, B:870:0x0588, B:872:0x0590, B:874:0x0596, B:876:0x059a, B:878:0x059e), top: B:942:0x052f }] */
    /* JADX WARN: Removed duplicated region for block: B:835:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:837:0x053b  */
    /* JADX WARN: Removed duplicated region for block: B:838:0x053d A[Catch: Exception -> 0x05a4, TryCatch #5 {Exception -> 0x05a4, blocks: (B:832:0x052f, B:834:0x0533, B:838:0x053d, B:840:0x0541, B:844:0x054e, B:846:0x0552, B:849:0x055a, B:851:0x055e, B:853:0x0564, B:855:0x0568, B:859:0x056f, B:861:0x0575, B:863:0x057b, B:865:0x057f, B:870:0x0588, B:872:0x0590, B:874:0x0596, B:876:0x059a, B:878:0x059e), top: B:942:0x052f }] */
    /* JADX WARN: Removed duplicated region for block: B:884:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:887:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:888:0x05f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:894:0x0603  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:961:0x066d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ba(android.view.View r19, java.lang.Object r20, int r21, int r22, int r23, long r24, java.lang.String r26, int r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.a8.Ba(android.view.View, java.lang.Object, int, int, int, long, java.lang.String, int, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0043 A[PHI: r4
  0x0043: PHI (r4v22 yc2.u1) = (r4v17 yc2.u1), (r4v18 yc2.u1), (r4v19 yc2.u1), (r4v20 yc2.u1), (r4v21 yc2.u1) binds: [B:83:0x0041, B:86:0x004b, B:89:0x0054, B:92:0x005d, B:95:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x006e A[PHI: r4
  0x006e: PHI (r4v10 yc2.x3) = (r4v2 yc2.x3), (r4v3 yc2.x3), (r4v4 yc2.x3), (r4v5 yc2.x3), (r4v6 yc2.x3), (r4v6 yc2.x3) binds: [B:98:0x006c, B:101:0x0074, B:104:0x007a, B:107:0x0080, B:110:0x0086, B:113:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ca(long r35, long r37, java.lang.String r39, int r40, int r41, long r42, java.lang.String r44, int r45, int r46, java.lang.String r47, java.lang.String r48, long r49, int r51, java.lang.String r52, java.lang.String r53) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.a8.Ca(long, long, java.lang.String, int, int, long, java.lang.String, int, int, java.lang.String, java.lang.String, long, int, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Fa(long r37, long r39, java.lang.String r41, java.lang.String r42, long r43, java.lang.String r45, int r46, java.lang.String r47, java.lang.String r48) {
        /*
            r36 = this;
            r0 = r48
            java.lang.String r1 = "nickname"
            r14 = r42
            kotlin.jvm.internal.o.g(r14, r1)
            java.lang.String r1 = "chnlExtra"
            r12 = r47
            kotlin.jvm.internal.o.g(r12, r1)
            java.lang.String r1 = "sessionBuffer"
            kotlin.jvm.internal.o.g(r0, r1)
            yc2.u1 r1 = yc2.u1.f434586f
            r2 = 2
            int r2 = (r43 > r2 ? 1 : (r43 == r2 ? 0 : -1))
            if (r2 != 0) goto L20
            goto L45
        L20:
            yc2.u1 r2 = yc2.u1.f434599v
            r3 = 14
            int r3 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r3 != 0) goto L29
            goto L43
        L29:
            yc2.u1 r2 = yc2.u1.f434600w
            r3 = 15
            int r3 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r3 != 0) goto L32
            goto L43
        L32:
            yc2.u1 r2 = yc2.u1.f434601x
            r3 = 16
            int r3 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r3 != 0) goto L3b
            goto L43
        L3b:
            yc2.u1 r2 = yc2.u1.f434602y
            r3 = 17
            int r3 = (r43 > r3 ? 1 : (r43 == r3 ? 0 : -1))
            if (r3 != 0) goto L45
        L43:
            r11 = r2
            goto L46
        L45:
            r11 = r1
        L46:
            java.lang.Class<pp2.qa> r1 = pp2.qa.class
            bv4.m r1 = bv4.n0.c(r1)
            pp2.qa r1 = (pp2.qa) r1
            java.lang.String r2 = ""
            if (r41 != 0) goto L54
            r4 = r2
            goto L56
        L54:
            r4 = r41
        L56:
            java.lang.String r6 = ah0.v.t(r37)
            if (r45 != 0) goto L5f
            r18 = r2
            goto L61
        L5f:
            r18 = r45
        L61:
            yc2.d0 r9 = new yc2.d0
            r2 = r9
            r3 = 0
            r5 = 0
            r13 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r22 = 0
            r23 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 67034368(0x3fedd00, float:1.4979517E-36)
            r34 = 0
            r7 = r37
            r35 = r9
            r9 = r39
            r12 = r18
            r14 = r42
            r18 = r46
            r21 = r47
            r2.<init>(r3, r4, r5, r6, r7, r9, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r25, r26, r27, r29, r30, r31, r32, r33, r34)
            yc2.h0 r1 = (yc2.h0) r1
            r1.getClass()
            yc2.d r1 = yc2.h0.f433914m
            r2 = r35
            r1.h(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.a8.Fa(long, long, java.lang.String, java.lang.String, long, java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    public void Ia(String eid, int i16, JSONObject jSONObject, al2 al2Var) throws JSONException {
        kotlin.jvm.internal.o.g(eid, "eid");
        fk2.p5.e(fk2.p5.f230556a, al2Var, eid, i16, jSONObject, false, 16, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:333:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Ka(boolean r48, int r49, int r50, pp2.h9 r51) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1044
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dz0.a8.Ka(boolean, int, int, pp2.h9):void");
    }

    public void Ma(String source, boolean z16, boolean z17, pp2.h9 dslRenderInfo) throws JSONException {
        kr2 kr2Var;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        kr2 kr2VarG0;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar2;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(dslRenderInfo, "dslRenderInfo");
        boolean zH = ((w6) bv4.n0.c(w6.class)).ke().H();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRedDotLogic", "reportFinderPageFinderLiveRedDotExpose source=" + source + " isEnableShowRedDot=" + zH + " isEnableEntrance=" + z17 + " ignoreDuplicatedId=" + z16, null);
        if (zH && z17) {
            kr2 kr2Var2 = dslRenderInfo.f329477g;
            String str = kr2Var2 != null ? kr2Var2.f403377i : null;
            if (kotlin.jvm.internal.o.b(str, "FinderLiveEntrance")) {
                kr2Var = dslRenderInfo.f329477g;
                raVar = dslRenderInfo.f329476f;
            } else {
                kr2Var = null;
                raVar = null;
            }
            com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("FinderLiveEntrance");
            StringBuilder sb6 = new StringBuilder("reportFinderPageFinderLiveRedDotExpose dslPath=");
            sb6.append(str);
            sb6.append(" tipIdForPrf=");
            sb6.append(raVar != null ? raVar.field_tipsId : null);
            sb6.append(" tipIdForMrg=");
            sb6.append(raVarI0 != null ? raVarI0.field_tipsId : null);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRedDotLogic", sb6.toString(), null);
            if (kr2Var == null || raVar == null) {
                kr2VarG0 = ((w6) bv4.n0.c(w6.class)).ke().G0("FinderLiveEntrance");
                raVar2 = raVarI0;
            } else {
                kr2VarG0 = kr2Var;
                raVar2 = raVar;
            }
            lk2 lk2Var = raVar2 != null ? raVar2.field_ctrInfo : null;
            if (kr2VarG0 == null || lk2Var == null) {
                return;
            }
            String str2 = lk2Var.f404138h;
            if (!kotlin.jvm.internal.o.b(com.tencent.mm.plugin.finder.extension.reddot.q9.f100011i, str2) || z16) {
                String str3 = "8001-" + kc.c();
                StringBuilder sb7 = new StringBuilder();
                ((v00.s) ((bc.n) bv4.n0.c(bc.n.class))).getClass();
                sb7.append(jg2.a.f279819a.a(0, 0));
                sb7.append('-');
                sb7.append(kc.c());
                String string = sb7.toString();
                StringBuilder sb8 = new StringBuilder("reportFinderPageFinderLiveRedDotExpose tipId=");
                sb8.append(raVar2 != null ? raVar2.field_tipsId : null);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderRedDotLogic", sb8.toString(), null);
                fk2.q2 q2Var = fk2.q2.f230565a;
                kotlin.jvm.internal.o.d(raVar2);
                fk2.q2.g(q2Var, "1", raVar2, kr2VarG0, 1, "", 0, str3, string, 0, dslRenderInfo, 256, null);
                if (str2 == null) {
                    str2 = "";
                }
                com.tencent.mm.plugin.finder.extension.reddot.q9.f100011i = str2;
            }
        }
    }

    public void Na(int i16) {
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1309L, i16, 1L);
        g0Var.c(19212, Integer.valueOf(i16), Long.valueOf(kc.a()));
    }

    public void Pa(int i16, Intent intent) {
        if ((i16 == 2 || i16 == 4) && intent != null) {
            intent.putExtra("enter_finder_home_ui_type", i16);
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_REPORT_SDK_SPECIAL_SOURCE_INT_SYNC, Integer.valueOf(i16));
    }

    public void Ra(List feedIdList, boolean z16) {
        kotlin.jvm.internal.o.g(feedIdList, "feedIdList");
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = new LinkedList();
        Iterator it = feedIdList.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            u06 u06Var = new u06();
            if (z16) {
                u06Var.set(14, Long.valueOf(ah0.v.Y((String) pair.first)));
                u06Var.set(15, (String) pair.second);
            } else {
                u06Var.set(0, Long.valueOf(ah0.v.Y((String) pair.first)));
                u06Var.set(4, (String) pair.second);
            }
            yq4 yq4Var = new yq4();
            yq4Var.set(4, Integer.valueOf(yq4Var.getInteger(4) + 1));
            yq4Var.set(7, 1);
            u06Var.set(3, yq4Var);
            ((LinkedList) h0Var.f292782d).add(u06Var);
        }
        new g32.o2((List) h0Var.f292782d, null).j().H(new z7(h0Var));
    }

    public void Sa(st2 videoInfo) {
        kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
        LinkedList linkedList = this.f217062d;
        fk2.d4 d4Var = (fk2.d4) ph5.n0.X(linkedList);
        if (linkedList.size() > 20) {
            vc5.g.c("startPlayVideoInMp", "startPlayVideoInMp remove:".concat(ah0.v.t(((fk2.d4) linkedList.getFirst()).f230251a)));
            linkedList.remove(0);
        }
        if (d4Var != null) {
            linkedList.remove(d4Var);
        }
        FinderObject finderObject = (FinderObject) videoInfo.getCustom(0);
        if (finderObject != null) {
            linkedList.add(new fk2.d4(finderObject.getId(), kc.c(), FinderItem.Companion.a(finderObject, 0), null, false, null, 56, null));
        }
    }

    public al2 aa(Context context) {
        jz jzVar;
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        if (jzVar != null) {
            return jzVar.J3();
        }
        return null;
    }

    public void da(Context context, int i16, int i17) {
        jz jzVar;
        kotlin.jvm.internal.o.g(context, "context");
        if (context instanceof MMFragmentActivity) {
            jzVar = (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class);
        } else {
            jzVar = null;
        }
        jz jzVar2 = jzVar;
        if (jzVar2 != null) {
            jz.X3(jzVar2, i16, i17, null, 4, null);
        }
    }

    public void fa(Context context, Intent intent, long j16, String str, int i16, int i17, boolean z16, int i18) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        jz.f126821y1.d(context, intent, j16, str, i16, i17, z16, i18);
    }

    public void ga(int i16) {
        int i17;
        LiveEntranceShowStruct liveEntranceShowStruct = new LiveEntranceShowStruct();
        String strS = nt0.w1.s();
        kotlin.jvm.internal.o.f(strS, "getUsernameFromUserInfo(...)");
        com.tencent.mm.storage.e2 e2VarG0 = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().G0(bj0.a.f16424a);
        boolean z16 = false;
        if (e2VarG0 != null && e2VarG0.O0(strS)) {
            i17 = 2;
        } else {
            if (e2VarG0 != null && e2VarG0.R0(strS)) {
                z16 = true;
            }
            i17 = z16 ? 1 : 3;
        }
        liveEntranceShowStruct.f55753f = i17;
        liveEntranceShowStruct.f55752e = liveEntranceShowStruct.b("roomid", bj0.a.f16424a, true);
        liveEntranceShowStruct.f55751d = 1L;
        liveEntranceShowStruct.f55754g = i16;
        liveEntranceShowStruct.k();
    }

    public void ma() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveAnchorIDKeyStat", "markAnchorClickIconEnterLive", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1380L, 0L, 1L);
    }

    public void sa(String currUI, com.tencent.mm.plugin.finder.extension.reddot.ra ctrInfo, kr2 showInfo, int i16, String contextId, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(currUI, "currUI");
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        kotlin.jvm.internal.o.g(showInfo, "showInfo");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        fk2.q2.f230565a.e(currUI, ctrInfo, showInfo, i16, contextId, i17, i18, i19);
    }

    public void ya(int i16, int i17, long j16, Map map) {
        ((yc2.h0) ((pp2.qa) bv4.n0.c(pp2.qa.class))).Pa(i16, i17, j16, map);
    }
}
