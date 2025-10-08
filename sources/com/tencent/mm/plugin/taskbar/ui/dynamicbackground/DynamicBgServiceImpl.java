package com.tencent.mm.plugin.taskbar.ui.dynamicbackground;

import a44.e;
import a44.g;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Point;
import com.tencent.cso.CsoLoader;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import jp.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import x34.j0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\u0018\u0000 \u00192\u00020\u0001:\u0001\u001aB\u0007\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/mm/plugin/taskbar/ui/dynamicbackground/DynamicBgServiceImpl;", "Ljp/c;", "Landroid/content/Context;", "context", "Landroid/graphics/Point;", "getDisplayRealSize", "", "getSleepTimeInMsPerFrame", "Loh5/f0;", "loadDynamicBgLibrary", "", "isEnableNativeDynamicBackground", "isInitCrash", "markDrawEndPoint", "markDrawStartPoint", "markWillCrash", "needMarkDrawPoint", "onInitCrash", "onInitStart", "onInitEnd", "enable", "setEnableNativeDynamicBackground", "willCrash", "<init>", "()V", "Companion", "a44/g", "plugin-taskbar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class DynamicBgServiceImpl implements c {
    public static final g Companion = new g(null);
    private static final String TAG = "MicroMsg.DynamicBgServiceImpl";
    private byte _hellAccFlag_;

    @Override // jp.c
    public Point getDisplayRealSize(Context context) {
        o.g(context, "context");
        return oj.h(context);
    }

    @Override // jp.c
    public float getSleepTimeInMsPerFrame() {
        return a44.c.f979c;
    }

    @Override // jp.c
    /* renamed from: isEnableNativeDynamicBackground */
    public boolean getIsEnable() {
        return j0.b();
    }

    @Override // jp.b
    public boolean isInitCrash() {
        return e.f986c;
    }

    @Override // jp.c
    public void loadDynamicBgLibrary() {
        m2.j(TAG, "loadDynamicBgLibrary", null);
        if (j0.b()) {
            e.c();
        }
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add("dynamicBg");
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/taskbar/ui/dynamicbackground/DynamicBgServiceImpl", "loadDynamicBgLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
            CsoLoader.e((String) arrayList.get(0));
            a.f(obj, "com/tencent/mm/plugin/taskbar/ui/dynamicbackground/DynamicBgServiceImpl", "loadDynamicBgLibrary", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        } catch (Throwable th6) {
            m2.n(TAG, th6, "DynamicBackgroundNative exception", new Object[0]);
            e.b();
        }
    }

    @Override // jp.b
    public void markDrawEndPoint() {
        e.a();
    }

    @Override // jp.b
    public void markDrawStartPoint() {
        if (e.f984a == null) {
            e.f984a = a3.d();
        }
        SharedPreferences sharedPreferences = e.f984a;
        if (sharedPreferences != null) {
            int i16 = sharedPreferences.getInt("dynamic_bg_draw_start_point_count", 0);
            m2.j("MicroMsg.DynamicBgCrashHelper", "markDrawStartPoint current: %d", Integer.valueOf(i16));
            if (i16 > 2) {
                j0.c(false);
                e.f984a.edit().putBoolean("dynamic_bg_will_crash", true).apply();
            }
            e.f984a.edit().putInt("dynamic_bg_draw_start_point_count", i16 + 1).apply();
        }
    }

    @Override // jp.b
    public void markWillCrash() {
        SharedPreferences sharedPreferences = e.f984a;
        m2.j("MicroMsg.DynamicBgCrashHelper", "markWillCrash", null);
        if (e.f984a == null) {
            e.f984a = a3.d();
        }
        if (e.f984a != null) {
            j0.c(false);
            e.f984a.edit().putBoolean("dynamic_bg_will_crash", true).apply();
        }
        e.f985b = true;
    }

    @Override // jp.b
    public boolean needMarkDrawPoint() {
        return e.f987d;
    }

    @Override // jp.b
    public void onInitCrash() {
        e.b();
    }

    @Override // jp.b
    public void onInitEnd() {
        SharedPreferences sharedPreferences = e.f984a;
        m2.j("MicroMsg.DynamicBgCrashHelper", "markInitEndPoint", null);
        e.f984a.edit().putInt("dynamic_bg_init_start_point_count", 0).apply();
        e.f984a.edit().putBoolean("dynamic_bg_will_crash", false).apply();
        e.f984a.edit().putBoolean("dynamic_bg_init_crash", false).apply();
        e.f985b = false;
        e.f986c = false;
        j0.c(true);
    }

    public void onInitStart() {
        e.c();
    }

    @Override // jp.c
    public void setEnableNativeDynamicBackground(boolean z16) {
        j0.c(z16);
    }

    @Override // jp.b
    public boolean willCrash() {
        return e.f985b;
    }
}
