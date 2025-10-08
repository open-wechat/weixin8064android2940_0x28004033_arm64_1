package com.tencent.mm.plugin.downloader_app.model;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.downloader_app.ui.DeleteTaskFooterView;
import com.tencent.mm.plugin.downloader_app.ui.TaskItemView;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import ys1.t0;
import ys1.w0;

/* loaded from: classes9.dex */
public abstract class x {

    /* renamed from: a */
    public static final LinkedList f91960a = new LinkedList();

    /* renamed from: b */
    public static final LinkedList f91961b = new LinkedList();

    /* renamed from: c */
    public static final LinkedList f91962c = new LinkedList();

    /* renamed from: d */
    public static final LinkedList f91963d = new LinkedList();

    /* renamed from: e */
    public static final LinkedList f91964e = new LinkedList();

    /* renamed from: f */
    public static final LinkedList f91965f = new LinkedList();

    /* renamed from: g */
    public static final LinkedList f91966g = new LinkedList();

    public static void a(long j16) {
        Iterator it = f91965f.iterator();
        while (it.hasNext()) {
            ((t0) ((s) it.next())).a(5, j16);
        }
        for (zq.q qVar : ((zq.c) zq.g.f(u.class)).all()) {
            if (zq.g.d(zq.g.f446839c, qVar)) {
                ((us1.e) ((u) ((zq.n) qVar.get()))).P(5, j16);
            }
        }
    }

    public static void b(boolean z16) {
        Iterator it = f91962c.iterator();
        while (it.hasNext()) {
            DeleteTaskFooterView deleteTaskFooterView = ((ys1.d) ((r) it.next())).f439156a;
            if (z16) {
                deleteTaskFooterView.f91991f.setClickable(true);
                ss1.n.a(deleteTaskFooterView.f91993h, "download_delete_enable");
                deleteTaskFooterView.f91992g.setTextColor(deleteTaskFooterView.getContext().getResources().getColor(R.color.ac));
            } else {
                deleteTaskFooterView.f91991f.setClickable(false);
                ss1.n.a(deleteTaskFooterView.f91993h, "download_delete_disable");
                deleteTaskFooterView.f91992g.setTextColor(deleteTaskFooterView.getContext().getResources().getColor(R.color.FG_4));
            }
        }
    }

    public static void c(String str) {
        Iterator it = f91963d.iterator();
        while (it.hasNext()) {
            TaskListView taskListView = ((w0) ((v) it.next())).f439203a;
            q0 q0Var = (q0) ((HashMap) taskListView.Z1).get(str);
            if (q0Var != null) {
                if (q0Var.f91942c == 6) {
                    q0Var.f91942c = 2;
                    taskListView.k1(q0Var);
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) taskListView.getLayoutManager();
                int childCount = linearLayoutManager.getChildCount();
                for (int i16 = 0; i16 <= childCount; i16++) {
                    if (linearLayoutManager.getChildAt(i16) != null) {
                        View childAt = ((ViewGroup) linearLayoutManager.getChildAt(i16)).getChildAt(0);
                        if (childAt.getVisibility() == 0 && (childAt instanceof TaskItemView)) {
                            TaskItemView taskItemView = (TaskItemView) childAt;
                            if (taskItemView.B.f91945f.equals(str)) {
                                m2.j("MicroMsg.TaskItemView", "onTaskPreStartDownload, appId: %s", str);
                                taskItemView.C = true;
                                taskItemView.post(new ys1.l0(taskItemView));
                            }
                        }
                    }
                }
            }
        }
    }
}
