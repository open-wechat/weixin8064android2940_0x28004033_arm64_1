package com.tencent.mm.plugin.finder.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class vn extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f125202d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125203e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, Continuation continuation) {
        super(2, continuation);
        this.f125203e = horizontalVideoPreviewLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vn(this.f125203e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((vn) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f125202d;
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f125203e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            horizontalVideoPreviewLayout.getFastSeekHelper().f();
            lo2.g.e(horizontalVideoPreviewLayout.getFastSeekHelper(), 0L, null, 3, null);
            this.f125202d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        horizontalVideoPreviewLayout.setPlayState(1);
        horizontalVideoPreviewLayout.s();
        return oh5.f0.f319900a;
    }
}
