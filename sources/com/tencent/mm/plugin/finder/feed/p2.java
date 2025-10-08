package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import wq4.jp1;
import wq4.mx3;
import wq4.sw0;
import wq4.vr2;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class p2 implements hi2.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f102844a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q2 f102845b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f102846c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f102847d;

    public p2(int i16, q2 q2Var, int i17, View view) {
        this.f102844a = i16;
        this.f102845b = q2Var;
        this.f102846c = i17;
        this.f102847d = view;
    }

    @Override // hi2.u
    public void a(List dataList) {
        sw0 sw0Var;
        String username;
        ArrayList arrayList;
        String nickName;
        kotlin.jvm.internal.o.g(dataList, "dataList");
        int i16 = this.f102844a;
        if (i16 >= 0) {
            q2 q2Var = this.f102845b;
            if (i16 < ((ArrayList) q2Var.e().f102684e.f261755d).size()) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) ((ArrayList) q2Var.e().f102684e.C3(BaseFinderFeed.class)).get(i16);
                FinderItem feedObject = baseFinderFeed.getFeedObject();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderTopicFeedUIContract.TopicFeedViewCallback", "onClick " + i16 + " id:" + feedObject.getId() + ", pos:" + i16, null);
                int mediaType = feedObject.getMediaType();
                MMActivity mMActivity = q2Var.f100458d;
                if (mediaType != 9) {
                    Intent intent = new Intent();
                    intent.putExtra("key_topic_type", q2Var.f102925m);
                    if (q2Var.f102925m == 7) {
                        vr2 vr2Var = q2Var.f102927o;
                        if (vr2Var != null && (sw0Var = (sw0) vr2Var.getCustom(16)) != null) {
                            intent.putExtra("key_activity_name", sw0Var.getString(2));
                            FinderContact finderContact = (FinderContact) sw0Var.getCustom(1);
                            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                                username = "";
                            }
                            intent.putExtra("key_creator_finder_name", username);
                            intent.putExtra("key_activity_id", sw0Var.getLong(0));
                            intent.putExtra("key_activity_inner_tab_type", q2Var.f102929q);
                            intent.putExtra("key_activity_max_top_count", sw0Var.getInteger(8));
                        }
                    } else {
                        intent.putExtra("key_topic_title", q2Var.f102926n);
                    }
                    intent.putExtra("KEY_TOPIC_ID", q2Var.f102928p);
                    intent.putExtra("KEY_CLICK_FEED_ID", feedObject.getId());
                    intent.putExtra("KEY_CLICK_FEED_POSITION", i16);
                    intent.putExtra("key_ref_object_id", mMActivity.getIntent().getLongExtra("key_ref_object_id", 0L));
                    hi2.c1 c1Var = (hi2.c1) ((oh5.n) q2Var.e().f102684e.f261763o).getValue();
                    int i17 = this.f102844a;
                    c1Var.f261784a.F3(new hi2.b1(new ArrayList(), c1Var, i17, new n10(null, c1Var.f261785b.f102644a), intent, new o2(feedObject, i17, this.f102845b, baseFinderFeed, intent, this.f102847d)));
                    return;
                }
                if (com.tencent.mm.sdk.platformtools.x8.D0(feedObject.getUserName(), np2.c.e(mMActivity))) {
                    bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    dz0.na naVar = (dz0.na) mVarC;
                    MMActivity mMActivity2 = q2Var.f100458d;
                    long id6 = feedObject.getId();
                    String objectNonceId = feedObject.getObjectNonceId();
                    jp1 liveInfo = feedObject.getLiveInfo();
                    if (liveInfo == null) {
                        liveInfo = new jp1();
                    }
                    dz0.na.n4(naVar, mMActivity2, id6, objectNonceId, liveInfo, null, null, null, null, feedObject.getFinderObject().getSessionBuffer(), null, null, 1776, null);
                    return;
                }
                bv4.m mVarC2 = bv4.n0.c(pp2.qa.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                pp2.qa.E1((pp2.qa) mVarC2, baseFinderFeed, this.f102846c, yc2.u1.f434591n, "59", null, null, 48, null);
                com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(mMActivity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
                int integer = jzVar != null ? jzVar.J3().getInteger(5) : 0;
                zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
                List list = q2Var.e().f102684e.f261755d;
                if (list instanceof ArrayList) {
                    arrayList = (ArrayList) list;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        arrayList2.add((sf2.j5) it.next());
                    }
                    arrayList = arrayList2;
                }
                oh5.l lVarDa = ((v52.f1) e0Var).da(arrayList, baseFinderFeed);
                List list2 = (List) lVarDa.f319907d;
                int iIntValue = ((Number) lVarDa.f319908e).intValue();
                zg0 zg0Var = new zg0();
                zg0Var.set(0, "");
                zg0Var.set(1, "");
                zg0Var.set(2, Boolean.FALSE);
                zg0Var.set(3, Integer.valueOf(q2Var.f102925m));
                zg0Var.set(4, -1);
                zg0Var.set(5, -1);
                mx3 mx3Var = new mx3();
                mx3Var.set(1, Integer.valueOf(integer));
                FinderItem feedObject2 = baseFinderFeed.getFeedObject();
                if (feedObject2 == null || (nickName = feedObject2.getNickName()) == null) {
                    nickName = "";
                }
                mx3Var.set(2, nickName);
                zg0Var.set(6, mx3Var);
                zb5.e0 e0Var2 = (zb5.e0) bv4.n0.c(zb5.e0.class);
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                ((v52.f1) e0Var2).ma(context, new Intent(), list2, iIntValue, zg0Var, null);
            }
        }
    }
}
