package o44;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import android.os.Messenger;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import l44.a0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f316501d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f316502e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f316503f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f316504g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Activity activity, di5.a aVar, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f316502e = activity;
        this.f316503f = aVar;
        this.f316504g = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f316502e, this.f316503f, this.f316504g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f316501d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (a0.getService().A2()) {
                m2.j("MicroMsg.TeenModeUtil", "[checkNeedShowDialogAfterVerifyPwd] checkSysPwd", null);
                Activity activity = this.f316502e;
                this.f316501d = 1;
                kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar.j();
                m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd]", null);
                Intent intent = new Intent("com.android.action.PARENTAL_CREDENTIAL_AUTHENTICATE");
                intent.putExtra("key_authentication_messenger", new Messenger(new r(rVar, Looper.getMainLooper())));
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(999);
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/teenmode/utils/TeenModeUtil", "checkSysPwd", "(Landroid/app/Activity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                obj = rVar.i();
                if (obj == aVar) {
                    return aVar;
                }
            }
            return f0.f319900a;
        }
        if (i16 != 1) {
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f316503f.invoke();
            return f0.f319900a;
        }
        ResultKt.throwOnFailure(obj);
        if (obj != k.f316489d) {
            di5.a aVar2 = this.f316504g;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            return f0.f319900a;
        }
        m2.j("MicroMsg.TeenModeUtil", "[checkNeedShowDialogAfterVerifyPwd] checkSysPwd success", null);
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        n nVar = new n(this.f316502e, null);
        this.f316501d = 2;
        if (kotlinx.coroutines.l.g(f3Var, nVar, this) == aVar) {
            return aVar;
        }
        this.f316503f.invoke();
        return f0.f319900a;
    }
}
