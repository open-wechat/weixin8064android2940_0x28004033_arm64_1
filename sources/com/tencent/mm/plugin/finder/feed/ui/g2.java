package com.tencent.mm.plugin.finder.feed.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderErrorTipUI f104314d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(FinderErrorTipUI finderErrorTipUI) {
        super(0);
        this.f104314d = finderErrorTipUI;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f104314d.findViewById(R.id.cti);
        textView.setTextColor(-1);
        return textView;
    }
}
