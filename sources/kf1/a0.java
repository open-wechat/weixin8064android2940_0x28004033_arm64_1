package kf1;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f289003d;

    /* renamed from: e */
    public final /* synthetic */ String f289004e;

    /* renamed from: f */
    public final /* synthetic */ Context f289005f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f289004e = str;
        this.f289005f = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f289004e, this.f289005f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289003d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289003d = 1;
                ((BizAudioFlutterActivity) aVar3).Q6(this);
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
        String str = this.f289004e;
        sb6.append(str);
        m2.j("FlutterBizAudioInteractPlugin", sb6.toString(), null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN == null) {
            m2.j("FlutterBizAudioInteractPlugin", "goToProfile contact is null", null);
            return f0Var;
        }
        if (!d3VarN.u2()) {
            m2.j("FlutterBizAudioInteractPlugin", "goToProfile user is not contact", null);
            return f0Var;
        }
        Intent intent = new Intent();
        intent.putExtra("Contact_User", str);
        oq4.l.j(this.f289005f, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return f0Var;
    }
}
