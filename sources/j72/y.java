package j72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f278413d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f278414e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f278415f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(v0 v0Var, String str, kotlinx.coroutines.q qVar) {
        super(1);
        this.f278413d = v0Var;
        this.f278414e = str;
        this.f278415f = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        m2.j(this.f278413d.f278368c, "follow biz " + this.f278414e + " result = " + zBooleanValue, null);
        ((kotlinx.coroutines.r) this.f278415f).resumeWith(Result.m311constructorimpl(Boolean.valueOf(zBooleanValue)));
        return oh5.f0.f319900a;
    }
}
