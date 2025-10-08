package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ d30 f107780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p20(d30 d30Var) {
        super(0);
        this.f107780d = d30Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f107780d.f106319i;
        if (viewGroup != null) {
            return viewGroup.findViewById(R.id.kwt);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
