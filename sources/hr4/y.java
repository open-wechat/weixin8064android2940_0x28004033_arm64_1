package hr4;

import android.content.Context;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public class y {

    /* renamed from: e, reason: collision with root package name */
    public static final long f264629e = TimeUnit.DAYS.toMillis(1) / 2;

    /* renamed from: a, reason: collision with root package name */
    public long f264630a;

    /* renamed from: b, reason: collision with root package name */
    public final long f264631b;

    /* renamed from: c, reason: collision with root package name */
    public final long f264632c;

    /* renamed from: d, reason: collision with root package name */
    public final x f264633d;

    public y(Context context) {
        w wVar = new w(context, "recovery_internal");
        wVar.e();
        this.f264633d = wVar;
        this.f264632c = wVar.getLong("internal_overheat_enable", 1L);
        this.f264630a = wVar.getLong("internal_last_ui_launched", 0L);
        this.f264631b = wVar.getLong("internal_ui_launch_interval", f264629e);
    }

    public void a() {
        w wVar = (w) this.f264633d;
        wVar.g("internal_overheat_enable", this.f264632c);
        wVar.g("internal_last_ui_launched", this.f264630a);
        wVar.g("internal_ui_launch_interval", this.f264631b);
        wVar.h();
    }
}
