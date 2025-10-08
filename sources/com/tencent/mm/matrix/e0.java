package com.tencent.mm.matrix;

import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.provider.Settings;
import android.widget.TextView;
import com.tencent.matrix.trace.core.AppMethodBeat;
import com.tencent.matrix.trace.view.FloatFrameView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import yg.e3;

/* loaded from: classes11.dex */
public abstract class e0 {

    /* renamed from: a, reason: collision with root package name */
    public static final r4 f64702a = r4.H("MatrixDelegate");

    public static void a(Context context, Intent intent) {
        TextView textView;
        ki.b bVar = (ki.b) pg.d.d().a(ki.b.class);
        if (bVar == null) {
            return;
        }
        if ("ENABLE_FPS".equals(intent.getAction())) {
            ri.m mVar = bVar.f289571n;
            boolean booleanExtra = intent.getBooleanExtra("ENABLE_FPS", mVar.f346037d);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra));
            if (booleanExtra) {
                mVar.g();
                mVar.i();
            } else {
                mVar.e();
                mVar.h();
            }
            if (a3.q()) {
                f64702a.putInt("clicfg_matrix_trace_fps_enable", booleanExtra ? 1 : -1);
                return;
            }
            return;
        }
        if ("ENABLE_FPS_FLOAT".equals(intent.getAction())) {
            Context context2 = a3.f181960a;
            if (ti.i.f364657o == null) {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    ti.i.f364657o = new ti.i(context2, new FloatFrameView(context2));
                } else {
                    try {
                        Object obj = ti.i.f364658p;
                        synchronized (obj) {
                            ti.i.f364656n.post(new ti.e(context2));
                            obj.wait();
                        }
                    } catch (InterruptedException unused) {
                    }
                }
            }
            ti.i iVar = ti.i.f364657o;
            String str = com.tencent.mm.app.z.f51272c;
            FloatFrameView floatFrameView = iVar.f364663d;
            if (floatFrameView != null && (textView = (TextView) floatFrameView.findViewById(R.id.dln)) != null) {
                textView.setText(str);
            }
            iVar.f364664e = new d0();
            boolean booleanExtra2 = intent.getBooleanExtra("ENABLE_FPS_FLOAT", false);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra2));
            if (booleanExtra2 && !Settings.canDrawOverlays(a3.f181960a)) {
                m2.e("Matrix.UISettingHandler", "permission denied for window type", null);
                return;
            }
            iVar.f364666g = true;
            if (booleanExtra2) {
                String str2 = com.tencent.matrix.lifecycle.owners.f0.f34132a;
                if (!com.tencent.matrix.lifecycle.owners.f0.f34152u) {
                    m2.s("Matrix.UISettingHandler", "not in the foreground now!", null);
                } else if (iVar.f364666g) {
                    ti.i.f364656n.post(new ti.f(iVar));
                }
            } else {
                ti.i.f364656n.post(new ti.g(iVar));
                iVar.f364666g = false;
            }
            if (a3.q()) {
                f64702a.putInt("ENABLE_FPS_FLOAT", booleanExtra2 ? 1 : -1);
                return;
            }
            return;
        }
        if ("ENABLE_START_UP".equals(intent.getAction())) {
            ri.e0 e0Var = bVar.f289570m;
            boolean booleanExtra3 = intent.getBooleanExtra("ENABLE_START_UP", e0Var.f346037d);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra3));
            if (booleanExtra3) {
                e0Var.g();
            } else {
                e0Var.e();
            }
            if (a3.q()) {
                f64702a.putInt("clicfg_matrix_trace_startup_enable", booleanExtra3 ? 1 : -1);
                return;
            }
            return;
        }
        if ("ENABLE_EVIL_METHOD".equals(intent.getAction())) {
            ri.c cVar = bVar.f289569i;
            boolean booleanExtra4 = intent.getBooleanExtra("ENABLE_EVIL_METHOD", cVar.f346037d);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra4));
            if (booleanExtra4) {
                cVar.g();
            } else {
                cVar.e();
            }
            if (a3.q()) {
                f64702a.putInt("clicfg_matrix_trace_evil_method_enable", booleanExtra4 ? 1 : -1);
                return;
            }
            return;
        }
        if ("ENABLE_ANR".equals(intent.getAction())) {
            ri.u uVar = bVar.f289572o;
            boolean booleanExtra5 = intent.getBooleanExtra("ENABLE_ANR", uVar.f346037d);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra5));
            if (booleanExtra5) {
                uVar.g();
            } else {
                uVar.e();
            }
            if (a3.q()) {
                f64702a.putInt("clicfg_matrix_trace_anr_enable", booleanExtra5 ? 1 : -1);
                return;
            }
            return;
        }
        if ("ENABLE_METHOD_BEAT".equals(intent.getAction())) {
            AppMethodBeat appMethodBeat = AppMethodBeat.getInstance();
            boolean booleanExtra6 = intent.getBooleanExtra("ENABLE_METHOD_BEAT", appMethodBeat.isAlive());
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra6));
            if (booleanExtra6) {
                appMethodBeat.onStart();
                return;
            } else {
                appMethodBeat.onStop();
                return;
            }
        }
        if ("ENABLE_DEV_LOG".equals(intent.getAction())) {
            boolean booleanExtra7 = intent.getBooleanExtra("ENABLE_DEV_LOG", false);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra7));
            bVar.f289568h.f298251h = booleanExtra7;
            return;
        }
        if ("MODIFY_EVIL_THRESHOLD".equals(intent.getAction())) {
            long longExtra = intent.getLongExtra("MODIFY_EVIL_THRESHOLD", 700L);
            bVar.f289569i.f346009f = longExtra;
            if (a3.q()) {
                f64702a.putLong("clicfg_matrix_trace_evil_method_threshold", longExtra);
                return;
            }
            return;
        }
        if ("ENABLE_BATTERY".equals(intent.getAction())) {
            boolean booleanExtra8 = intent.getBooleanExtra("ENABLE_BATTERY", false);
            m2.j("Matrix.UISettingHandler", "action=%s isEnable=%s", intent.getAction(), Boolean.valueOf(booleanExtra8));
            wg.u uVar2 = (wg.u) pg.d.d().a(wg.u.class);
            if (booleanExtra8) {
                uVar2.e();
            } else {
                int i16 = uVar2.f423598g;
                if (i16 == 8) {
                    throw new RuntimeException("plugin stop, but plugin has been already destroyed");
                }
                if (!(i16 == 2)) {
                    throw new RuntimeException("plugin stop, but plugin is never started");
                }
                uVar2.f423598g = 4;
                xh.c cVar2 = uVar2.f423595d;
                if (cVar2 == null) {
                    throw new RuntimeException("plugin stop, plugin listener is null");
                }
                cVar2.a(uVar2);
                xg.f0 f0Var = uVar2.f391888h;
                f0Var.getClass();
                synchronized (xg.f0.class) {
                    if (f0Var.f423270m) {
                        f0Var.f423265e.removeCallbacksAndMessages(null);
                        Iterator it = ((ArrayList) f0Var.f423264d.f423235y).iterator();
                        while (it.hasNext()) {
                            ((e3) it.next()).e();
                        }
                        f0Var.f423270m = false;
                    }
                }
            }
            if (a3.q()) {
                f64702a.putInt("ENABLE_BATTERY", booleanExtra8 ? 1 : -1);
            }
        }
    }
}
