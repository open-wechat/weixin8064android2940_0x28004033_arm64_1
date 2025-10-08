package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f325592d;

    /* renamed from: e, reason: collision with root package name */
    public Object f325593e;

    /* renamed from: f, reason: collision with root package name */
    public Object f325594f;

    /* renamed from: g, reason: collision with root package name */
    public Object f325595g;

    /* renamed from: h, reason: collision with root package name */
    public Object f325596h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f325597i;

    /* renamed from: m, reason: collision with root package name */
    public int f325598m;

    /* renamed from: n, reason: collision with root package name */
    public float f325599n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f325600o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325601p;

    /* renamed from: q, reason: collision with root package name */
    public int f325602q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ScreenShotView screenShotView, Continuation continuation) {
        super(continuation);
        this.f325601p = screenShotView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325600o = obj;
        this.f325602q |= Integer.MIN_VALUE;
        return this.f325601p.b(null, null, null, null, false, false, this);
    }
}
