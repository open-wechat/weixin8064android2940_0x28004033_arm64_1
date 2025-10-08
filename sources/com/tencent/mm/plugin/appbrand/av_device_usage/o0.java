package com.tencent.mm.plugin.appbrand.av_device_usage;

import android.content.Context;
import android.telephony.TelephonyManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public final class o0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f72315a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f72316b;

    /* renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f72317c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f72318d;

    public o0(Context context, di5.l observer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(observer, "observer");
        this.f72315a = context;
        this.f72316b = observer;
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
        }
        this.f72317c = new AtomicBoolean(false);
        this.f72318d = oh5.h.a(new n0(this));
    }
}
