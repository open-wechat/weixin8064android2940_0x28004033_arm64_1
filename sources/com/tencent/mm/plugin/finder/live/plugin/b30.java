package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b30 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d30 f106048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b30(d30 d30Var) {
        super(0);
        this.f106048d = d30Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f106048d.f106319i;
        if (viewGroup != null) {
            return (TextView) viewGroup.findViewById(R.id.kwy);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
