package w85;

import android.speech.tts.TextToSpeech;
import com.tencent.mm.sdk.platformtools.m2;
import fd4.e;

/* loaded from: classes13.dex */
public final class b implements TextToSpeech.OnInitListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f389856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f389857b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.a f389858c;

    public b(String str, String str2, di5.a aVar) {
        this.f389856a = str;
        this.f389857b = str2;
        this.f389858c = aVar;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i16) {
        m2.j("MicroMsg.VoIPMPQuickAccept", "init tts engine success and ready to play", null);
        e.f227951a.c(this.f389856a, this.f389857b, new a(this.f389858c));
    }
}
