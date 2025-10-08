package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.res.Resources;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class k6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f110741f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f110742g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(w7 w7Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f110740e = w7Var;
        this.f110741f = i16;
        this.f110742g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k6(this.f110740e, this.f110741f, this.f110742g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException, Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110739d;
        w7 w7Var = this.f110740e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w7Var.f111043z = qp2.c.a(qp2.f.f338740d, w7Var.getContext(), null, 0L, null, 10, null);
            qp2.f fVar = w7Var.f111043z;
            if (fVar != null) {
                fVar.a();
            }
            ld2.c2 c2Var = ld2.c2.f297580a;
            this.f110739d = 1;
            obj = c2Var.a(this.f110741f, this.f110742g, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        id2.b bVar = (id2.b) obj;
        qp2.f fVar2 = w7Var.f111043z;
        if (fVar2 != null) {
            fVar2.b();
        }
        boolean z16 = bVar.f269343a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            w7Var.P3();
            return f0Var;
        }
        tw4.u7.m(w7Var.getContext(), w7Var.getContext().getString(R.string.mkq));
        return f0Var;
    }
}
