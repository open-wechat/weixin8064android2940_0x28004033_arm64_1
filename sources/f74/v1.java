package f74;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class v1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227043d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227044e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f227045f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f227044e = str;
        this.f227045f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v1(this.f227044e, this.f227045f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227043d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f227043d = 1;
                ((TingFlutterActivity) aVar2).S6(this);
                if (f0Var == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        StringBuilder sb6 = new StringBuilder("goToProfile userName: ");
        String str = this.f227044e;
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", sb6.toString(), null);
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "goToProfile contact is null", null);
            return f0Var;
        }
        if (!d3VarN.u2()) {
            com.tencent.mm.sdk.platformtools.m2.j("FlutterTingInteractPlugin", "goToProfile user is not contact", null);
            return f0Var;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        oq4.l.j(this.f227045f, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return f0Var;
    }
}
