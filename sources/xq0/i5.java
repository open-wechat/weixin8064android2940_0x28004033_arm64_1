package xq0;

import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class i5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ as0.f0 f426420d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShootComposingPluginLayout f426421e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f426422f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i5(as0.f0 f0Var, ShootComposingPluginLayout shootComposingPluginLayout, int i16, Continuation continuation) {
        super(2, continuation);
        this.f426420d = f0Var;
        this.f426421e = shootComposingPluginLayout;
        this.f426422f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i5(this.f426420d, this.f426421e, this.f426422f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i5 i5Var = (i5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        String strR = is4.a.r(this.f426421e.getContext(), R.string.m6h);
        kotlin.jvm.internal.o.f(strR, "getString(...)");
        String str = String.format(strR, Arrays.copyOf(new Object[]{new Integer(this.f426422f)}, 1));
        kotlin.jvm.internal.o.f(str, "format(...)");
        this.f426420d.d(str);
        return oh5.f0.f319900a;
    }
}
