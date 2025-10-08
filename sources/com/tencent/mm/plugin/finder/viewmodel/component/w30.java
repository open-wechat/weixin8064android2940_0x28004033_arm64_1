package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class w30 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40 f128151d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f128152e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f128153f;

    public w30(t40 t40Var, TextView textView, ImageView imageView) {
        this.f128151d = t40Var;
        this.f128152e = textView;
        this.f128153f = imageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        t40 t40Var = this.f128151d;
        if (t40Var.findViewById(R.id.g28) == null) {
            return;
        }
        TextView finderNickname = this.f128152e;
        kotlin.jvm.internal.o.f(finderNickname, "$finderNickname");
        float measuredWidth = ((ah0.v.s(r0)[0] - ah0.v.s(finderNickname)[0]) - this.f128153f.getMeasuredWidth()) - t40Var.getContext().getResources().getDimension(R.dimen.f36462bl);
        if (finderNickname.getMeasuredWidth() > measuredWidth) {
            ViewGroup.LayoutParams layoutParams = finderNickname.getLayoutParams();
            layoutParams.width = (int) measuredWidth;
            finderNickname.setLayoutParams(layoutParams);
        }
    }
}
