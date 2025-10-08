package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.q84;

/* loaded from: classes4.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f159775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f159776e;

    public g(h hVar, String str) {
        this.f159776e = hVar;
        this.f159775d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$3$1");
        h hVar = this.f159776e;
        DoFavoriteEvent doFavoriteEvent = hVar.f159782a;
        SnsInfo snsInfo = hVar.f159783b;
        q84 q84Var = hVar.f159784c;
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        c cVar = hVar.f159785d;
        TimeLineObject timeLineObject = cVar.f159751g;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        TimeLineObject timeLineObject2 = cVar.f159751g;
        SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener");
        dy3.a.j(doFavoriteEvent, snsInfo, q84Var, timeLineObject, timeLineObject2.ContentObj.f408762w, this.f159775d);
        DoFavoriteEvent doFavoriteEvent2 = hVar.f159782a;
        doFavoriteEvent2.f51437g.f212565i = c.a(cVar);
        doFavoriteEvent2.f51437g.f212569m = 25;
        doFavoriteEvent2.e();
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimeLineMMMenuItemSelectedListener$3$1");
    }
}
