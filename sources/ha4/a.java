package ha4;

import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import wq4.eb6;
import wq4.fb6;

/* loaded from: classes2.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a(eb6 req) {
        kotlin.jvm.internal.o.g(req, "req");
        fb6 fb6Var = new fb6();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = req;
        lVar.f66575b = fb6Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/transtexttospeech";
        lVar.f66577d = TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_SPACE_NOT_ENOUGH;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66582i = 5000;
        k(lVar.a());
    }
}
