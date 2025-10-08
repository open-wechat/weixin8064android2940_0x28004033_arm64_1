package l91;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: h, reason: collision with root package name */
    public static ServiceConnection f296784h;

    /* renamed from: a, reason: collision with root package name */
    public final Context f296785a;

    /* renamed from: b, reason: collision with root package name */
    public final Intent f296786b;

    /* renamed from: c, reason: collision with root package name */
    public final AppBrandInitConfigWC f296787c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.task.j f296788d;

    /* renamed from: e, reason: collision with root package name */
    public final AppBrandStatObject f296789e;

    /* renamed from: f, reason: collision with root package name */
    public int f296790f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f296791g;

    public c(Context ctx, Intent startAppBrandIntent, AppBrandInitConfigWC cfg, com.tencent.mm.plugin.appbrand.task.j task, AppBrandStatObject stat) {
        o.g(ctx, "ctx");
        o.g(startAppBrandIntent, "startAppBrandIntent");
        o.g(cfg, "cfg");
        o.g(task, "task");
        o.g(stat, "stat");
        this.f296785a = ctx;
        this.f296786b = startAppBrandIntent;
        this.f296787c = cfg;
        this.f296788d = task;
        this.f296789e = stat;
        this.f296790f = -1;
        this.f296791g = oh5.h.a(new a(this));
    }
}
