package com.tencent.mm.plugin.appbrand.task;

import android.content.Context;
import android.os.Process;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y3;

/* loaded from: classes6.dex */
public final class j0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f83870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f83871e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f83871e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j0(this.f83871e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f83870d;
        j jVar = this.f83871e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            i0 i0Var = new i0(jVar, null);
            this.f83870d = 1;
            if (y3.c(500L, i0Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Context context = a3.f181960a;
        String strI = jVar.i();
        int iA = rq4.b.a(context, strI);
        if (iA != 0) {
            try {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iA));
                Object obj2 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/process/ProcessOperator", "killProcess", "(Landroid/content/Context;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj2, "com/tencent/mm/process/ProcessOperator", "killProcess", "(Landroid/content/Context;Ljava/lang/String;)Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
            } catch (Throwable th6) {
                m2.e("MicroMsg.ProcessOperator", "killProcess, process[%s] pid[%d], e=%s", strI, Integer.valueOf(iA), th6);
            }
        }
        return oh5.f0.f319900a;
    }
}
