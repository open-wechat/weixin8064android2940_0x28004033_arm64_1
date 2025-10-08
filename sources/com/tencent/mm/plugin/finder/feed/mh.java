package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import wq4.jp1;
import wq4.mx3;
import wq4.wz0;
import wq4.zg0;

/* loaded from: classes2.dex */
public final class mh implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f101511a;

    public mh(int i16) {
        this.f101511a = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        jp1 liveInfo;
        jp1 liveInfo2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        StringBuilder sb6 = new StringBuilder("cgiGetFinderFeedComment errCode:");
        sb6.append(fVar.f66521b);
        sb6.append(" errType:");
        sb6.append(fVar.f66520a);
        sb6.append(" url:");
        FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
        sb6.append((finderObject == null || (liveInfo2 = finderObject.getLiveInfo()) == null) ? null : liveInfo2.getString(3));
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", sb6.toString(), null);
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && ((FinderObject) ((wz0) fVar.f66523d).getCustom(2)) != null) {
            Intent intent = new Intent();
            FinderObject finderObject2 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            intent.putExtra("CURRENT_FEED_ID", finderObject2 != null ? Long.valueOf(finderObject2.getId()) : null);
            intent.putExtra("LAUNCH_WITH_ANIM", false);
            FinderObject finderObject3 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            intent.putExtra("KEY_ENTER_LIVE_PARAM_VR_LIVE_TYPE", (finderObject3 == null || (liveInfo = finderObject3.getLiveInfo()) == null) ? 0 : liveInfo.getInteger(42));
            ArrayList arrayList = new ArrayList();
            FinderObject finderObject4 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            kotlin.jvm.internal.o.d(finderObject4);
            arrayList.add(finderObject4);
            zg0 zg0Var = new zg0();
            zg0Var.set(0, "");
            zg0Var.set(1, "");
            zg0Var.set(2, Boolean.FALSE);
            zg0Var.set(3, -1);
            zg0Var.set(4, -1);
            zg0Var.set(5, 1);
            mx3 mx3Var = new mx3();
            mx3Var.set(1, Integer.valueOf(this.f101511a));
            FinderObject finderObject5 = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            kotlin.jvm.internal.o.d(finderObject5);
            mx3Var.set(5, finderObject5);
            zg0Var.set(6, mx3Var);
            zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            ((v52.f1) e0Var).ma(context, intent, arrayList, 0, zg0Var, null);
        }
        return oh5.f0.f319900a;
    }
}
