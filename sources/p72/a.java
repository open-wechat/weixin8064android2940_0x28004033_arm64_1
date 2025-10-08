package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class a extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f325583d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325584e;

    /* renamed from: f, reason: collision with root package name */
    public int f325585f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ScreenShotView screenShotView, Continuation continuation) {
        super(continuation);
        this.f325584e = screenShotView;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f325583d = obj;
        this.f325585f |= Integer.MIN_VALUE;
        return this.f325584e.a(this);
    }
}
