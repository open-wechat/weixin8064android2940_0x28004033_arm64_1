package f12;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.y;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import pp2.e7;

@cv4.b
/* loaded from: classes14.dex */
public final class a2 extends bv4.w implements e7 {

    /* renamed from: d, reason: collision with root package name */
    public final Handler f225459d = new Handler(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f225460e = new HashMap();

    public void aa(final int i16, final String scene, final String commentScene, Context context, Window window, long j16, long j17) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(window, "window");
        int i17 = Build.VERSION.SDK_INT;
        if (i17 < 26) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "beginRecordLiveFps: error sdk version too low, version=" + i17, null);
            return;
        }
        HashMap map = this.f225460e;
        y1 y1Var = (y1) map.get(Integer.valueOf(i16));
        if (y1Var != null) {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveFpsService", "beginRecordLiveFps: is recording, hashCode=" + i16 + ", frameTask=" + y1Var, null);
            return;
        }
        Integer numValueOf = Integer.valueOf(i16);
        y1 y1Var2 = new y1(scene, commentScene, new WeakReference(window), this.f225459d, j16, j17);
        Window window2 = (Window) y1Var2.f225631c.get();
        if (window2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveFpsService", "alive: error, window is null, this=" + y1Var2, null);
        } else {
            int iA = ri2.k.a(window2);
            v1 v1Var = new v1(iA);
            y1Var2.f225641m = SystemClock.elapsedRealtime();
            if (v1Var.f225607b <= 0) {
                v1Var.f225607b = System.nanoTime();
            }
            y1Var2.f225639k = iA;
            y1Var2.f225640l = iA;
            window2.addOnFrameMetricsAvailableListener(y1Var2, y1Var2.f225632d);
            y1Var2.f225635g = v1Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "beginRecordLiveFps: success, hashCode=" + i16 + ", scene=" + scene + ", commentScene=" + commentScene + ", feedId=" + ah0.v.t(j16) + ", liveId=" + ah0.v.t(j17), null);
        androidx.lifecycle.f fVar = new androidx.lifecycle.f() { // from class: com.tencent.mm.plugin.finder.FinderLiveFpsService$beginRecordLiveFps$2$observer$1
            @Override // androidx.lifecycle.f, androidx.lifecycle.h
            public void onDestroy(y owner) {
                o.g(owner, "owner");
                m2.j("FinderLiveFpsService", "onDestroy: remove record", null);
                this.f95987d.da(i16, scene, commentScene);
            }
        };
        y1Var2.f225643o = fVar;
        AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity != null) {
            y1Var2.f225644p = new WeakReference(appCompatActivity);
            appCompatActivity.getLifecycle().a(fVar);
        }
        map.put(numValueOf, y1Var2);
    }

    public void da(int i16, String scene, String commentScene) {
        oh5.f0 f0Var;
        WeakReference weakReference;
        AppCompatActivity appCompatActivity;
        androidx.lifecycle.o lifecycle;
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(commentScene, "commentScene");
        int i17 = Build.VERSION.SDK_INT;
        if (i17 < 26) {
            return;
        }
        y1 y1Var = (y1) this.f225460e.remove(Integer.valueOf(i16));
        if (y1Var != null) {
            if (y1Var.f225638j) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveFpsService", "dead: trigger multiple times! task=" + y1Var, null);
            } else {
                y1Var.f225642n = SystemClock.elapsedRealtime();
                v1 v1Var = y1Var.f225635g;
                WeakReference weakReference2 = y1Var.f225631c;
                if (v1Var != null) {
                    if (v1Var.f225608c <= 0) {
                        v1Var.f225608c = System.nanoTime();
                    }
                    Window window = (Window) weakReference2.get();
                    v1Var.f225612g = window != null ? ri2.k.a(window) : v1Var.f225606a;
                    y1Var.a("dead", v1Var);
                }
                MessageQueue.IdleHandler idleHandler = y1Var.f225645q;
                if (idleHandler != null) {
                    Looper.getMainLooper().getQueue().removeIdleHandler(idleHandler);
                    y1Var.f225645q = null;
                }
                Window window2 = (Window) weakReference2.get();
                if (window2 != null) {
                    window2.removeOnFrameMetricsAvailableListener(y1Var);
                }
                bv4.m mVarC = bv4.n0.c(a2.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                if (i17 < 26) {
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "report32406: error sdk version too low, version=" + i17, null);
                } else {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = y1Var.f225637i;
                    if (!arrayList2.isEmpty()) {
                        arrayList.addAll(arrayList2);
                        arrayList2.clear();
                    }
                    ah0.v.N("FinderLiveFpsService", new z1(arrayList, y1Var));
                }
                y1Var.f225638j = true;
                y1Var.f225635g = null;
            }
            androidx.lifecycle.f fVar = y1Var.f225643o;
            if (fVar != null && (weakReference = y1Var.f225644p) != null && (appCompatActivity = (AppCompatActivity) weakReference.get()) != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
                lifecycle.c(fVar);
            }
            y1Var.f225643o = null;
            y1Var.f225644p = null;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "endRecordLiveFps: success, frameTask=" + y1Var, null);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "endRecordLiveFps: record is null, scene=" + scene + ", commentScene=" + commentScene + ", hashCode=" + i16, null);
        }
    }
}
