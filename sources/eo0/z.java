package eo0;

import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes12.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f222454d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ko0.c f222455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Continuation continuation, ko0.c cVar) {
        super(1);
        this.f222454d = continuation;
        this.f222455e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Result.Companion companion = Result.INSTANCE;
        ko0.a aVar = (ko0.a) this.f222455e.f291759c;
        this.f222454d.resumeWith(Result.m311constructorimpl(new ko0.b((MJAsyncSpeechSubmitResponseInfo) obj, aVar.f291750b, aVar.f291751c)));
        return f0.f319900a;
    }
}
