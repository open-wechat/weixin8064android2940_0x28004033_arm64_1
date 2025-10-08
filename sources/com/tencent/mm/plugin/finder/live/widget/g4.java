package com.tencent.mm.plugin.finder.live.widget;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f111862d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g4(r4 r4Var) {
        super(0);
        this.f111862d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        r4 r4Var = this.f111862d;
        LiveBottomSheetPanel liveBottomSheetPanel = r4Var.f113003p;
        if (liveBottomSheetPanel == null) {
            kotlin.jvm.internal.o.o("container");
            throw null;
        }
        if (!liveBottomSheetPanel.isShowing) {
            liveBottomSheetPanel.f();
        }
        TextView textView = r4Var.f112993f;
        if (textView != null) {
            textView.setVisibility(8);
        }
        FrameLayout frameLayout = r4Var.f112994g;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        r4Var.e();
        return oh5.f0.f319900a;
    }
}
