package p35;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.appcompat.app.i0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import g4.h2;
import g4.i2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class i extends i0 {

    /* renamed from: f, reason: collision with root package name */
    public final Context f324131f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f324132g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(context, R.style.f49672fd);
        o.g(context, "context");
        this.f324131f = context;
        v(1);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view) {
        o.g(view, "view");
        super.setContentView(y(view, null));
    }

    public final void w() {
        int iD;
        Context context = this.f324131f;
        o.g(context, "context");
        int i16 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0);
        m2.j("MicroMsg.Edge2EdgeHelper", "navigation_mode: " + i16, null);
        if (i16 == 2) {
            iD = 0;
        } else {
            o.e(context, "null cannot be cast to non-null type android.app.Activity");
            iD = nk.d((Activity) context);
        }
        int iH = nk.h(context);
        FrameLayout frameLayout = this.f324132g;
        if (frameLayout != null) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
            androidx.coordinatorlayout.widget.c cVar = (androidx.coordinatorlayout.widget.c) layoutParams;
            if (!z()) {
                cVar.setMargins(0, iH, 0, iD);
            } else if (x() == 1) {
                cVar.setMargins(0, 0, iD, 0);
            } else if (x() == 3) {
                cVar.setMargins(iD, 0, 0, 0);
            }
            frameLayout.setLayoutParams(cVar);
        }
    }

    public final int x() {
        WindowManager windowManager;
        Display defaultDisplay;
        Window window = getWindow();
        if (window == null || (windowManager = window.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        return defaultDisplay.getRotation();
    }

    public final View y(View view, ViewGroup.LayoutParams layoutParams) {
        w();
        Window window = getWindow();
        if (window != null) {
            int i16 = Build.VERSION.SDK_INT;
            if (i16 >= 30) {
                i2.a(window, false);
            } else {
                h2.a(window, false);
            }
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            attributes.width = -1;
            attributes.height = -1;
            if (i16 >= 28) {
                attributes.layoutInDisplayCutoutMode = 3;
            }
            window.setAttributes(attributes);
            window.addFlags(512);
            window.addFlags(Integer.MIN_VALUE);
            window.getDecorView().setSystemUiVisibility(1792);
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
        }
        Context context = this.f324131f;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.e_j, (ViewGroup) null);
        o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        viewGroup.findViewById(R.id.t_9);
        FrameLayout frameLayout = (FrameLayout) viewGroup.findViewById(R.id.f40157sh5);
        this.f324132g = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
            if (layoutParams == null) {
                frameLayout.addView(view);
            } else {
                frameLayout.addView(view, layoutParams);
            }
        }
        o.g(context, "context");
        int i17 = Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0);
        m2.j("MicroMsg.Edge2EdgeHelper", "navigation_mode: " + i17, null);
        if (!(i17 == 2) && !z()) {
            View view2 = new View(context);
            view2.setBackground(view.getBackground());
            androidx.coordinatorlayout.widget.c cVar = new androidx.coordinatorlayout.widget.c(-1, nk.d((Activity) context));
            cVar.f6683c = 80;
            viewGroup.addView(view2, cVar);
        }
        return viewGroup;
    }

    public final boolean z() {
        return this.f324131f.getResources().getConfiguration().orientation == 2;
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        o.g(view, "view");
        super.setContentView(y(view, layoutParams));
    }

    @Override // androidx.appcompat.app.i0, android.app.Dialog
    public void setContentView(int i16) {
        View viewInflate = LayoutInflater.from(this.f324131f).inflate(i16, (ViewGroup) null);
        o.f(viewInflate, "inflate(...)");
        super.setContentView(y(viewInflate, null));
    }
}
