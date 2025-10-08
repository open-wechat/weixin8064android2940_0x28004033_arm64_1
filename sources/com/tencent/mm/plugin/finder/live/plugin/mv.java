package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class mv extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ rv f107477d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv(rv rvVar) {
        super(0);
        this.f107477d = rvVar;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f107477d.f108181i.findViewById(R.id.hiz);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        return textView;
    }
}
