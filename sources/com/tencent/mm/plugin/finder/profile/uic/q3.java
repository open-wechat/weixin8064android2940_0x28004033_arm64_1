package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f117247d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(g4 g4Var) {
        super(0);
        this.f117247d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f117247d.getActivity().findViewById(R.id.hq6);
    }
}
