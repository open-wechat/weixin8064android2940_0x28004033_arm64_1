package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.tencent.mm.R;
import hl.g1;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f196184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f196185e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(a0 a0Var, x25.l0 l0Var) {
        super(0);
        this.f196184d = a0Var;
        this.f196185e = l0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a0 a0Var = this.f196184d;
        a0Var.f196116g = new g1(LayoutInflater.from(a0Var.getActivity()).inflate(R.layout.c5k, (ViewGroup) null));
        a0Var.I3(this.f196185e, false);
        g1 g1Var = a0Var.f196116g;
        if (g1Var != null) {
            return g1Var.f262637a;
        }
        return null;
    }
}
