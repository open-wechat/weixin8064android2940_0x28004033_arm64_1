package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class bd0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106081d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f106082e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bd0(View view, int i16) {
        super(0);
        this.f106081d = view;
        this.f106082e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f106081d;
        view.setBackground(com.tencent.mm.ui.gk.e(view.getContext(), R.drawable.f38549a71, this.f106082e));
        return oh5.f0.f319900a;
    }
}
