package fd4;

import android.content.Context;
import android.speech.tts.UtteranceProgressListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import fm3.e0;

/* loaded from: classes13.dex */
public final class d extends UtteranceProgressListener {

    /* renamed from: a */
    public final /* synthetic */ String f227949a;

    /* renamed from: b */
    public final /* synthetic */ a f227950b;

    public d(String str, a aVar) {
        this.f227949a = str;
        this.f227950b = aVar;
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onDone(String str) {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "start tts player", null);
        e eVar = e.f227951a;
        e0 e0Var = new e0();
        e.f227956f = e0Var;
        Context context = a3.f181960a;
        a aVar = this.f227950b;
        String str2 = this.f227949a;
        e0Var.a(context, str2, 0, new c(aVar, str2));
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onError(String str) {
        m2.j("MicroMsg.VoIPCallingTTSUtil", "krxkli - UtteranceProgressListener: onError", null);
        f fVar = f.f227957a;
        f.f227962f = false;
        a aVar = this.f227950b;
        if (aVar != null) {
            aVar.onDone();
        }
    }

    @Override // android.speech.tts.UtteranceProgressListener
    public void onStart(String str) {
    }
}
