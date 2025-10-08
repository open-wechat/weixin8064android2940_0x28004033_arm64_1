package xq2;

import android.app.Activity;
import android.content.Intent;
import b32.a1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import pp2.f5;
import pp2.m9;

/* loaded from: classes2.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ Activity f426982d;

    /* renamed from: e */
    public final /* synthetic */ String f426983e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Activity activity, String str, Continuation continuation) {
        super(2, continuation);
        this.f426982d = activity;
        this.f426983e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f426982d, this.f426983e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        if (this.f426982d != null) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1 a1Var = a1.f11528a;
            Activity activity = this.f426982d;
            Intent intent = new Intent();
            intent.putExtra("feed_object_id", ah0.v.Y(this.f426983e));
            m9.c(a1Var, activity, intent.putExtra("key_need_related_list", false), false, 4, null);
        }
        return oh5.f0.f319900a;
    }
}
