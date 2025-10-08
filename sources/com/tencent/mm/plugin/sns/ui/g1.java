package com.tencent.mm.plugin.sns.ui;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g1 implements View.OnCreateContextMenuListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f158602d;

    public g1(j1 j1Var) {
        this.f158602d = j1Var;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$1");
        j1 j1Var = this.f158602d;
        if (j1.a(j1Var) != null && !com.tencent.mm.plugin.sns.ui.widget.q2.g(j1.a(j1Var).f405217t, 64) && !com.tencent.mm.plugin.sns.ui.widget.q2.g(j1.a(j1Var).f405217t, 16)) {
            contextMenu.add(0, 0, 0, l1.a(j1Var.f159556h).getString(R.string.f46330sr));
        }
        contextMenu.add(1, 1, 0, l1.a(j1Var.f159556h).getString(R.string.f46338t0));
        SnsMethodCalculate.markEndTimeMs("onCreateContextMenu", "com.tencent.mm.plugin.sns.ui.BaseTimeLine$CommentClickListener$1");
    }
}
