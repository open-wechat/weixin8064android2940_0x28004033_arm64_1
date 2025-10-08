package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import wq4.ad2;
import wq4.jp1;
import wq4.ls1;
import wq4.ns1;
import wq4.ps1;
import wq4.q04;
import wq4.th1;
import wq4.tz3;
import wq4.vq0;

/* loaded from: classes3.dex */
public final class nf extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f102706d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qf f102707e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf(long j16, qf qfVar) {
        super(1);
        this.f102706d = j16;
        this.f102707e = qfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v29, types: [com.tencent.mm.protobuf.e, wq4.th1] */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.tencent.mm.protocal.protobuf.FinderContact, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [com.tencent.mm.protobuf.e] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v59 */
    /* JADX WARN: Type inference failed for: r9v60 */
    /* JADX WARN: Type inference failed for: r9v61, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v65 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v84 */
    /* JADX WARN: Type inference failed for: r9v85 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /* JADX WARN: Type inference failed for: r9v87 */
    /* JADX WARN: Type inference failed for: r9v88 */
    @Override // di5.l
    public Object invoke(Object obj) {
        String nonceId;
        vq0 vq0Var;
        LinkedList<ad2> list;
        int i16;
        int i17;
        Object[] objArr;
        int i18;
        di5.l lVar;
        ns1 ns1Var;
        LinkedList<ls1> list2;
        int i19;
        String nickname;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        ns1 ns1Var2;
        LinkedList<ps1> list3;
        int i26;
        String nickname2;
        FinderContact finderContact4;
        FinderContact finderContact5;
        FinderContact finderContact6;
        FinderContact finderContact7;
        FinderContact finderContact8;
        FinderContact finderContact9;
        FinderContact finderContact10;
        String username;
        ns1 ns1Var3;
        ps1 ps1Var;
        int i27;
        String nickname3;
        int i28;
        String nickname4;
        FinderContact finderContact11;
        FinderContact finderContact12;
        FinderContact finderContact13;
        ns1 ns1Var4;
        FinderContact finderContact14;
        FinderContact finderContact15;
        FinderContact finderContact16;
        FinderContact finderContact17;
        String username2;
        tz3 tz3Var;
        String str;
        String userName;
        String string;
        LinkedList<q04> mediaList;
        ns1 ns1Var5;
        ps1 ps1Var2;
        ns1 ns1Var6;
        LinkedList list4;
        tz3 tz3Var2;
        LinkedList list5;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f102706d;
        qf qfVar = this.f102707e;
        String strH = qfVar.h();
        StringBuilder sb6 = new StringBuilder("tryFetchMicUserInfo rsp feedId : ");
        FeedData feedData = qfVar.f102964e;
        sb6.append(ah0.v.t(feedData != null ? feedData.getFeedId() : 0L));
        sb6.append(" consumeTime: ");
        sb6.append(jCurrentTimeMillis);
        Object[] objArr2 = null;
        com.tencent.mm.sdk.platformtools.m2.j(strH, sb6.toString(), null);
        if (fVar == null) {
            return null;
        }
        int i29 = 0;
        qfVar.f102965f = false;
        String strH2 = qfVar.h();
        StringBuilder sb7 = new StringBuilder("tryFetchMicUserInfoResp errType:");
        sb7.append(Integer.valueOf(fVar.f66520a));
        sb7.append(" errCode:");
        sb7.append(Integer.valueOf(fVar.f66521b));
        sb7.append(" feedId:");
        FeedData feedData2 = qfVar.f102964e;
        sb7.append(ah0.v.t(feedData2 != null ? feedData2.getFeedId() : 0L));
        sb7.append(" nonceId:");
        FeedData feedData3 = qfVar.f102964e;
        if (feedData3 == null || (nonceId = feedData3.getNonceId()) == null) {
            nonceId = "";
        }
        sb7.append(nonceId);
        sb7.append(" result:");
        vq0 vq0Var2 = (vq0) fVar.f66523d;
        int i36 = 1;
        sb7.append((vq0Var2 == null || (list5 = vq0Var2.getList(1)) == null) ? null : Integer.valueOf(list5.size()));
        com.tencent.mm.sdk.platformtools.m2.j(strH2, sb7.toString(), null);
        if (fVar.f66520a == 0) {
            if ((fVar.f66521b == 0) && (vq0Var = (vq0) fVar.f66523d) != null && (list = vq0Var.getList(1)) != null) {
                for (ad2 ad2Var : list) {
                    long j16 = ad2Var.getLong(i29);
                    FeedData feedData4 = qfVar.f102964e;
                    Object objValueOf = feedData4 != null ? Long.valueOf(feedData4.getFeedId()) : objArr2;
                    String strH3 = qfVar.h();
                    ?? sb8 = new StringBuilder("tryFetchMicUserInfo respObjId:");
                    sb8.append(j16);
                    sb8.append(" localObjId:");
                    sb8.append(objValueOf);
                    sb8.append(" anchorUserId:");
                    jp1 jp1Var = (jp1) ad2Var.getCustom(i36);
                    sb8.append((jp1Var == null || (tz3Var2 = (tz3) jp1Var.getCustom(23)) == null) ? objArr2 : tz3Var2.f411178n);
                    sb8.append(" feedId: ");
                    FeedData feedData5 = qfVar.f102964e;
                    sb8.append(ah0.v.t(feedData5 != null ? feedData5.getFeedId() : 0L));
                    sb8.append(" micAudienceSize: ");
                    jp1 jp1Var2 = (jp1) ad2Var.getCustom(i36);
                    sb8.append((jp1Var2 == null || (ns1Var6 = (ns1) jp1Var2.getCustom(30)) == null || (list4 = ns1Var6.getList(6)) == null) ? objArr2 : Integer.valueOf(list4.size()));
                    sb8.append(" pkData: ");
                    jp1 jp1Var3 = (jp1) ad2Var.getCustom(i36);
                    sb8.append((jp1Var3 == null || (ns1Var5 = (ns1) jp1Var3.getCustom(30)) == null || (ps1Var2 = (ps1) ns1Var5.getCustom(7)) == null) ? objArr2 : ps1Var2.getString(2));
                    com.tencent.mm.sdk.platformtools.m2.j(strH3, sb8.toString(), objArr2);
                    if (com.tencent.mm.sdk.platformtools.x8.C0(Long.valueOf(j16), objValueOf)) {
                        FeedData feedData6 = qfVar.f102964e;
                        ?? r66 = (feedData6 == null || (mediaList = feedData6.getMediaList()) == null) ? objArr2 : (q04) ph5.n0.X(mediaList);
                        ?? sb9 = new StringBuilder();
                        ?? string2 = r66 != 0 ? r66.getString(16) : objArr2;
                        if (string2 == 0) {
                            string2 = "";
                        }
                        sb9.append(string2);
                        ?? string3 = r66 != 0 ? r66.getString(20) : objArr2;
                        if (string3 == 0) {
                            string3 = "";
                        }
                        sb9.append(string3);
                        String string4 = sb9.toString();
                        if (com.tencent.mm.sdk.platformtools.x8.K0(string4)) {
                            ?? sb10 = new StringBuilder();
                            ?? string5 = r66 != 0 ? r66.getString(i36) : objArr2;
                            if (string5 == 0) {
                                string5 = "";
                            }
                            sb10.append(string5);
                            if (r66 == 0 || (string = r66.getString(19)) == null) {
                                string = "";
                            }
                            sb10.append(string);
                            string4 = sb10.toString();
                        }
                        qfVar.f102977r = string4;
                        jp1 jp1Var4 = (jp1) ad2Var.getCustom(i36);
                        HashMap map = qfVar.f102976q;
                        if (jp1Var4 != null && (tz3Var = (tz3) jp1Var4.getCustom(23)) != null && (str = tz3Var.f411178n) != null) {
                            pp2.a aVar = qfVar.f102966g;
                            aVar.getClass();
                            aVar.f329396a = str;
                            pp2.a aVar2 = qfVar.f102966g;
                            FeedData feedData7 = qfVar.f102964e;
                            if (feedData7 == null || (userName = feedData7.getUserName()) == null) {
                                userName = "";
                            }
                            aVar2.getClass();
                            aVar2.f329397b = userName;
                            String strE = qfVar.e();
                            FeedData feedData8 = qfVar.f102964e;
                            ?? userName2 = feedData8 != null ? feedData8.getUserName() : objArr2;
                            FeedData feedData9 = qfVar.f102964e;
                            ?? nickname5 = feedData9 != null ? feedData9.getNickname() : objArr2;
                            String str2 = qfVar.f102977r;
                            th1 th1Var = qfVar.f102975p;
                            th1 th1Var2 = th1Var;
                            if (th1Var == null) {
                                ?? th1Var3 = new th1();
                                ?? finderContact18 = new FinderContact();
                                finderContact18.setHeadUrl(qfVar.e());
                                FeedData feedData10 = qfVar.f102964e;
                                finderContact18.setUsername(feedData10 != null ? feedData10.getUserName() : objArr2);
                                FeedData feedData11 = qfVar.f102964e;
                                finderContact18.setNickname(feedData11 != null ? feedData11.getNickname() : objArr2);
                                th1Var3.set(0, finderContact18);
                                th1Var2 = th1Var3;
                            }
                            map.put(str, new xd2.p(str, strE, userName2, nickname5, 0, null, null, false, 0, null, null, 0, 0, false, str2, false, 0L, th1Var2, false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147336128, null));
                        }
                        List pkAnchorData = qfVar.f102967h;
                        pkAnchorData.clear();
                        jp1 jp1Var5 = (jp1) ad2Var.getCustom(i36);
                        int i37 = 3;
                        if (jp1Var5 == null || (ns1Var3 = (ns1) jp1Var5.getCustom(30)) == null || (ps1Var = (ps1) ns1Var3.getCustom(7)) == null) {
                            i16 = i36;
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "tryFetchMicUserInfo pkAnchorUserId:" + ps1Var.getString(2), objArr2);
                            String string6 = ps1Var.getString(2);
                            if (string6 != null) {
                                th1 th1Var4 = (th1) ps1Var.getCustom(3);
                                pp2.a aVar3 = new pp2.a(string6, (th1Var4 == null || (finderContact17 = (FinderContact) th1Var4.getCustom(0)) == null || (username2 = finderContact17.getUsername()) == null) ? "" : username2, false, null, null, 24, null);
                                kotlin.jvm.internal.o.f(pkAnchorData, "pkAnchorData");
                                ah0.v.H(pkAnchorData, new kf(aVar3));
                                pkAnchorData.add(aVar3);
                                th1 th1Var5 = (th1) ps1Var.getCustom(3);
                                String headUrl = (th1Var5 == null || (finderContact16 = (FinderContact) th1Var5.getCustom(0)) == null) ? null : finderContact16.getHeadUrl();
                                th1 th1Var6 = (th1) ps1Var.getCustom(3);
                                String username3 = (th1Var6 == null || (finderContact15 = (FinderContact) th1Var6.getCustom(0)) == null) ? null : finderContact15.getUsername();
                                th1 th1Var7 = (th1) ps1Var.getCustom(3);
                                if (th1Var7 == null || (finderContact14 = (FinderContact) th1Var7.getCustom(0)) == null) {
                                    i27 = 1;
                                    nickname3 = null;
                                } else {
                                    nickname3 = finderContact14.getNickname();
                                    i27 = 1;
                                }
                                jp1 jp1Var6 = (jp1) ad2Var.getCustom(i27);
                                int integer = (jp1Var6 == null || (ns1Var4 = (ns1) jp1Var6.getCustom(30)) == null) ? 0 : ns1Var4.getInteger(i27);
                                th1 th1Var8 = (th1) ps1Var.getCustom(3);
                                map.put(string6, new xd2.p(string6, headUrl, username3, nickname3, integer, null, null, true, 0, null, null, 0, 0, false, th1Var8 != null ? th1Var8.getString(8) : null, false, 0L, null, false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147467072, null));
                                LinkedList<ls1> list6 = ps1Var.getList(5);
                                if (list6 != null) {
                                    for (ls1 ls1Var : list6) {
                                        com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "tryFetchMicUserInfo audienceUserId:" + ls1Var.getString(2), null);
                                        String string7 = ls1Var.getString(2);
                                        if (string7 != null) {
                                            th1 th1Var9 = (th1) ls1Var.getCustom(0);
                                            String headUrl2 = (th1Var9 == null || (finderContact13 = (FinderContact) th1Var9.getCustom(0)) == null) ? null : finderContact13.getHeadUrl();
                                            th1 th1Var10 = (th1) ls1Var.getCustom(0);
                                            String username4 = (th1Var10 == null || (finderContact12 = (FinderContact) th1Var10.getCustom(0)) == null) ? null : finderContact12.getUsername();
                                            th1 th1Var11 = (th1) ls1Var.getCustom(0);
                                            if (th1Var11 == null || (finderContact11 = (FinderContact) th1Var11.getCustom(0)) == null) {
                                                i28 = 1;
                                                nickname4 = null;
                                            } else {
                                                nickname4 = finderContact11.getNickname();
                                                i28 = 1;
                                            }
                                            map.put(string7, new xd2.p(string7, headUrl2, username4, nickname4, ls1Var.getInteger(i28), null, null, false, 0, null, null, 0, 0, false, null, false, 0L, null, false, Boolean.TRUE, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2146959296, null));
                                        }
                                    }
                                }
                            }
                            i16 = 1;
                        }
                        jp1 jp1Var7 = (jp1) ad2Var.getCustom(i16);
                        if (jp1Var7 != null && (ns1Var2 = (ns1) jp1Var7.getCustom(30)) != null && (list3 = ns1Var2.getList(13)) != null) {
                            com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "tryFetchMicUserInfo new pk size:" + list3.size(), null);
                            for (ps1 ps1Var3 : list3) {
                                String string8 = ps1Var3.getString(2);
                                if (string8 != null) {
                                    th1 th1Var12 = (th1) ps1Var3.getCustom(i37);
                                    pp2.a aVar4 = new pp2.a(string8, (th1Var12 == null || (finderContact10 = (FinderContact) th1Var12.getCustom(0)) == null || (username = finderContact10.getUsername()) == null) ? "" : username, false, null, null, 24, null);
                                    kotlin.jvm.internal.o.f(pkAnchorData, "pkAnchorData");
                                    ah0.v.H(pkAnchorData, new kf(aVar4));
                                    pkAnchorData.add(aVar4);
                                    th1 th1Var13 = (th1) ps1Var3.getCustom(i37);
                                    String headUrl3 = (th1Var13 == null || (finderContact9 = (FinderContact) th1Var13.getCustom(0)) == null) ? null : finderContact9.getHeadUrl();
                                    th1 th1Var14 = (th1) ps1Var3.getCustom(i37);
                                    String username5 = (th1Var14 == null || (finderContact8 = (FinderContact) th1Var14.getCustom(0)) == null) ? null : finderContact8.getUsername();
                                    th1 th1Var15 = (th1) ps1Var3.getCustom(i37);
                                    String nickname6 = (th1Var15 == null || (finderContact7 = (FinderContact) th1Var15.getCustom(0)) == null) ? null : finderContact7.getNickname();
                                    th1 th1Var16 = (th1) ps1Var3.getCustom(i37);
                                    map.put(string8, new xd2.p(string8, headUrl3, username5, nickname6, 2, null, null, true, 0, null, null, 0, 0, false, th1Var16 != null ? th1Var16.getString(8) : null, false, 0L, null, false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147467072, null));
                                    LinkedList<ls1> list7 = ps1Var3.getList(5);
                                    if (list7 != null) {
                                        for (ls1 ls1Var2 : list7) {
                                            com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "tryFetchMicUserInfo pkAnchor: " + string8 + " audienceUserId:" + ls1Var2.getString(2), null);
                                            String string9 = ls1Var2.getString(2);
                                            if (string9 != null) {
                                                th1 th1Var17 = (th1) ls1Var2.getCustom(0);
                                                String headUrl4 = (th1Var17 == null || (finderContact6 = (FinderContact) th1Var17.getCustom(0)) == null) ? null : finderContact6.getHeadUrl();
                                                th1 th1Var18 = (th1) ls1Var2.getCustom(0);
                                                String username6 = (th1Var18 == null || (finderContact5 = (FinderContact) th1Var18.getCustom(0)) == null) ? null : finderContact5.getUsername();
                                                th1 th1Var19 = (th1) ls1Var2.getCustom(0);
                                                if (th1Var19 == null || (finderContact4 = (FinderContact) th1Var19.getCustom(0)) == null) {
                                                    i26 = 1;
                                                    nickname2 = null;
                                                } else {
                                                    nickname2 = finderContact4.getNickname();
                                                    i26 = 1;
                                                }
                                                map.put(string9, new xd2.p(string9, headUrl4, username6, nickname2, ls1Var2.getInteger(i26), "", null, false, 0, null, null, 0, 0, false, null, false, 0L, null, false, Boolean.TRUE, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2146959296, null));
                                            }
                                        }
                                    }
                                }
                                i37 = 3;
                            }
                        }
                        jp1 jp1Var8 = (jp1) ad2Var.getCustom(1);
                        if (jp1Var8 != null && (ns1Var = (ns1) jp1Var8.getCustom(30)) != null && (list2 = ns1Var.getList(6)) != null) {
                            for (ls1 ls1Var3 : list2) {
                                com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "tryFetchMicUserInfo audienceUserId:" + ls1Var3.getString(2), null);
                                String string10 = ls1Var3.getString(2);
                                if (string10 != null) {
                                    th1 th1Var20 = (th1) ls1Var3.getCustom(0);
                                    String headUrl5 = (th1Var20 == null || (finderContact3 = (FinderContact) th1Var20.getCustom(0)) == null) ? null : finderContact3.getHeadUrl();
                                    th1 th1Var21 = (th1) ls1Var3.getCustom(0);
                                    String username7 = (th1Var21 == null || (finderContact2 = (FinderContact) th1Var21.getCustom(0)) == null) ? null : finderContact2.getUsername();
                                    th1 th1Var22 = (th1) ls1Var3.getCustom(0);
                                    if (th1Var22 == null || (finderContact = (FinderContact) th1Var22.getCustom(0)) == null) {
                                        i19 = 1;
                                        nickname = null;
                                    } else {
                                        nickname = finderContact.getNickname();
                                        i19 = 1;
                                    }
                                    map.put(string10, new xd2.p(string10, headUrl5, username7, nickname, ls1Var3.getInteger(i19), null, null, false, 0, null, null, 0, 0, false, null, false, 0L, (th1) ls1Var3.getCustom(0), false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147352512, null));
                                }
                            }
                        }
                        i17 = 0;
                        objArr = null;
                        qfVar.i(qfVar.f102974o, null);
                        i18 = 1;
                        qfVar.r(true);
                        HashMap map2 = qfVar.f102984y;
                        Set<Map.Entry> setEntrySet = map2.entrySet();
                        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
                        for (Map.Entry entry : setEntrySet) {
                            xd2.p pVar = (xd2.p) map.get(entry.getKey());
                            if (pVar != null && (lVar = (di5.l) entry.getValue()) != null) {
                                lVar.invoke(pVar);
                            }
                        }
                        map2.clear();
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j(qfVar.h(), "respLiveId != localLiveId, skip!", objArr2);
                        objArr = objArr2;
                        i18 = i36;
                        i17 = 0;
                    }
                    i36 = i18;
                    objArr2 = objArr;
                    i29 = i17;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
