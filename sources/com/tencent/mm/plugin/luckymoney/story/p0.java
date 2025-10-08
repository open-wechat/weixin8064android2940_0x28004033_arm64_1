package com.tencent.mm.plugin.luckymoney.story;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.tencent.mm.R;

/* loaded from: classes4.dex */
public class p0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q0 f137211d;

    public p0(q0 q0Var) {
        this.f137211d = q0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        q0 q0Var = this.f137211d;
        ProgressBar progressBar = q0Var.f137213d.f137150s;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View viewFindViewById = q0Var.f137213d.f137144m.findViewById(R.id.p06);
        if (viewFindViewById != null) {
            View view = (View) viewFindViewById.getParent();
            view.setFocusable(false);
            ((View) view.getParent()).setFocusable(false);
        }
        if (q0Var.f137213d.f137144m.getParent() != null) {
            ((ViewGroup) q0Var.f137213d.f137144m.getParent()).bringToFront();
        }
        b1 b1Var = q0Var.f137213d;
        if (b1Var.f137137f || !q0Var.f137214e.f137116g) {
            return;
        }
        b1Var.f137148q.setVisibility(0);
    }
}
