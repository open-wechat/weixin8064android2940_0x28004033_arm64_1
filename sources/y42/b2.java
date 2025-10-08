package y42;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import f74.k8;
import gf5.jx;
import gf5.vc0;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import vj.h9;
import vj.i9;

/* loaded from: classes2.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f429501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f429502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeakReference f429503f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(String str, WeakReference weakReference, Continuation continuation) {
        super(2, continuation);
        this.f429502e = str;
        this.f429503f = weakReference;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f429502e, this.f429503f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objC;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f429501d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x74.l lVar = x74.l.f421331a;
            this.f429501d = 1;
            objC = lVar.c(this.f429502e, this);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objC = obj;
        }
        jx jxVar = (jx) objC;
        Activity activity = (Activity) this.f429503f.get();
        boolean z16 = activity != null && activity.isFinishing();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            return f0Var;
        }
        ah0.v.V(a2.f429479d);
        if (jxVar != null) {
            h9 h9VarKa = ((k8) ((i9) bv4.n0.c(i9.class))).Ka();
            Context context = a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            h9.e(h9VarKa, context, jxVar, vc0.TingScene_FinderChat, new x74.e(null, 0, 1613, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null), null, 16, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.JumperUtils", "jumpToTingCategory getCategoryItem failed", null);
        }
        return f0Var;
    }
}
