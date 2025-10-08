package eo0;

import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import kotlin.Result;
import oh5.f0;

/* loaded from: classes12.dex */
public final class i extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ kotlinx.coroutines.q f222389d;

    /* renamed from: e */
    public final /* synthetic */ ko0.c f222390e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(kotlinx.coroutines.q qVar, ko0.c cVar) {
        super(1);
        this.f222389d = qVar;
        this.f222390e = cVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo = (MJAsyncSpeechSubmitResponseInfo) obj;
        Result.Companion companion = Result.INSTANCE;
        ko0.p pVar = (ko0.p) this.f222390e.f291759c;
        ((kotlinx.coroutines.r) this.f222389d).resumeWith(Result.m311constructorimpl(new ko0.q(pVar.f291802a, pVar.f291803b, pVar.f291804c, mJAsyncSpeechSubmitResponseInfo, pVar.f291805d)));
        return f0.f319900a;
    }
}
