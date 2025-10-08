package v41;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes.dex */
public final class m implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ n f378249a;

    /* renamed from: b */
    public final /* synthetic */ kotlinx.coroutines.q f378250b;

    public m(n nVar, kotlinx.coroutines.q qVar) {
        this.f378249a = nVar;
        this.f378250b = qVar;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        m2.j("Luggage.JsApiNotifyGroupMembers", "requestCode:" + i16 + " resultCode: " + i17, null);
        if (i16 != this.f378249a.f378251g) {
            return false;
        }
        kotlinx.coroutines.q qVar = this.f378250b;
        if (i17 == -1) {
            ((kotlinx.coroutines.r) qVar).r(Boolean.TRUE, null);
            return true;
        }
        if (i17 != 0) {
            return true;
        }
        c cVar = new c(f51.f.f225947b);
        Result.Companion companion = Result.INSTANCE;
        qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar)));
        return true;
    }
}
