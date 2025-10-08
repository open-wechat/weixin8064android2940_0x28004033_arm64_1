package uf;

import android.content.Context;
import android.view.GestureDetector;
import com.tencent.maas.base.Rect2;
import com.tencent.maas.base.Vec2;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Context f372601a;

    /* renamed from: b, reason: collision with root package name */
    public final Vec2 f372602b;

    /* renamed from: c, reason: collision with root package name */
    public final f f372603c;

    /* renamed from: d, reason: collision with root package name */
    public Rect2 f372604d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f372605e;

    /* renamed from: f, reason: collision with root package name */
    public float f372606f;

    /* renamed from: g, reason: collision with root package name */
    public float f372607g;

    public e(Context context, Vec2 viewSize, f gestureDetectorListener) {
        o.g(context, "context");
        o.g(viewSize, "viewSize");
        o.g(gestureDetectorListener, "gestureDetectorListener");
        this.f372601a = context;
        this.f372602b = viewSize;
        this.f372603c = gestureDetectorListener;
        this.f372607g = 1.0f;
        new k(context, new c(this));
        new h(context, new b(this));
        new GestureDetector(context, new d(this));
    }
}
