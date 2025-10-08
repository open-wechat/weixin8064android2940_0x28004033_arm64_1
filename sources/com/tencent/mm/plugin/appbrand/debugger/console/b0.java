package com.tencent.mm.plugin.appbrand.debugger.console;

import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f73223d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(d0 d0Var) {
        super(0);
        this.f73223d = d0Var;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = new FrameLayout(a3.f181960a);
        v vVar = (v) ((oh5.n) this.f73223d.f73232d).getValue();
        vVar.setOnClickListener(z.f73296d);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = is4.a.f(frameLayout.getContext(), R.dimen.f36487c6);
        frameLayout.addView(vVar, layoutParams);
        frameLayout.setOnClickListener(new a0(vVar));
        return frameLayout;
    }
}
