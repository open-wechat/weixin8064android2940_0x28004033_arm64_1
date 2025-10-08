package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f116749d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(g4 g4Var) {
        super(0);
        this.f116749d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f116749d.getActivity().findViewById(R.id.d9l);
    }
}
