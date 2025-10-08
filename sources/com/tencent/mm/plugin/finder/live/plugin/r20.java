package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class r20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d30 f108049d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r20(d30 d30Var) {
        super(0);
        this.f108049d = d30Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = this.f108049d.f106319i;
        if (viewGroup != null) {
            return (TextView) viewGroup.findViewById(R.id.kwv);
        }
        kotlin.jvm.internal.o.o("root");
        throw null;
    }
}
