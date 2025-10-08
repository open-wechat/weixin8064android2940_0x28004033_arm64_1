package f74;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f227071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f227072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f227073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f227074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f227075h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(String str, long j16, String str2, Context context, Continuation continuation) {
        super(2, continuation);
        this.f227072e = str;
        this.f227073f = j16;
        this.f227074g = str2;
        this.f227075h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f227072e, this.f227073f, this.f227074g, this.f227075h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f227071d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            f6 f6Var = u7.f227023s;
            p74.a aVar2 = u7.f227025u;
            if (aVar2 != null) {
                this.f227071d = 1;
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
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f227072e);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene", (int) this.f227073f);
        intent.putExtra("Contact_Scene_Note", this.f227074g);
        oq4.l.j(this.f227075h, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return f0Var;
    }
}
