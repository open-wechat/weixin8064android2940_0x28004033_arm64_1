package rq0;

import com.tencent.maas.material.MJMaterialPack;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f347960d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(Continuation continuation) {
        super(2);
        this.f347960d = continuation;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        this.f347960d.resumeWith(Result.m311constructorimpl((MJMaterialPack) obj));
        return oh5.f0.f319900a;
    }
}
