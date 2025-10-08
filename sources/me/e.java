package me;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import g4.a3;
import g4.b3;
import io.flutter.embedding.engine.systemchannels.PlatformChannel;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f304379a;

    /* renamed from: b, reason: collision with root package name */
    public final PlatformChannel f304380b;

    /* renamed from: c, reason: collision with root package name */
    public final d f304381c;

    /* renamed from: d, reason: collision with root package name */
    public PlatformChannel.SystemChromeStyle f304382d;

    /* renamed from: e, reason: collision with root package name */
    public int f304383e;

    /* renamed from: f, reason: collision with root package name */
    public final PlatformChannel.PlatformMessageHandler f304384f;

    public e(Activity activity, PlatformChannel platformChannel, d dVar) {
        a aVar = new a(this);
        this.f304384f = aVar;
        this.f304379a = activity;
        this.f304380b = platformChannel;
        platformChannel.setPlatformMessageHandler(aVar);
        this.f304381c = dVar;
        this.f304383e = 1280;
    }

    public final void a(PlatformChannel.SystemChromeStyle systemChromeStyle) {
        Window window = this.f304379a.getWindow();
        b3 b3Var = new b3(window, window.getDecorView());
        int i16 = Build.VERSION.SDK_INT;
        if (i16 < 30) {
            window.addFlags(Integer.MIN_VALUE);
            window.clearFlags(201326592);
        }
        PlatformChannel.Brightness brightness = systemChromeStyle.statusBarIconBrightness;
        a3 a3Var = b3Var.f235877a;
        if (brightness != null) {
            int i17 = c.f304378c[brightness.ordinal()];
            if (i17 == 1) {
                a3Var.e(true);
            } else if (i17 == 2) {
                a3Var.e(false);
            }
        }
        Integer num = systemChromeStyle.statusBarColor;
        if (num != null) {
            window.setStatusBarColor(num.intValue());
        }
        Boolean bool = systemChromeStyle.systemStatusBarContrastEnforced;
        if (bool != null && i16 >= 29) {
            window.setStatusBarContrastEnforced(bool.booleanValue());
        }
        if (i16 >= 26) {
            PlatformChannel.Brightness brightness2 = systemChromeStyle.systemNavigationBarIconBrightness;
            if (brightness2 != null) {
                int i18 = c.f304378c[brightness2.ordinal()];
                if (i18 == 1) {
                    a3Var.d(true);
                } else if (i18 == 2) {
                    a3Var.d(false);
                }
            }
            Integer num2 = systemChromeStyle.systemNavigationBarColor;
            if (num2 != null) {
                window.setNavigationBarColor(num2.intValue());
            }
        }
        Integer num3 = systemChromeStyle.systemNavigationBarDividerColor;
        if (num3 != null && i16 >= 28) {
            window.setNavigationBarDividerColor(num3.intValue());
        }
        Boolean bool2 = systemChromeStyle.systemNavigationBarContrastEnforced;
        if (bool2 != null && i16 >= 29) {
            window.setNavigationBarContrastEnforced(bool2.booleanValue());
        }
        this.f304382d = systemChromeStyle;
    }

    public void b() {
        this.f304379a.getWindow().getDecorView().setSystemUiVisibility(this.f304383e);
        PlatformChannel.SystemChromeStyle systemChromeStyle = this.f304382d;
        if (systemChromeStyle != null) {
            a(systemChromeStyle);
        }
    }
}
