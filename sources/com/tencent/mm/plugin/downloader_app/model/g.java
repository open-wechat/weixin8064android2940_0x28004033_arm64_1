package com.tencent.mm.plugin.downloader_app.model;

import android.content.Context;
import com.tencent.mm.plugin.downloader_app.ui.DownloadMainUI;
import com.tencent.mm.plugin.downloader_app.ui.TaskListView;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONException;
import ys1.y0;

/* loaded from: classes9.dex */
public class g implements rs1.k {

    /* renamed from: a */
    public final /* synthetic */ os1.a f91907a;

    /* renamed from: b */
    public final /* synthetic */ q0 f91908b;

    /* renamed from: c */
    public final /* synthetic */ Context f91909c;

    public g(os1.a aVar, q0 q0Var, Context context) {
        this.f91907a = aVar;
        this.f91908b = q0Var;
        this.f91909c = context;
    }

    @Override // rs1.k
    public void a() {
    }

    @Override // rs1.k
    public void b() throws JSONException, UnsupportedEncodingException {
        o.f(this.f91909c, this.f91907a, this.f91908b, true, null);
    }

    @Override // rs1.k
    public void c() {
        os1.a aVar = this.f91907a;
        String str = aVar.field_appId;
        Iterator it = x.f91966g.iterator();
        while (it.hasNext()) {
            y0 y0Var = (y0) ((w) it.next());
            y0Var.getClass();
            int i16 = TaskListView.f92043l2;
            TaskListView taskListView = y0Var.f439207a;
            taskListView.getClass();
            LinkedList linkedList = new LinkedList();
            Iterator it5 = taskListView.Y1.f439187d.iterator();
            int i17 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                q0 q0Var = (q0) it5.next();
                if (q0Var.f91945f.equals(str)) {
                    linkedList.add(q0Var);
                    r0.e(q0Var.f91945f);
                    break;
                }
                i17++;
            }
            if (linkedList.size() != 0) {
                taskListView.Y1.v(linkedList);
                taskListView.Y1.notifyItemRemoved(i17);
                if (taskListView.Y1.f439187d.size() <= 5) {
                    if (taskListView.getContext() instanceof DownloadMainUI) {
                        ((DownloadMainUI) taskListView.getContext()).N6(true);
                    }
                    taskListView.Y1.notifyDataSetChanged();
                }
            }
        }
        o.e(aVar, this.f91908b);
    }

    @Override // rs1.k
    public void d() {
    }
}
