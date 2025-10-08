package xh1;

import android.graphics.Point;
import android.view.View;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rd5.t0;

/* loaded from: classes13.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f423757d;

    /* renamed from: e */
    public final /* synthetic */ k f423758e;

    /* renamed from: f */
    public final /* synthetic */ View f423759f;

    /* renamed from: g */
    public final /* synthetic */ yh1.b f423760g;

    /* renamed from: h */
    public final /* synthetic */ wt.y f423761h;

    /* renamed from: i */
    public final /* synthetic */ Point f423762i;

    /* renamed from: m */
    public final /* synthetic */ Point f423763m;

    /* renamed from: n */
    public final /* synthetic */ int f423764n;

    /* renamed from: o */
    public final /* synthetic */ k75.a f423765o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, View view, yh1.b bVar, wt.y yVar, Point point, Point point2, int i16, k75.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f423758e = kVar;
        this.f423759f = view;
        this.f423760g = bVar;
        this.f423761h = yVar;
        this.f423762i = point;
        this.f423763m = point2;
        this.f423764n = i16;
        this.f423765o = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f423758e, this.f423759f, this.f423760g, this.f423761h, this.f423762i, this.f423763m, this.f423764n, this.f423765o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f423757d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = this.f423758e;
            View view = this.f423759f;
            yh1.b bVar = this.f423760g;
            this.f423757d = 1;
            k.a(kVar, view, bVar, this);
            if (f0Var == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ((t0) t0.f344539d).B(new i(this.f423761h, this.f423762i, this.f423763m, this.f423760g, this.f423758e, this.f423764n, this.f423759f, this.f423765o));
        return f0Var;
    }
}
