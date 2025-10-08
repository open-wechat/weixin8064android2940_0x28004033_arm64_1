package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import java.util.AbstractCollection;
import java.util.LinkedList;
import java.util.List;
import wq4.ky0;
import wq4.q04;
import wq4.wz0;
import wq4.zd2;

/* loaded from: classes2.dex */
public final class sb implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ xb f103138a;

    /* renamed from: b */
    public final /* synthetic */ di5.a f103139b;

    public sb(xb xbVar, di5.a aVar) {
        this.f103138a = xbVar;
        this.f103139b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        List dataList;
        sf2.j5 j5Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderItem feedObject2;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        AbstractCollection dataList2;
        AbstractCollection dataList3;
        ky0 ky0Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        fk2.p1 p1Var = fk2.p1.f230543a;
        xb xbVar = this.f103138a;
        p1Var.l(xbVar.f101376m, false, false, false);
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                String str = xbVar.f105201t;
                com.tencent.mm.sdk.platformtools.m2.j(str, "get feed detail success", null);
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
                MMActivity mMActivity = xbVar.f101370d;
                String stringExtra = mMActivity.getIntent().getStringExtra("KEY_FINDER_FORWARD_SOURCE");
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
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                finderItemA.setCommentScene(jzVar != null ? jzVar.f126830m : 0);
                BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemA);
                di5.l lVar = xbVar.f105206y;
                if (lVar != null) {
                    lVar.invoke(finderObject);
                }
                xbVar.f105202u = finderObject.getId();
                t42.n2.f361110b.a().a(ph5.b0.c(finderItemA));
                cl2.k.f24702a.n(finderItemA, cl2.j.f24700l);
                if (xbVar.f105207z == null) {
                    BaseFeedLoader baseFeedLoader = xbVar.f101244s;
                    if (baseFeedLoader != null && (dataList3 = baseFeedLoader.getDataList()) != null) {
                        dataList3.clear();
                    }
                    BaseFeedLoader baseFeedLoader2 = xbVar.f101244s;
                    if (baseFeedLoader2 != null && (dataList2 = baseFeedLoader2.getDataList()) != null) {
                        dataList2.add(baseFinderFeedP);
                    }
                    r0 r0Var = xbVar.f101373g;
                    if (r0Var != null && (recyclerView2 = r0Var.getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
                        adapter2.notifyDataSetChanged();
                    }
                    p1Var.k(xbVar.f101376m);
                    ah0.v.T(300L, new rb(xbVar));
                } else {
                    BaseFeedLoader baseFeedLoader3 = xbVar.f101244s;
                    if (baseFeedLoader3 != null && (dataList = baseFeedLoader3.getDataList()) != null && (j5Var = (sf2.j5) ph5.n0.Y(dataList, 0)) != null) {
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
                            r0 r0Var2 = xbVar.f101373g;
                            if (r0Var2 != null && (recyclerView = r0Var2.getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
                                adapter.notifyItemChanged(0, new oh5.l(12, null));
                            }
                        }
                    }
                }
                StringBuilder sb7 = new StringBuilder("[loadFirstFeed] feed=");
                BaseFinderFeed baseFinderFeed2 = xbVar.f105207z;
                sb7.append((baseFinderFeed2 == null || (feedObject2 = baseFinderFeed2.getFeedObject()) == null) ? null : Long.valueOf(feedObject2.getId()));
                sb7.append(" => ");
                BaseFinderFeed baseFinderFeed3 = xbVar.f105207z;
                sb7.append((baseFinderFeed3 == null || (feedObject = baseFinderFeed3.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? null : q04Var.getString(0));
                sb7.append(" updateFeed=");
                sb7.append(baseFinderFeedP.getFeedObject().getId());
                sb7.append(" => ");
                q04 q04Var2 = (q04) ph5.n0.X(baseFinderFeedP.getFeedObject().getMediaList());
                sb7.append(q04Var2 != null ? q04Var2.getString(0) : null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                this.f103139b.invoke();
                return f0Var;
            }
        } else {
            int i17 = fVar.f66521b;
            if (i17 == -4011 || i17 == -4033 || i17 == -4036 || i17 == -5002) {
                cl2.k.f24702a.l(xbVar.f105202u);
                di5.p pVar = xbVar.f105205x;
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(fVar.f66521b), fVar.f66522c);
                    return f0Var;
                }
            } else {
                di5.p pVar2 = xbVar.f105205x;
                if (pVar2 != null) {
                    pVar2.invoke(Integer.valueOf(i17), fVar.f66522c);
                    return f0Var;
                }
            }
        }
        return null;
    }
}
