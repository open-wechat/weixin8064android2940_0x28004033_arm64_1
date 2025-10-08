package p72;

import bv4.n0;
import com.tencent.mm.plugin.finder.live.controller.screenshotshare.view.ScreenShotView;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import v80.w1;
import w80.b2;
import wq4.cn1;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScreenShotView f325590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cn1 f325591e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ScreenShotView screenShotView, cn1 cn1Var, Continuation continuation) {
        super(2, continuation);
        this.f325590d = screenShotView;
        this.f325591e = cn1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f325590d, this.f325591e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        try {
            return ((w1) ((b2) n0.c(b2.class))).fa(this.f325590d.getContext(), this.f325591e.getString(10), 12, 0);
        } catch (Exception e16) {
            m2.e("FinderLiveScreenShotView", "create qr error:" + e16, null);
            return null;
        }
    }
}
