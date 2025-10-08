package com.tencent.mm.plugin.ting.uic;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import io.flutter.embedding.android.FlutterView;

/* loaded from: classes9.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f164833d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity appCompatActivity) {
        super(0);
        this.f164833d = appCompatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity appCompatActivity = this.f164833d;
        kotlin.jvm.internal.o.e(appCompatActivity, "null cannot be cast to non-null type com.tencent.mm.plugin.ting.TingFlutterActivity");
        FrameLayout frameLayoutL6 = ((TingFlutterActivity) appCompatActivity).L6();
        if (frameLayoutL6.getChildCount() > 0) {
            View childAt = frameLayoutL6.getChildAt(0);
            if (childAt instanceof FlutterView) {
                return (FlutterView) childAt;
            }
        }
        return null;
    }
}
