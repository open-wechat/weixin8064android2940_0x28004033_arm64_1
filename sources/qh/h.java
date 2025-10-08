package qh;

import com.tencent.matrix.lifecycle.IBackgroundStatefulOwner;
import com.tencent.matrix.lifecycle.supervisor.AppStagedBackgroundOwner;
import com.tencent.wcdb.core.Database;
import di5.r;
import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a */
    public final q f336944a;

    /* renamed from: b */
    public final q f336945b;

    /* renamed from: c */
    public final boolean f336946c;

    /* renamed from: d */
    public final IBackgroundStatefulOwner f336947d;

    /* renamed from: e */
    public final long f336948e;

    /* renamed from: f */
    public final r f336949f;

    /* renamed from: g */
    public final di5.a f336950g;

    public h(boolean z16, IBackgroundStatefulOwner iBackgroundStatefulOwner, long j16, long j17, long j18, int i16, r rVar, di5.a aVar, int i17, kotlin.jvm.internal.i iVar) {
        boolean z17 = (i17 & 1) != 0 ? true : z16;
        IBackgroundStatefulOwner bgStatefulOwner = (i17 & 2) != 0 ? AppStagedBackgroundOwner.INSTANCE : iBackgroundStatefulOwner;
        long millis = (i17 & 4) != 0 ? TimeUnit.MINUTES.toMillis(3L) : j16;
        int i18 = i17 & 8;
        long j19 = Database.DictDefaultMatchValue;
        long j26 = i18 != 0 ? Long.MAX_VALUE : j17;
        j19 = (i17 & 16) == 0 ? j18 : j19;
        int i19 = (i17 & 32) != 0 ? 3 : i16;
        r callback = (i17 & 64) != 0 ? f.f336942d : rVar;
        di5.a extraPssFactory = (i17 & 128) != 0 ? g.f336943d : aVar;
        kotlin.jvm.internal.o.g(bgStatefulOwner, "bgStatefulOwner");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(extraPssFactory, "extraPssFactory");
        this.f336946c = z17;
        this.f336947d = bgStatefulOwner;
        this.f336948e = millis;
        this.f336949f = callback;
        this.f336950g = extraPssFactory;
        this.f336944a = new q(j26, i19, TimeUnit.MINUTES.toMillis(5L));
        this.f336945b = new q(j19, i19, 0L);
    }

    public String toString() {
        return "AppBgSumPssMonitorConfig(enable=" + this.f336946c + ", bgStatefulOwner=" + this.f336947d + ", checkInterval=" + this.f336948e + ", callback=" + this.f336949f.getClass().getName() + ", thresholdKB=" + this.f336944a + ", extraPssFactory=" + this.f336950g.getClass().getName() + ')';
    }
}
