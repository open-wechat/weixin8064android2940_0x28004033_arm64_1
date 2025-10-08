package v41;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes6.dex */
public final class q implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ u f378258a;

    /* renamed from: b */
    public final /* synthetic */ kotlinx.coroutines.q f378259b;

    public q(u uVar, kotlinx.coroutines.q qVar) {
        this.f378258a = uVar;
        this.f378259b = qVar;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        m2.j("Luggage.JsApiOpenChatTool", "requestCode:" + i16 + " resultCode: " + i17, null);
        if (i16 != this.f378258a.f378273g) {
            return false;
        }
        f51.d dVar = f51.f.f225949d;
        kotlinx.coroutines.q qVar = this.f378259b;
        if (i17 != -1) {
            if (i17 == 0 || i17 == 1) {
                c cVar = new c(f51.f.f225947b);
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar)));
            } else {
                c cVar2 = new c(dVar);
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar2)));
            }
        } else {
            if (intent == null) {
                m2.s("Luggage.JsApiOpenChatTool", "data is null, error", null);
                c cVar3 = new c(dVar);
                Result.Companion companion3 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar3)));
                return true;
            }
            String stringExtra = intent.getStringExtra("Select_Conv_User");
            if (stringExtra == null || stringExtra.length() == 0) {
                c cVar4 = new c(dVar);
                Result.Companion companion4 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar4)));
                return true;
            }
            ((kotlinx.coroutines.r) qVar).r(h65.j.c(stringExtra, Integer.valueOf(intent.getIntExtra("KSelectUserChatType", 0))), null);
        }
        return true;
    }
}
