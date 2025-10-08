package cb5;

import android.view.View;
import android.widget.OverScroller;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final View f21917a;

    /* renamed from: b, reason: collision with root package name */
    public final long f21918b;

    /* renamed from: c, reason: collision with root package name */
    public final wa5.e f21919c;

    /* renamed from: d, reason: collision with root package name */
    public final long f21920d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f21921e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f21922f;

    /* renamed from: g, reason: collision with root package name */
    public final OverScroller f21923g;

    /* renamed from: h, reason: collision with root package name */
    public final Runnable f21924h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f21925i;

    public h(View view, long j16, wa5.e eVar, long j17, di5.l onUpdateValue, di5.a onEnd, kotlin.jvm.internal.i iVar) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(onUpdateValue, "onUpdateValue");
        kotlin.jvm.internal.o.g(onEnd, "onEnd");
        this.f21917a = view;
        this.f21918b = j16;
        this.f21919c = eVar;
        this.f21920d = j17;
        this.f21921e = onUpdateValue;
        this.f21922f = onEnd;
        this.f21923g = new OverScroller(view.getContext());
        this.f21924h = new g(this);
    }
}
