package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106977d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i80(ViewGroup viewGroup) {
        super(0);
        this.f106977d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f106977d.findViewById(R.id.fmj);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        return textView;
    }
}
