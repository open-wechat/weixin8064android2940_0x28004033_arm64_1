package cj2;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d f24045d = new d();

    public d() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.o lifecycle;
        FinderThumbPlayerProxy finderThumbPlayerProxy = f.f24070b;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.stop();
            finderThumbPlayerProxy.b();
        }
        f.f24070b = null;
        f.f24071c = null;
        f.f24072d = null;
        FrameLayout frameLayout = f.f24073e;
        if (frameLayout != null) {
            androidx.lifecycle.x xVar = f.f24074f;
            if (xVar != null) {
                Context context = frameLayout.getContext();
                AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
                if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
                    lifecycle.c(xVar);
                }
            }
            f.f24074f = null;
            frameLayout.removeAllViews();
            ViewParent parent = frameLayout.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(frameLayout);
            }
        }
        f.f24073e = null;
        return oh5.f0.f319900a;
    }
}
