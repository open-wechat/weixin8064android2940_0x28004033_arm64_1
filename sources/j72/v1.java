package j72;

import android.view.View;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f278370d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c2 f278371e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d2 f278372f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f278373g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f278374h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f278375i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f278376m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(c2 c2Var, d2 d2Var, String str, TextView textView, String str2, View view, Continuation continuation) {
        super(2, continuation);
        this.f278371e = c2Var;
        this.f278372f = d2Var;
        this.f278373g = str;
        this.f278374h = textView;
        this.f278375i = str2;
        this.f278376m = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f278371e, this.f278372f, this.f278373g, this.f278374h, this.f278375i, this.f278376m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278370d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c2 c2Var = this.f278371e;
            d2 d2Var = this.f278372f;
            String str = this.f278373g;
            TextView textView = this.f278374h;
            String str2 = this.f278375i;
            View view = this.f278376m;
            this.f278370d = 1;
            if (c2.a(c2Var, d2Var, str, textView, str2, view, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
