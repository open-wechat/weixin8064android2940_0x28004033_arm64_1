package nq0;

import com.tencent.maas.model.time.MJTime;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final a f313329a;

    /* renamed from: b, reason: collision with root package name */
    public final String f313330b;

    /* renamed from: c, reason: collision with root package name */
    public final MJTime f313331c;

    public f(a snapshotType, String title, MJTime playheadTime) {
        o.g(snapshotType, "snapshotType");
        o.g(title, "title");
        o.g(playheadTime, "playheadTime");
        this.f313329a = snapshotType;
        this.f313330b = title;
        this.f313331c = playheadTime;
    }
}
