package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class pj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedUpdateEvent f102885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zk f102886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj(FeedUpdateEvent feedUpdateEvent, zk zkVar) {
        super(0);
        this.f102885d = feedUpdateEvent;
        this.f102886e = zkVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        sf2.r1 r1Var;
        FeedUpdateEvent feedUpdateEvent = this.f102885d;
        feedUpdateEvent.f51600g.getClass();
        StringBuilder sb6 = new StringBuilder("feedChangeListener ");
        dl.ka kaVar = feedUpdateEvent.f51600g;
        sb6.append(kaVar.f213389a);
        sb6.append(",fav = ");
        sb6.append(kaVar.f213391c);
        sb6.append(",like = ");
        sb6.append(kaVar.f213393e);
        sb6.append(",likeCount = ");
        sb6.append(kaVar.f213394f);
        sb6.append(" ,needChangeData = ");
        sb6.append(kaVar.f213392d);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", sb6.toString(), null);
        int i16 = kaVar.f213390b;
        zk zkVar = this.f102886e;
        if (i16 != 0) {
            if (i16 != 1) {
                if (i16 != 4) {
                    if (i16 != 5) {
                        if (i16 == 20 && kaVar.f213389a != 0) {
                            Object obj = zkVar.f().f20435i;
                            sf2.r1 r1Var2 = obj instanceof sf2.r1 ? (sf2.r1) obj : null;
                            if (r1Var2 != null && r1Var2.getItemId() == kaVar.f213389a) {
                                i = 1;
                            }
                            if (i != 0) {
                                sf2.r1 r1Var3 = (sf2.r1) zkVar.f().f20435i;
                                zk zkVar2 = this.f102886e;
                                kotlin.jvm.internal.o.d(r1Var3);
                                zk.b(zkVar2, r1Var3, new oh5.l(12, null), 0, 4, null);
                            }
                        }
                    } else if (kaVar.f213389a != 0) {
                        Object obj2 = zkVar.f().f20435i;
                        sf2.r1 r1Var4 = obj2 instanceof sf2.r1 ? (sf2.r1) obj2 : null;
                        if (r1Var4 != null && r1Var4.getItemId() == kaVar.f213389a) {
                            sf2.r1 r1Var5 = (sf2.r1) zkVar.f().f20435i;
                            i = kaVar.f213391c == 1 ? 1 : 0;
                            if (kaVar.f213392d == 1) {
                                com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "TYPE_FAV_CHANGED oldFlag = " + r1Var5.getFeedObject().getFavFlag() + ", eventFlag = " + i, null);
                                if (r1Var5.getFeedObject().getFavFlag() != i) {
                                    r1Var5.getFeedObject().setFavFlag(i);
                                    zk.b(this.f102886e, r1Var5, new oh5.l(4, 1), 0, 4, null);
                                    zk.b(this.f102886e, r1Var5, new oh5.l(9, 1), 0, 4, null);
                                }
                            } else {
                                zk zkVar3 = this.f102886e;
                                kotlin.jvm.internal.o.d(r1Var5);
                                zk.b(zkVar3, r1Var5, new oh5.l(4, 1), 0, 4, null);
                                zk.b(this.f102886e, r1Var5, new oh5.l(9, 1), 0, 4, null);
                            }
                            if (kaVar.f213399k > 0) {
                                zk zkVar4 = this.f102886e;
                                kotlin.jvm.internal.o.d(r1Var5);
                                zk.b(zkVar4, r1Var5, new oh5.l(35, feedUpdateEvent), 0, 4, null);
                            }
                        }
                    }
                } else if (kaVar.f213389a != 0) {
                    Object obj3 = zkVar.f().f20435i;
                    sf2.r1 r1Var6 = obj3 instanceof sf2.r1 ? (sf2.r1) obj3 : null;
                    if (r1Var6 != null && r1Var6.getItemId() == kaVar.f213389a) {
                        i = 1;
                    }
                    if (i != 0) {
                        sf2.r1 r1Var7 = (sf2.r1) zkVar.f().f20435i;
                        if (kaVar.f213392d == 1) {
                            int i17 = kaVar.f213393e;
                            int likeFlag = r1Var7.getFeedObject().getLikeFlag();
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLongVideoShareContract", "TYPE_FEED_LIKE_CHANGED oldFlag:" + likeFlag + ", newFlag:" + i17, null);
                            if (likeFlag != i17) {
                                r1Var7.getFeedObject().setLikeFlag(i17);
                                if (likeFlag == 0) {
                                    FinderItem feedObject = r1Var7.getFeedObject();
                                    feedObject.setLikeCount(feedObject.getLikeCount() + 1);
                                } else if (i17 == 0) {
                                    r1Var7.getFeedObject().setLikeCount(r4.getLikeCount() - 1);
                                }
                                if (i17 == 1) {
                                    FinderItem feedObject2 = r1Var7.getFeedObject();
                                    feedObject2.setFriendLikeCount(feedObject2.getFriendLikeCount() + 1);
                                    jm2.m1.f281151h.a(r1Var7.getFeedObject().getLikeList());
                                } else if (likeFlag == 1) {
                                    r1Var7.getFeedObject().setFriendLikeCount(r4.getFriendLikeCount() - 1);
                                    jm2.m1.f281151h.o(r1Var7.getFeedObject().getLikeList());
                                }
                                zk.b(this.f102886e, r1Var7, new oh5.l(3, 1), 0, 4, null);
                            }
                        } else {
                            zk zkVar5 = this.f102886e;
                            kotlin.jvm.internal.o.d(r1Var7);
                            zk.b(zkVar5, r1Var7, new oh5.l(3, 1), 0, 4, null);
                        }
                        if (kaVar.f213399k > 0) {
                            zk zkVar6 = this.f102886e;
                            kotlin.jvm.internal.o.d(r1Var7);
                            zk.b(zkVar6, r1Var7, new oh5.l(35, feedUpdateEvent), 0, 4, null);
                        }
                    }
                }
            } else if (kaVar.f213389a != 0) {
                Object obj4 = zkVar.f().f20435i;
                r1Var = obj4 instanceof sf2.r1 ? (sf2.r1) obj4 : null;
                if (r1Var != null && r1Var.getItemId() == kaVar.f213389a) {
                    i = 1;
                }
                if (i != 0) {
                    Object obj5 = zkVar.f().f20435i;
                    kotlin.jvm.internal.o.f(obj5, "getAssociatedObject(...)");
                    zk.b(zkVar, (sf2.r1) obj5, new oh5.l(29, 1), 0, 4, null);
                }
            }
        } else if (kaVar.f213389a != 0) {
            Object obj6 = zkVar.f().f20435i;
            r1Var = obj6 instanceof sf2.r1 ? (sf2.r1) obj6 : null;
            if (r1Var != null && r1Var.getItemId() == kaVar.f213389a) {
                i = 1;
            }
            if (i != 0) {
                cl2.k kVar = cl2.k.f24702a;
                kotlin.jvm.internal.o.d(kaVar);
                FinderItem finderItemH = kVar.h(kaVar.f213389a);
                if (finderItemH != null) {
                    zk.b(this.f102886e, (sf2.r1) dl2.t.f214868a.p(finderItemH), 1, 0, 4, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
