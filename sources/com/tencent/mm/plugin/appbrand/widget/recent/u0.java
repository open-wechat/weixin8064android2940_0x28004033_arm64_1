package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.m7;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f86783d;

    public u0(v0 v0Var) {
        this.f86783d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandTaskContainer appBrandTaskContainer;
        v0 v0Var;
        v0 v0Var2 = this.f86783d;
        v0Var2.f86793h.f86631e.setData(v0Var2.f86790e);
        ((ArrayList) this.f86783d.f86790e).clear();
        ((ArrayList) this.f86783d.f86791f).clear();
        if (this.f86783d.f86793h.getTaskViewListener() != null) {
            v0 v0Var3 = this.f86783d;
            if (v0Var3.f86792g) {
                e1 taskViewListener = v0Var3.f86793h.getTaskViewListener();
                ((ArrayList) this.f86783d.f86790e).size();
                m7 m7Var = (m7) taskViewListener;
                h7 h7Var = m7Var.f81778c;
                if (!h7Var.K1) {
                    h7.b2(h7Var, m7Var.f81776a, false, m7Var.f81777b);
                }
            }
        }
        if (this.f86783d.f86792g) {
            m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "refresh done dispatch diffResult,", null);
            AppBrandRecentTaskView appBrandRecentTaskView = this.f86783d.f86793h.f86631e;
            appBrandRecentTaskView.f86627i.notifyDataSetChanged();
            appBrandRecentTaskView.f86629n.notifyDataSetChanged();
        }
        synchronized (this.f86783d.f86793h.f86638o) {
            appBrandTaskContainer = this.f86783d.f86793h;
            appBrandTaskContainer.f86639p = false;
        }
        appBrandTaskContainer.getClass();
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "delayRefresh", null);
        synchronized (appBrandTaskContainer.f86638o) {
            if (!appBrandTaskContainer.f86641r.isEmpty() && (v0Var = (v0) appBrandTaskContainer.f86641r.poll()) != null) {
                appBrandTaskContainer.f86640q.postToWorker(v0Var);
            }
        }
    }
}
