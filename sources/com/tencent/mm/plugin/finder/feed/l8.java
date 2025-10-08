package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.ky0;
import wq4.q04;
import wq4.wz0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class l8 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ s8 f101403a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f101404b;

    public l8(s8 s8Var, di5.a aVar) {
        this.f101403a = s8Var;
        this.f101404b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List dataList;
        sf2.j5 j5Var;
        r0 r0Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        DataBuffer<T> dataList2;
        r0 r0Var2;
        RecyclerView recyclerView3;
        androidx.recyclerview.widget.c2 adapter3;
        RecyclerView recyclerView4;
        androidx.recyclerview.widget.c2 adapter4;
        RecyclerView recyclerView5;
        androidx.recyclerview.widget.c2 adapter5;
        RecyclerView recyclerView6;
        androidx.recyclerview.widget.c2 adapter6;
        RecyclerView recyclerView7;
        androidx.recyclerview.widget.c2 adapter7;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        View f200111x;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderItem feedObject2;
        ym2.b0 b0Var;
        RecyclerView recyclerView8;
        androidx.recyclerview.widget.c2 adapter8;
        AbstractCollection dataList3;
        AbstractCollection dataList4;
        ky0 ky0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        fk2.p1 p1Var = fk2.p1.f230543a;
        s8 s8Var = this.f101403a;
        p1Var.l(s8Var.f101376m, false, false, false);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if ((i16 != 0 || fVar.f66521b != 0) && !j42.o.b(i16, fVar.f66521b)) {
            int i17 = fVar.f66521b;
            if (i17 != -4011 && i17 != -4033 && i17 != -4036 && i17 != -5002) {
                di5.p pVar = s8Var.C;
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(i17), fVar.f66522c);
                }
                p1Var.w(s8Var.f101376m, null);
                return f0Var;
            }
            cl2.k.f24702a.l(s8Var.f103126x);
            di5.p pVar2 = s8Var.C;
            if (pVar2 != null) {
                pVar2.invoke(Integer.valueOf(fVar.f66521b), fVar.f66522c);
            }
            fk2.p1.o(p1Var, s8Var.f101376m, false, null, false, 0L, false, 60, null);
            return f0Var;
        }
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        if (finderObject == null) {
            return null;
        }
        String str = ((com.tencent.mm.plugin.finder.ui.zk) s8Var).V;
        com.tencent.mm.sdk.platformtools.m2.j(str, "get feed detail success", null);
        s8Var.u0("get feed detail success", finderObject);
        MMActivity activity = s8Var.f101370d;
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        ((com.tencent.mm.plugin.finder.live.viewmodel.q9) ((pp2.s8) zVar.a(activity).c(pp2.s8.class))).B3(s8Var.f103128z, finderObject.getId());
        FinderContact finderContact = new FinderContact();
        FinderContact contact = finderObject.getContact();
        finderContact.setUsername(contact != null ? contact.getUsername() : null);
        FinderContact contact2 = finderObject.getContact();
        finderContact.setNickname(contact2 != null ? contact2.getNickname() : null);
        FinderContact contact3 = finderObject.getContact();
        finderContact.setHeadUrl(contact3 != null ? contact3.getHeadUrl() : null);
        FinderContact contact4 = finderObject.getContact();
        finderContact.setAuthInfo(contact4 != null ? contact4.getAuthInfo() : null);
        FinderContact contact5 = finderObject.getContact();
        finderContact.setExtInfo(contact5 != null ? contact5.getExtInfo() : null);
        String stringExtra = activity.getIntent().getStringExtra("KEY_FINDER_FORWARD_SOURCE");
        if (!(stringExtra == null || stringExtra.length() == 0)) {
            zd2 object_extend = finderObject.getObject_extend();
            if (object_extend != null) {
                if (((ky0) object_extend.getCustom(7)) == null) {
                    object_extend.set(7, new ky0());
                }
                ky0 ky0Var2 = (ky0) object_extend.getCustom(7);
                if (ky0Var2 != null) {
                    ky0Var2.set(0, stringExtra);
                }
            }
            StringBuilder sb6 = new StringBuilder("replace first finderForwardSource:");
            zd2 object_extend2 = finderObject.getObject_extend();
            sb6.append((object_extend2 == null || (ky0Var = (ky0) object_extend2.getCustom(7)) == null) ? null : ky0Var.getString(0));
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        }
        b32.g.m(b32.h.f11556a, finderContact, false, 2, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
        h0Var.f292782d = finderItemA;
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) zVar.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        finderItemA.setCommentScene(jzVar != null ? jzVar.f126830m : 0);
        BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p((FinderItem) h0Var.f292782d);
        long longExtra = activity.getIntent().getLongExtra("key_product_id", -1L);
        String stringExtra2 = activity.getIntent().getStringExtra("key_product_extra");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        baseFinderFeedP.L0(longExtra);
        baseFinderFeedP.t1(stringExtra2);
        di5.p pVar3 = s8Var.D;
        if (pVar3 != null) {
            pVar3.invoke(finderObject, baseFinderFeedP);
        }
        s8Var.f103126x = finderObject.getId();
        t42.n2.f361110b.a().a(ph5.b0.c(h0Var.f292782d));
        cl2.k.f24702a.n((FinderItem) h0Var.f292782d, cl2.j.f24700l);
        if (s8Var.E == null) {
            BaseFeedLoader baseFeedLoader = s8Var.f101244s;
            if (baseFeedLoader != null && (dataList4 = baseFeedLoader.getDataList()) != null) {
                dataList4.clear();
            }
            BaseFeedLoader baseFeedLoader2 = s8Var.f101244s;
            if (baseFeedLoader2 != null && (dataList3 = baseFeedLoader2.getDataList()) != null) {
                dataList3.add(baseFinderFeedP);
            }
            r0 r0Var3 = s8Var.f101373g;
            if (r0Var3 != null && (recyclerView8 = r0Var3.getRecyclerView()) != null && (adapter8 = recyclerView8.getAdapter()) != null) {
                adapter8.notifyDataSetChanged();
            }
            p1Var.k(s8Var.f101376m);
            if (((FinderItem) h0Var.f292782d).isMemberFeed() && (b0Var = s8Var.f101378o.f424997n) != null) {
                b0Var.o("memberVideo", true, true);
            }
            ah0.v.T(300L, new k8(s8Var, h0Var));
        } else if (((Boolean) ((o32.g) ((oh5.n) a20.f119202r8).getValue()).p()).booleanValue()) {
            BaseFeedLoader baseFeedLoader3 = s8Var.f101244s;
            if (baseFeedLoader3 != null && (dataList2 = baseFeedLoader3.getDataList()) != 0) {
                Iterator it = dataList2.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    }
                    if (((sf2.j5) it.next()) instanceof BaseFinderFeed) {
                        break;
                    }
                    i18++;
                }
                if (i18 >= 0) {
                    dataList2.remove(i18);
                    dataList2.add(i18, baseFinderFeedP);
                }
                r0 r0Var4 = s8Var.f101373g;
                if (r0Var4 != null && (recyclerView7 = r0Var4.getRecyclerView()) != null && (adapter7 = recyclerView7.getAdapter()) != null) {
                    adapter7.notifyItemChanged(i18, new oh5.l(12, null));
                }
                r0 r0Var5 = s8Var.f101373g;
                if (r0Var5 != null && (recyclerView6 = r0Var5.getRecyclerView()) != null && (adapter6 = recyclerView6.getAdapter()) != null) {
                    adapter6.notifyItemChanged(i18, new oh5.l(45, null));
                }
                r0 r0Var6 = s8Var.f101373g;
                if (r0Var6 != null && (recyclerView5 = r0Var6.getRecyclerView()) != null && (adapter5 = recyclerView5.getAdapter()) != null) {
                    adapter5.notifyItemChanged(i18, new oh5.l(48, null));
                }
                r0 r0Var7 = s8Var.f101373g;
                if (r0Var7 != null && (recyclerView4 = r0Var7.getRecyclerView()) != null && (adapter4 = recyclerView4.getAdapter()) != null) {
                    adapter4.notifyItemChanged(i18, new oh5.l(49, null));
                }
                if (s8Var.A != 0 && !((FinderItem) h0Var.f292782d).isMemberFeed() && (r0Var2 = s8Var.f101373g) != null && (recyclerView3 = r0Var2.getRecyclerView()) != null && (adapter3 = recyclerView3.getAdapter()) != null) {
                    adapter3.notifyItemChanged(i18, new oh5.l(53, Long.valueOf(s8Var.A)));
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "cache exit, refresh apart", null);
            }
        } else {
            BaseFeedLoader baseFeedLoader4 = s8Var.f101244s;
            if (baseFeedLoader4 != null && (dataList = baseFeedLoader4.getDataList()) != null && (j5Var = (sf2.j5) ph5.n0.Y(dataList, 0)) != null) {
                if (!(j5Var instanceof BaseFinderFeed)) {
                    j5Var = null;
                }
                if (j5Var != null) {
                    BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                    baseFinderFeed.getFeedObject().setCommentCount(baseFinderFeedP.getFeedObject().getCommentCount());
                    baseFinderFeed.getFeedObject().setLikeCount(baseFinderFeedP.getFeedObject().getLikeCount());
                    baseFinderFeed.getFeedObject().setForwardCount(baseFinderFeedP.getFeedObject().getForwardCount());
                    FinderContact contact6 = baseFinderFeedP.getFeedObject().getFeedObject().getContact();
                    if (contact6 != null) {
                        baseFinderFeed.getFeedObject().getFeedObject().setContact(contact6);
                        baseFinderFeed.P0(b32.d.h(contact6, null, false, 3, null));
                    }
                    r0 r0Var8 = s8Var.f101373g;
                    if (r0Var8 != null && (recyclerView2 = r0Var8.getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                        adapter2.notifyItemChanged(0, new oh5.l(12, null));
                    }
                    if (s8Var.A != 0 && !((FinderItem) h0Var.f292782d).isMemberFeed() && (r0Var = s8Var.f101373g) != null && (recyclerView = r0Var.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                        adapter.notifyItemChanged(0, new oh5.l(53, Long.valueOf(s8Var.A)));
                    }
                }
            }
        }
        s8Var.r0(baseFinderFeedP);
        StringBuilder sb7 = new StringBuilder("[loadFirstFeed] feed=");
        BaseFinderFeed baseFinderFeed2 = s8Var.E;
        sb7.append((baseFinderFeed2 == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null) ? null : Long.valueOf(feedObject2.getId()));
        sb7.append(" => ");
        BaseFinderFeed baseFinderFeed3 = s8Var.E;
        sb7.append((baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? null : q04Var.getString(0));
        sb7.append(" updateFeed=");
        sb7.append(baseFinderFeedP.getFeedObject().getId());
        sb7.append(" => ");
        q04 q04Var2 = (q04) ph5.n0.X(baseFinderFeedP.getFeedObject().getMediaList());
        sb7.append(q04Var2 != null ? q04Var2.getString(0) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        if ((!kotlin.jvm.internal.o.b("WeApp", activity.getIntent().getStringExtra("KEY_FROM_SOURCE")) && !kotlin.jvm.internal.o.b("GlobalFav", activity.getIntent().getStringExtra("KEY_FROM_SOURCE"))) || activity.getIntent().getBooleanExtra("key_need_related_list", false)) {
            this.f101404b.invoke();
            return f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "\u5c0f\u7a0b\u5e8f\u62e6\u622a", null);
        r0 r0Var9 = s8Var.f101373g;
        if (r0Var9 != null && (refreshLoadMoreLayoutL = r0Var9.l()) != null && (f200111x = refreshLoadMoreLayoutL.getF200111x()) != null) {
            View viewFindViewById = f200111x.findViewById(R.id.m6l);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$Presenter$checkGetFeedDetail$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$Presenter$checkGetFeedDetail$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View viewFindViewById2 = f200111x.findViewById(R.id.ile);
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$Presenter$checkGetFeedDetail$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/FinderFeedDetailRelUIContract$Presenter$checkGetFeedDetail$1", "call", "(Lcom/tencent/mm/modelbase/Cgi$CgiBack;)Lkotlin/Unit;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        s8Var.B = false;
        return f0Var;
    }
}
