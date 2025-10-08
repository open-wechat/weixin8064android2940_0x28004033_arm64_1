package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.AbstractCollection;
import java.util.LinkedList;
import java.util.List;
import wq4.q04;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class kn implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ pn f126909a;

    /* renamed from: b */
    public final /* synthetic */ di5.p f126910b;

    /* renamed from: c */
    public final /* synthetic */ di5.l f126911c;

    public kn(pn pnVar, di5.p pVar, di5.l lVar) {
        this.f126909a = pnVar;
        this.f126910b = pVar;
        this.f126911c = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        oh5.f0 f0Var;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        FinderItem feedObject2;
        androidx.recyclerview.widget.c2 adapter;
        AbstractCollection dataList;
        AbstractCollection dataList2;
        List dataList3;
        sf2.j5 j5Var;
        androidx.recyclerview.widget.c2 adapter2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        pn pnVar = this.f126909a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject != null) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "get feed detail success", null);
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
                b32.g.m(b32.h.f11556a, finderContact, false, 2, null);
                FinderItem finderItemA = FinderItem.Companion.a(finderObject, 1);
                sf2.r1 r1Var = (sf2.r1) dl2.t.f214868a.p(finderItemA);
                di5.l lVar = this.f126911c;
                if (lVar != null) {
                    lVar.invoke(finderObject);
                }
                pnVar.f127427d = finderObject.getId();
                Activity context = pnVar.getContext();
                kotlin.jvm.internal.o.g(context, "context");
                d05.z zVar = d05.z.f207384a;
                if (!(context instanceof AppCompatActivity)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                ((gu) zVar.a((AppCompatActivity) context).a(gu.class)).C3("first_feedid", ah0.v.t(pnVar.f127427d));
                String objectNonceId = finderObject.getObjectNonceId();
                if (objectNonceId == null) {
                    objectNonceId = "";
                }
                pnVar.f127430g = objectNonceId;
                cl2.k.f24702a.n(finderItemA, cl2.j.f24700l);
                if (pnVar.f127434n != null) {
                    com.tencent.mm.plugin.finder.feed.cc ccVar = pnVar.f127431h;
                    if (ccVar == null) {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                    BaseFeedLoader baseFeedLoader = ccVar.f101244s;
                    if (baseFeedLoader != null && (dataList3 = baseFeedLoader.getDataList()) != null && (j5Var = (sf2.j5) ph5.n0.Y(dataList3, 0)) != null) {
                        if (!(j5Var instanceof BaseFinderFeed)) {
                            j5Var = null;
                        }
                        if (j5Var != null) {
                            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
                            baseFinderFeed.getFeedObject().setCommentCount(r1Var.getFeedObject().getCommentCount());
                            baseFinderFeed.getFeedObject().setLikeCount(r1Var.getFeedObject().getLikeCount());
                            baseFinderFeed.getFeedObject().setForwardCount(r1Var.getFeedObject().getForwardCount());
                            FinderContact contact6 = r1Var.getFeedObject().getFeedObject().getContact();
                            if (contact6 != null) {
                                baseFinderFeed.getFeedObject().getFeedObject().setContact(contact6);
                                baseFinderFeed.P0(b32.d.h(contact6, null, false, 3, null));
                            }
                            com.tencent.mm.plugin.finder.feed.dc dcVar = pnVar.f127432i;
                            if (dcVar == null) {
                                kotlin.jvm.internal.o.o("viewCallback");
                                throw null;
                            }
                            RecyclerView recyclerView = dcVar.getRecyclerView();
                            if (recyclerView != null && (adapter2 = recyclerView.getAdapter()) != null) {
                                adapter2.notifyItemChanged(0, new oh5.l(12, null));
                            }
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", "cache exit,refresh apart", null);
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var == null) {
                    com.tencent.mm.plugin.finder.feed.cc ccVar2 = pnVar.f127431h;
                    if (ccVar2 == null) {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                    BaseFeedLoader baseFeedLoader2 = ccVar2.f101244s;
                    if (baseFeedLoader2 != null && (dataList2 = baseFeedLoader2.getDataList()) != null) {
                        dataList2.clear();
                    }
                    com.tencent.mm.plugin.finder.feed.cc ccVar3 = pnVar.f127431h;
                    if (ccVar3 == null) {
                        kotlin.jvm.internal.o.o("presenter");
                        throw null;
                    }
                    BaseFeedLoader baseFeedLoader3 = ccVar3.f101244s;
                    if (baseFeedLoader3 != null && (dataList = baseFeedLoader3.getDataList()) != null) {
                        dataList.add(r1Var);
                    }
                    com.tencent.mm.plugin.finder.feed.dc dcVar2 = pnVar.f127432i;
                    if (dcVar2 == null) {
                        kotlin.jvm.internal.o.o("viewCallback");
                        throw null;
                    }
                    RecyclerView recyclerView2 = dcVar2.getRecyclerView();
                    if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                        adapter.notifyDataSetChanged();
                    }
                    pnVar.F3().getDataListJustForAdapter().clear();
                }
                StringBuilder sb6 = new StringBuilder("[loadFirstFeed] feed=");
                sf2.r1 r1Var2 = pnVar.f127434n;
                sb6.append((r1Var2 == null || (feedObject2 = r1Var2.getFeedObject()) == null) ? null : Long.valueOf(feedObject2.getId()));
                sb6.append(" => ");
                sf2.r1 r1Var3 = pnVar.f127434n;
                sb6.append((r1Var3 == null || (feedObject = r1Var3.getFeedObject()) == null || (mediaList = feedObject.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? null : q04Var.getString(0));
                sb6.append(" updateFeed=");
                sb6.append(r1Var.getFeedObject().getId());
                sb6.append(" => ");
                q04 q04Var2 = (q04) ph5.n0.X(r1Var.getFeedObject().getMediaList());
                sb6.append(q04Var2 != null ? q04Var2.getString(0) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderHorizontalVideoNewFormUIC", sb6.toString(), null);
                ah0.v.V(new jn(pnVar));
                return f0Var2;
            }
        } else {
            int i17 = fVar.f66521b;
            di5.p pVar = this.f126910b;
            if (i17 == -4011 || i17 == -4033 || i17 == -4036 || i17 == -5002) {
                cl2.k.f24702a.l(pnVar.f127427d);
                if (pVar != null) {
                    pVar.invoke(Integer.valueOf(fVar.f66521b), fVar.f66522c);
                    return f0Var2;
                }
            } else if (pVar != null) {
                pVar.invoke(Integer.valueOf(i17), fVar.f66522c);
                return f0Var2;
            }
        }
        return null;
    }
}
