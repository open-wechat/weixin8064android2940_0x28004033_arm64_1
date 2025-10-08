package com.tencent.mm.feature.appbrand.support;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.event.StartActivityFromAppBrandEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f62003d;

    /* renamed from: e */
    public /* synthetic */ Object f62004e;

    /* renamed from: f */
    public final /* synthetic */ t f62005f;

    /* renamed from: g */
    public final /* synthetic */ StartActivityFromAppBrandEvent f62006g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(t tVar, StartActivityFromAppBrandEvent startActivityFromAppBrandEvent, Continuation continuation) {
        super(2, continuation);
        this.f62005f = tVar;
        this.f62006g = startActivityFromAppBrandEvent;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        r rVar = new r(this.f62005f, this.f62006g, continuation);
        rVar.f62004e = obj;
        return rVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.c0 c0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f62003d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        StartActivityFromAppBrandEvent startActivityFromAppBrandEvent = this.f62006g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f62004e;
            List listO6 = this.f62005f.o6();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listO6) {
                yr.b bVar = (yr.b) obj2;
                if (bVar.a() || kotlin.jvm.internal.o.b(bVar.getF61934d(), a3.f181961b)) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                m2.j("MicroMsg.AppBrandProcessManagerServiceImpl", "startActivityFromAppBrandUI no process to handle", null);
                Context context = a3.f181960a;
                Intent intent = startActivityFromAppBrandEvent.f73594g;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(intent);
                Collections.reverse(arrayList2);
                ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceImpl$startActivityFromAppBrandUI$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList2.get(0));
                ie0.a.f(context, "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceImpl$startActivityFromAppBrandUI$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return f0Var;
            }
            kotlin.jvm.internal.c0 c0Var2 = new kotlin.jvm.internal.c0();
            ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList arrayList4 = arrayList3;
                arrayList4.add(kotlinx.coroutines.l.d(x0Var, null, null, new q((yr.b) it.next(), startActivityFromAppBrandEvent, c0Var2, null), 3, null));
                arrayList3 = arrayList4;
            }
            this.f62004e = c0Var2;
            this.f62003d = 1;
            if (kotlinx.coroutines.h.c(arrayList3, this) == aVar) {
                return aVar;
            }
            c0Var = c0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (kotlin.jvm.internal.c0) this.f62004e;
            ResultKt.throwOnFailure(obj);
        }
        m2.j("MicroMsg.AppBrandProcessManagerServiceImpl", "startActivityFromAppBrandUI handled " + c0Var.f292771d, null);
        if (!c0Var.f292771d) {
            Context context2 = a3.f181960a;
            Intent intent2 = startActivityFromAppBrandEvent.f73594g;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(intent2);
            Collections.reverse(arrayList5);
            ie0.a.d(context2, arrayList5.toArray(), "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceImpl$startActivityFromAppBrandUI$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context2.startActivity((Intent) arrayList5.get(0));
            ie0.a.f(context2, "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceImpl$startActivityFromAppBrandUI$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        return f0Var;
    }
}
