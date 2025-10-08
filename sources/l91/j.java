package l91;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class j {

    /* renamed from: a */
    public Context f296802a;

    /* renamed from: b */
    public final Intent f296803b;

    /* renamed from: c */
    public final AppBrandInitConfigWC f296804c;

    /* renamed from: d */
    public final AppBrandStatObject f296805d;

    public j(Context ctx, Intent intent, AppBrandInitConfigWC initConfig, AppBrandStatObject statObject) {
        o.g(ctx, "ctx");
        o.g(intent, "intent");
        o.g(initConfig, "initConfig");
        o.g(statObject, "statObject");
        this.f296802a = ctx;
        this.f296803b = intent;
        this.f296804c = initConfig;
        this.f296805d = statObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return o.b(this.f296802a, jVar.f296802a) && o.b(this.f296803b, jVar.f296803b) && o.b(this.f296804c, jVar.f296804c) && o.b(this.f296805d, jVar.f296805d);
    }

    public int hashCode() {
        return (((((this.f296802a.hashCode() * 31) + this.f296803b.hashCode()) * 31) + this.f296804c.hashCode()) * 31) + this.f296805d.hashCode();
    }

    public String toString() {
        return "PendingIntentTask(ctx=" + this.f296802a + ", intent=" + this.f296803b + ", initConfig=" + this.f296804c + ", statObject=" + this.f296805d + ')';
    }
}
