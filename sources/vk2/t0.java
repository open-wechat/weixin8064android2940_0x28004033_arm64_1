package vk2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.in1;
import wq4.s52;

/* loaded from: classes.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f383895d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f383896e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f383895d = hVar;
        this.f383896e = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f383895d, continuation, this.f383896e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t0 t0Var = (t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.protobuf.g byteString = ((s52) ((m82.i) this.f383895d).f303345b).getByteString(1);
        if (byteString != null) {
            in1 in1Var = new in1();
            try {
                in1Var.parseFrom(byteString.g());
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
                in1Var = null;
            }
            this.f383896e.f292782d = in1Var;
        }
        return oh5.f0.f319900a;
    }
}
