package p72;

import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325586d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(ScreenShotView screenShotView, Continuation continuation) {
        super(2, continuation);
        this.f325586d = screenShotView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f325586d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return com.tencent.mm.sdk.platformtools.x.W(this.f325586d.f105731f);
    }
}
