package com.tencent.mm.sns_compose.page;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import j1.u2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.q84;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f183005d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q84 f183006e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f183007f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u2 f183008g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q84 q84Var, boolean z16, u2 u2Var, Continuation continuation) {
        super(2, continuation);
        this.f183006e = q84Var;
        this.f183007f = z16;
        this.f183008g = u2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f183006e, this.f183007f, this.f183008g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f183005d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f183005d = 1;
            m2.j("PlatformOp", "getSnsMediaBitmap() called with: mediaId = " + this.f183006e.f408099d + ", thumb = " + this.f183007f, null);
            if (aVar == null) {
                return aVar;
            }
            obj = null;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null) {
            this.f183008g.setValue(a2.e.b(bitmap));
        }
        return oh5.f0.f319900a;
    }
}
