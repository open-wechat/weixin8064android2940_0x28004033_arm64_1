package ue;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextPaint;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import com.tencent.mm.ui.n9;
import eo.j0;
import java.util.List;

/* loaded from: classes8.dex */
public final class y implements z {

    /* renamed from: a */
    public static final y f372555a = new y();

    /* renamed from: b */
    public static z f372556b;

    @Override // ue.z
    public boolean a() {
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.a();
        }
        return false;
    }

    @Override // ue.z
    public int b(int i16) {
        z zVar = f372556b;
        return zVar != null ? zVar.b(i16) : i16;
    }

    @Override // ue.z
    public int c(Context context) {
        if (context == null) {
            return 0;
        }
        z zVar = f372556b;
        return zVar != null ? zVar.c(context) : n9.b(context);
    }

    @Override // ue.z
    public int d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        z zVar = f372556b;
        return zVar != null ? zVar.d(context) : j0.a(context, 0);
    }

    @Override // ue.z
    public boolean e() {
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.e();
        }
        return false;
    }

    @Override // ue.z
    public boolean f() {
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.f();
        }
        return false;
    }

    @Override // ue.z
    public void g(TextPaint textPaint) {
        z zVar = f372556b;
        if (zVar != null) {
            zVar.g(textPaint);
            return;
        }
        if (textPaint != null) {
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
        }
        if (textPaint != null) {
            textPaint.setStrokeWidth(0.8f);
        }
    }

    @Override // ue.z
    public boolean h(Context context) {
        Window window;
        View decorView;
        WindowInsets rootWindowInsets;
        DisplayCutout displayCutout;
        List<Rect> boundingRects;
        if (context == null) {
            return false;
        }
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.h(context);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (((activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || (rootWindowInsets = decorView.getRootWindowInsets()) == null || (displayCutout = rootWindowInsets.getDisplayCutout()) == null || (boundingRects = displayCutout.getBoundingRects()) == null) ? 0 : boundingRects.size()) <= 0) {
                return false;
            }
        } else if (!qt4.g.a(context) && !context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism") && !qt4.b.b(context)) {
            return false;
        }
        return true;
    }

    @Override // ue.z
    public boolean i(String str) {
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.i(str);
        }
        return false;
    }

    @Override // ue.z
    public boolean isDarkMode() {
        z zVar = f372556b;
        if (zVar != null) {
            return zVar.isDarkMode();
        }
        return false;
    }
}
