package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f126178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(l1 l1Var) {
        super(0);
        this.f126178d = l1Var;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f126178d.getRootView().findViewById(R.id.f39169ec);
    }
}
