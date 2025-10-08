package com.tencent.mm.plugin.finder.live.widget;

import android.os.Bundle;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.th1;
import wq4.wl2;

/* loaded from: classes3.dex */
public final class zk extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ kl f113803d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk(kl klVar) {
        super(2);
        this.f113803d = klVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        Object next;
        ArrayList arrayList;
        Object next2;
        int iIntValue = ((Number) obj).intValue();
        wl2 searchInfo = (wl2) obj2;
        kotlin.jvm.internal.o.g(searchInfo, "searchInfo");
        StringBuilder sb6 = new StringBuilder("invite search panel item click, nickname:");
        FinderContact finderContact = (FinderContact) searchInfo.getCustom(0);
        oh5.f0 f0Var = null;
        sb6.append(finderContact != null ? finderContact.getNickname() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", sb6.toString(), null);
        FinderContact finderContact2 = (FinderContact) searchInfo.getCustom(0);
        if (finderContact2 != null) {
            kl klVar = this.f113803d;
            String username = finderContact2.getUsername();
            List list = ((zd2.d4) klVar.f112327f.P0(zd2.d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422721c, username)) {
                        break;
                    }
                }
            }
            if (next != null) {
                aj0.c cVar = klVar.f112326e;
                aj0.b bVar = aj0.b.f3843y3;
                Bundle bundle = new Bundle();
                String username2 = finderContact2.getUsername();
                if (username2 == null) {
                    username2 = "";
                }
                bundle.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", username2);
                cVar.statusChange(bVar, bundle);
            } else if (((zd2.p2) klVar.f112327f.P0(zd2.p2.class)).D3(true)) {
                Bundle bundle2 = new Bundle();
                klVar.a();
                klVar.f112327f.C1();
                xd2.p pVar = (xd2.p) klVar.f112340v.get(finderContact2.getUsername());
                if (pVar != null) {
                    pVar.f422730l = 6;
                    th1 th1Var = pVar.f422736r;
                    if (th1Var != null) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putByteArray("PARAM_FINDER_LIVE_BYTES_DATA", th1Var.toByteArray());
                        klVar.f112326e.statusChange(aj0.b.J3, bundle3);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "invite search panel item click, accept pk, but selectUser.contact is null.", null);
                    }
                    klVar.f112338t.notifyDataSetChanged();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "invite search panel item click, accept pk.", null);
                } else {
                    List list2 = ((zd2.d4) klVar.f112327f.P0(zd2.d4.class)).f443699p;
                    if (list2 != null) {
                        synchronized (list2) {
                            Iterator it5 = list2.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next2 = null;
                                    break;
                                }
                                next2 = it5.next();
                                if (kotlin.jvm.internal.o.b(((xd2.p) next2).f422721c, finderContact2.getUsername())) {
                                    break;
                                }
                            }
                        }
                        xd2.p pVar2 = (xd2.p) next2;
                        if (pVar2 != null) {
                            if (pVar2.l()) {
                                pVar2.f422730l = 6;
                                aj0.c cVar2 = klVar.f112326e;
                                aj0.b bVar2 = aj0.b.f3843y3;
                                Bundle bundle4 = new Bundle();
                                String username3 = finderContact2.getUsername();
                                if (username3 == null) {
                                    username3 = "";
                                }
                                bundle4.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", username3);
                                cVar2.statusChange(bVar2, bundle4);
                            } else {
                                th1 th1Var2 = new th1();
                                th1Var2.set(0, finderContact2);
                                pVar2.f422730l = 6;
                                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "invite search panel item click, apply pk.", null);
                                bundle2.putByteArray("PARAM_FINDER_LIVE_BYTES_DATA", th1Var2.toByteArray());
                                bundle2.putInt("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE", 3);
                                klVar.f112326e.statusChange(aj0.b.I3, bundle2);
                            }
                            klVar.f112338t.notifyDataSetChanged();
                            f0Var = oh5.f0.f319900a;
                        }
                    }
                    if (f0Var == null) {
                        List list3 = ((zd2.d4) klVar.f112327f.P0(zd2.d4.class)).f443699p;
                        if (list3 != null) {
                            String headUrl = finderContact2.getHeadUrl();
                            String username4 = finderContact2.getUsername();
                            String nickname = finderContact2.getNickname();
                            FinderAuthInfo authInfo = finderContact2.getAuthInfo();
                            String signature = finderContact2.getSignature();
                            th1 th1Var3 = new th1();
                            th1Var3.set(0, finderContact2);
                            xd2.p pVar3 = new xd2.p("", headUrl, username4, nickname, 2, "", null, true, 0, authInfo, signature, 0, 0, false, "", false, 0L, th1Var3, false, null, null, 0, 0, null, null, 0L, null, 0, 0L, null, null, 2147334144, null);
                            pVar3.f422730l = 6;
                            list3.add(pVar3);
                        }
                        od2.b5 b5Var = klVar.f112338t;
                        List list4 = ((zd2.d4) klVar.f112327f.P0(zd2.d4.class)).f443699p;
                        kotlin.jvm.internal.o.f(list4, "<get-recomApplylinkMicUserList>(...)");
                        synchronized (list4) {
                            arrayList = new ArrayList();
                            for (Object obj3 : list4) {
                                if (((xd2.p) obj3).f422726h) {
                                    arrayList.add(obj3);
                                }
                            }
                        }
                        b5Var.w(arrayList);
                        th1 th1Var4 = new th1();
                        th1Var4.set(0, finderContact2);
                        klVar.f112338t.notifyDataSetChanged();
                        bundle2.putByteArray("PARAM_FINDER_LIVE_BYTES_DATA", th1Var4.toByteArray());
                        bundle2.putInt("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE", 3);
                        klVar.f112326e.statusChange(aj0.b.I3, bundle2);
                    }
                }
                ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434113q, finderContact2.getUsername(), -1, -1);
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveLinkInviteAnchorWidget", "onInviteAnchor click invalid pos: " + iIntValue + ", applyNick: " + finderContact2.getNickname(), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
