package kf1;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.audio.BizAudioFlutterActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f289007d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f289008e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f289009f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f289010g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f289011h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str, long j16, String str2, Context context, Continuation continuation) {
        super(2, continuation);
        this.f289008e = str;
        this.f289009f = j16;
        this.f289010g = str2;
        this.f289011h = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f289008e, this.f289009f, this.f289010g, this.f289011h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f289007d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jf1.a aVar2 = cf1.a0.f23297i;
            jf1.a aVar3 = cf1.a0.f23297i;
            if (aVar3 != null) {
                this.f289007d = 1;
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
        Intent intent = new Intent();
        intent.putExtra("Contact_User", this.f289008e);
        intent.putExtra("force_get_contact", true);
        intent.putExtra("key_use_new_contact_profile", true);
        intent.putExtra("Contact_Scene", (int) this.f289009f);
        intent.putExtra("Contact_Scene_Note", this.f289010g);
        oq4.l.j(this.f289011h, Scopes.PROFILE, ".ui.ContactInfoUI", intent, null);
        return f0Var;
    }
}
