package jf2;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import s65.q1;

/* loaded from: classes2.dex */
public final class p {

    /* renamed from: a */
    public final MMActivity f279641a;

    /* renamed from: b */
    public final i f279642b;

    /* renamed from: c */
    public final View f279643c;

    /* renamed from: d */
    public final RefreshLoadMoreLayout f279644d;

    /* renamed from: e */
    public final WxRecyclerView f279645e;

    /* renamed from: f */
    public final ProgressBar f279646f;

    /* renamed from: g */
    public final TextView f279647g;

    /* renamed from: h */
    public final q1 f279648h;

    public p(MMActivity activity, i presenter, View rootView) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f279641a = activity;
        this.f279642b = presenter;
        this.f279643c = rootView;
        this.f279644d = (RefreshLoadMoreLayout) rootView.findViewById(R.id.m6e);
        this.f279645e = (WxRecyclerView) rootView.findViewById(R.id.lqa);
        this.f279646f = (ProgressBar) rootView.findViewById(R.id.lbi);
        this.f279647g = (TextView) rootView.findViewById(R.id.dft);
        this.f279648h = new o(this);
    }

    public final void a(boolean z16) {
        this.f279646f.setVisibility(z16 ? 0 : 8);
    }
}
