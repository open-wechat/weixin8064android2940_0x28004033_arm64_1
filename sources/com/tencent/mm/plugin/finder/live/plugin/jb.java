package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class jb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107066d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb(ViewGroup viewGroup) {
        super(0);
        this.f107066d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f107066d;
        TextView textView = new TextView(viewGroup.getContext());
        textView.setTextColor(textView.getResources().getColor(R.color.BW_100_Alpha_0_5));
        textView.setTextSize(0, is4.a.h(textView.getContext(), R.dimen.f36736j4));
        textView.setGravity(17);
        textView.setBackgroundResource(R.drawable.a0j);
        viewGroup.setOnClickListener(ib.f106986d);
        return textView;
    }
}
