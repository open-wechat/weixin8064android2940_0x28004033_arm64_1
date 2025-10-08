package com.tencent.mm.plugin.finder.feed;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.a04;
import wq4.jp1;
import wq4.mx3;
import wq4.xz3;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class qa extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ua f102951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.j5 f102952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f102953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f102954g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(ua uaVar, sf2.j5 j5Var, View view, long j16) {
        super(2);
        this.f102951d = uaVar;
        this.f102952e = j5Var;
        this.f102953f = view;
        this.f102954g = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String nickName;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Intent intent = (Intent) obj2;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) this.f102952e;
        if (intent == null) {
            intent = new Intent();
        }
        Intent intent2 = intent;
        ua uaVar = this.f102951d;
        uaVar.getClass();
        if (com.tencent.mm.sdk.platformtools.x8.D0(baseFinderFeed.getFeedObject().getUserName(), np2.c.e(uaVar.f101159d))) {
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na naVar = (dz0.na) mVarC;
            MMActivity mMActivity = uaVar.f101159d;
            long id6 = baseFinderFeed.getFeedObject().getId();
            String objectNonceId = baseFinderFeed.getFeedObject().getObjectNonceId();
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            if (liveInfo == null) {
                liveInfo = new jp1();
            }
            dz0.na.n4(naVar, mMActivity, id6, objectNonceId, liveInfo, null, null, null, null, baseFinderFeed.c0(), null, null, 1776, null);
        } else {
            ArrayList arrayList = new ArrayList();
            arrayList.add(baseFinderFeed);
            intent2.putExtra("CURRENT_FEED_ID", baseFinderFeed.getFeedObject().getFeedObject().getId());
            intent2.putExtra("LAUNCH_WITH_ANIM", zBooleanValue);
            oh5.l lVarDa = ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).da(arrayList, baseFinderFeed);
            List list = (List) lVarDa.f319907d;
            int iIntValue = ((Number) lVarDa.f319908e).intValue();
            zg0 zg0Var = new zg0();
            String str = "";
            zg0Var.set(0, "");
            zg0Var.set(1, "");
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            mx3Var.set(1, Integer.valueOf(uaVar.f101161f));
            FinderItem feedObject = baseFinderFeed.getFeedObject();
            if (feedObject != null && (nickName = feedObject.getNickName()) != null) {
                str = nickName;
            }
            mx3Var.set(2, str);
            FinderItem feedObject2 = baseFinderFeed.getFeedObject();
            mx3Var.set(5, feedObject2 != null ? feedObject2.getFeedObject() : null);
            zg0Var.set(6, mx3Var);
            a04 a04Var = new a04();
            LinkedList list2 = a04Var.getList(20);
            xz3 xz3Var = new xz3();
            xz3Var.set(0, "UserClick");
            xz3Var.set(1, Long.valueOf(this.f102954g));
            list2.add(xz3Var);
            zg0Var.set(7, a04Var);
            ((v52.f1) ((zb5.e0) bv4.n0.c(zb5.e0.class))).ma(uaVar.f101159d, intent2, list, iIntValue, zg0Var, null);
        }
        return oh5.f0.f319900a;
    }
}
