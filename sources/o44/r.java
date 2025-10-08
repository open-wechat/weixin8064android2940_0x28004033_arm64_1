package o44;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;

/* loaded from: classes7.dex */
public final class r extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f316509a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(kotlinx.coroutines.q qVar, Looper looper) {
        super(looper);
        this.f316509a = qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        super.handleMessage(msg);
        Bundle data = msg.getData();
        int i16 = data.getInt("key_authentication_type");
        int i17 = data.getInt("key_authentication_result_code");
        m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd] handleMessage " + i16 + ' ' + i17, null);
        k kVar = k.f316489d;
        kotlinx.coroutines.q qVar = this.f316509a;
        if (i17 == 100) {
            m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd] Succeeded", null);
            if (((kotlinx.coroutines.r) qVar).m()) {
                qVar.resumeWith(Result.m311constructorimpl(kVar));
                return;
            }
            return;
        }
        k kVar2 = k.f316490e;
        if (i17 == 101) {
            m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd] Failed", null);
            if (((kotlinx.coroutines.r) qVar).m()) {
                qVar.resumeWith(Result.m311constructorimpl(kVar2));
                return;
            }
            return;
        }
        k kVar3 = k.f316489d;
        if (i17 == 102) {
            m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd] Error ignore", null);
            return;
        }
        k kVar4 = k.f316489d;
        if (i17 == 103) {
            m2.j("MicroMsg.TeenModeUtil", "[checkSysPwd] Help ignore", null);
        }
    }
}
