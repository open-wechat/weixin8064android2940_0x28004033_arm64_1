package tr0;

import android.content.Context;
import android.graphics.RectF;
import bg.m;
import com.tencent.maas.moviecomposing.layout.OffsetRange;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public abstract class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public OffsetRange f366720a;

    /* renamed from: b, reason: collision with root package name */
    public final RectF f366721b;

    /* renamed from: c, reason: collision with root package name */
    public final m f366722c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f366723d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f366724e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f366725f;

    public h(Context context) {
        o.g(context, "context");
        this.f366720a = OffsetRange.c();
        this.f366721b = new RectF();
        this.f366722c = m.Narration;
        this.f366723d = oh5.h.a(new e(context));
        this.f366724e = oh5.h.a(new f(context));
        this.f366725f = oh5.h.a(new g(this));
    }
}
