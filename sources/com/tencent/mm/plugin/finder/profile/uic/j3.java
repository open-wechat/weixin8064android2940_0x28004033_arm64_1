package com.tencent.mm.plugin.finder.profile.uic;

import android.widget.CheckBox;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class j3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f116984d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j3(g4 g4Var) {
        super(0);
        this.f116984d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (CheckBox) this.f116984d.getActivity().findViewById(R.id.d9k);
    }
}
