package nd4;

import android.speech.tts.TextToSpeech;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class k0 implements TextToSpeech.OnInitListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f310440a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f310441b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m0 f310442c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f310443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f310444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f310445f;

    public k0(String str, String str2, m0 m0Var, String str3, boolean z16, boolean z17) {
        this.f310440a = str;
        this.f310441b = str2;
        this.f310442c = m0Var;
        this.f310443d = str3;
        this.f310444e = z16;
        this.f310445f = z17;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public final void onInit(int i16) {
        m2.j("MicroMsg.VoIP.VoIPAudioManager", "init tts engine success and ready to play", null);
        fd4.e.f227951a.c(this.f310440a, this.f310441b, new j0(this.f310442c, this.f310443d, this.f310444e, this.f310445f));
    }
}
