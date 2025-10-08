package com.tencent.mm.plugin;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.m;
import androidx.lifecycle.o;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import dz0.ma;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.embedding.engine.plugins.activity.ActivityAware;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import iw1.c0;
import iw1.e0;
import kotlin.Metadata;
import oy1.e;
import vr.b2;
import zs4.b;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/FlutterScreenshotCallbackPlugin;", "Lio/flutter/embedding/engine/plugins/FlutterPlugin;", "Lio/flutter/embedding/engine/plugins/activity/ActivityAware;", "Landroidx/lifecycle/v;", "Lcom/tencent/mm/sdk/platformtools/i7;", "<init>", "()V", "plugin-flutter-foundation_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FlutterScreenshotCallbackPlugin implements FlutterPlugin, ActivityAware, v, i7 {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f68223d;

    /* renamed from: e, reason: collision with root package name */
    public final String f68224e = "MicroMsg.FlutterScreenshotCallbackPlugin";

    /* renamed from: f, reason: collision with root package name */
    public Activity f68225f;

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onAttachedToActivity(ActivityPluginBinding binding) {
        o lifecycle;
        kotlin.jvm.internal.o.g(binding, "binding");
        m2.j(this.f68224e, "onAttachedToActivity", null);
        Activity activity = binding.getActivity();
        this.f68225f = activity;
        AppCompatActivity appCompatActivity = activity instanceof AppCompatActivity ? (AppCompatActivity) activity : null;
        if (appCompatActivity == null || (lifecycle = appCompatActivity.getLifecycle()) == null) {
            return;
        }
        lifecycle.a(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f68223d = new MethodChannel(binding.getBinaryMessenger(), "Flutter.onScreenShot");
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivity() {
        o lifecycle;
        StringBuilder sb6 = new StringBuilder("onDetachedFromActivity ");
        Activity activity = this.f68225f;
        sb6.append(activity != null ? Boolean.valueOf(activity.isFinishing()) : null);
        m2.j(this.f68224e, sb6.toString(), null);
        Activity activity2 = this.f68225f;
        AppCompatActivity appCompatActivity = activity2 instanceof AppCompatActivity ? (AppCompatActivity) activity2 : null;
        if (appCompatActivity != null && (lifecycle = appCompatActivity.getLifecycle()) != null) {
            lifecycle.c(this);
        }
        this.f68225f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onDetachedFromActivityForConfigChanges() {
        this.f68225f = null;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f68223d = null;
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityAware
    public void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        kotlin.jvm.internal.o.g(binding, "binding");
        this.f68225f = binding.getActivity();
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        String str = this.f68224e;
        m2.j(str, "onStateChanged() event = " + event, null);
        if (event == m.ON_RESUME) {
            Context context = a3.f181960a;
            boolean z16 = ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_flutter_enable_screen_shot_callback, 0) == 1;
            String str2 = z.f182616a;
            if (z16 && context != null) {
                try {
                    ((a15.c0) ((b2) n0.c(b2.class))).aa(context, this);
                } catch (Exception e16) {
                    m2.s(str, "registerScreenShotCallback fail e:%s", e16.getMessage());
                }
            }
        }
        if (event == m.ON_PAUSE) {
            Context context2 = a3.f181960a;
            boolean z17 = ((e) ((e0) n0.c(e0.class))).sa(c0.clicfg_flutter_enable_screen_shot_callback, 0) == 1;
            String str3 = z.f182616a;
            if (z17 && context2 != null) {
                try {
                    ((a15.c0) ((b2) n0.c(b2.class))).fa(context2, this);
                } catch (Exception e17) {
                    m2.s(str, "unregisterScreenShotCallback fail e:%s", e17.getMessage());
                }
            }
        }
    }

    @Override // com.tencent.mm.sdk.platformtools.i7
    public void t0(String str, long j16, boolean z16) {
        b.g(new ma(this));
    }
}
