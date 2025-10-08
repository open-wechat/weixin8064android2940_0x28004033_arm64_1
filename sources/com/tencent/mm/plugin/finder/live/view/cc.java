package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes.dex */
public final class cc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ dc f109836d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc(dc dcVar) {
        super(1);
        this.f109836d = dcVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        TextView textView = it instanceof TextView ? (TextView) it : null;
        if (textView != null) {
            textView.setTextColor(this.f109836d.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            oj.n0(textView.getPaint());
        }
        return oh5.f0.f319900a;
    }
}
