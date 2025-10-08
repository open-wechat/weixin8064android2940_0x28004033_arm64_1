package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class h80 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f106845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h80(ViewGroup viewGroup) {
        super(0);
        this.f106845d = viewGroup;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f106845d.findViewById(R.id.fmi);
        com.tencent.mm.ui.oj.p0(textView.getPaint());
        return textView;
    }
}
