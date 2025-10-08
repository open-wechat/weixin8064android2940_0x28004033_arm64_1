package rc2;

import android.content.Context;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f344297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f344299f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(m82.h hVar, Continuation continuation, f0 f0Var, Context context) {
        super(2, continuation);
        this.f344297d = hVar;
        this.f344298e = f0Var;
        this.f344299f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f344297d, continuation, this.f344298e, this.f344299f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f344297d).f303333b).f303331a;
        if (jVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f344298e.H, "add red packet failed errCode = " + jVar.f23798f + ", errType = " + jVar.f23797e, null);
            String string = jVar.f23799g;
            boolean z16 = string == null || string.length() == 0;
            Context context = this.f344299f;
            if (z16) {
                string = context.getString(R.string.e8m);
            }
            u7.makeText(context, string, 0).show();
        }
        return oh5.f0.f319900a;
    }
}
