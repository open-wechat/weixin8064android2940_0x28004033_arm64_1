package rk4;

import android.content.Context;
import androidx.activity.ComponentActivity;
import at2.i;
import bv4.n0;
import di5.p;
import e80.g1;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;
import y10.j0;

/* loaded from: classes.dex */
public final class c extends l implements p {

    /* renamed from: d */
    public int f346792d;

    /* renamed from: e */
    public final /* synthetic */ Context f346793e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f346794f;

    /* renamed from: g */
    public final /* synthetic */ int f346795g;

    /* renamed from: h */
    public final /* synthetic */ Continuation f346796h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context, ArrayList arrayList, int i16, Continuation continuation, Continuation continuation2) {
        super(2, continuation2);
        this.f346793e = context;
        this.f346794f = arrayList;
        this.f346795g = i16;
        this.f346796h = continuation;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f346793e, this.f346794f, this.f346795g, this.f346796h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f346792d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j0 j0Var = (j0) n0.c(j0.class);
            ComponentActivity componentActivity = (ComponentActivity) this.f346793e;
            ArrayList arrayList = this.f346794f;
            int i17 = this.f346795g;
            this.f346792d = 1;
            obj = ((i) j0Var).ga(componentActivity, 4, arrayList, i17, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        o0 o0Var = p1.f293216c;
        b bVar = new b(this.f346796h, (g1) obj, null);
        this.f346792d = 2;
        if (kotlinx.coroutines.l.g(o0Var, bVar, this) == aVar) {
            return aVar;
        }
        return f0.f319900a;
    }
}
