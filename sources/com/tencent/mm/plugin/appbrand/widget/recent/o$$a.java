package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.aj3;
import wq4.v20;

/* loaded from: classes8.dex */
public final /* synthetic */ class o$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f86747d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aj3 f86748e;

    public /* synthetic */ o$$a(o oVar, aj3 aj3Var) {
        this.f86747d = oVar;
        this.f86748e = aj3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v20 v20Var;
        LinkedList linkedList;
        o oVar = this.f86747d;
        oVar.getClass();
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "onResponse", null);
        wt0.r rVar = AppBrandCommonUsedTaskView.f86608u;
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView = oVar.f86746a;
        appBrandCommonUsedTaskView.getClass();
        aj3 aj3Var = this.f86748e;
        if ((aj3Var == null || (v20Var = aj3Var.f394832e) == null || (linkedList = v20Var.f412165d) == null || linkedList.isEmpty()) ? false : true) {
            m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "parseCommonUsedData", null);
            AppBrandCommonUsedTaskView.b(appBrandCommonUsedTaskView, aj3Var, false);
        } else {
            m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "fetchCommonUsedDataFromServer", null);
            appBrandCommonUsedTaskView.f86609g.clear();
            appBrandCommonUsedTaskView.f86610h.setVisibility(8);
            appBrandCommonUsedTaskView.f86611i.notifyDataSetChanged();
            if (appBrandCommonUsedTaskView.f86612m.getVisibility() != 0) {
                appBrandCommonUsedTaskView.f();
            }
        }
        appBrandCommonUsedTaskView.d();
    }
}
