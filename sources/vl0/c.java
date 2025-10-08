package vl0;

import android.graphics.Bitmap;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes12.dex */
public final class c extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f384176d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f384177e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f384178f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f384179g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bitmap f384180h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, int i16, int i17, int i18, Bitmap bitmap, Continuation continuation) {
        super(2, continuation);
        this.f384176d = fVar;
        this.f384177e = i16;
        this.f384178f = i17;
        this.f384179g = i18;
        this.f384180h = bitmap;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f384176d, this.f384177e, this.f384178f, this.f384179g, this.f384180h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return this.f384176d.y(this.f384177e, this.f384178f, this.f384179g, this.f384180h, false);
    }
}
