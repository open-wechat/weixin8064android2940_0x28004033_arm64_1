package p72;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ShellView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.cn1;

/* loaded from: classes.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShellView f325653e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325654f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325655g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f325656h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ cn1 f325657i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f325658m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f325659n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ShellView shellView, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3, cn1 cn1Var, boolean z16, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f325653e = shellView;
        this.f325654f = bitmap;
        this.f325655g = bitmap2;
        this.f325656h = bitmap3;
        this.f325657i = cn1Var;
        this.f325658m = z16;
        this.f325659n = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f325653e, this.f325654f, this.f325655g, this.f325656h, this.f325657i, this.f325658m, this.f325659n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325652d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ScreenShotView screenShotView = this.f325653e.f105747d;
            if (screenShotView == null) {
                kotlin.jvm.internal.o.o("screenShotView");
                throw null;
            }
            Bitmap bitmap = this.f325654f;
            Bitmap bitmap2 = this.f325655g;
            Bitmap bitmap3 = this.f325656h;
            cn1 cn1Var = this.f325657i;
            boolean z16 = this.f325658m;
            boolean z17 = this.f325659n;
            this.f325652d = 1;
            if (screenShotView.b(bitmap, bitmap2, bitmap3, cn1Var, z16, z17, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
