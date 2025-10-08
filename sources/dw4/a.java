package dw4;

import android.speech.tts.TextToSpeech;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.Locale;

/* loaded from: classes12.dex */
public class a implements TextToSpeech.OnInitListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f216872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f216873b;

    public a(c cVar, String str) {
        this.f216873b = cVar;
        this.f216872a = str;
    }

    @Override // android.speech.tts.TextToSpeech.OnInitListener
    public void onInit(int i16) {
        c cVar = this.f216873b;
        TextToSpeech textToSpeech = cVar.f216879c;
        if (textToSpeech != null) {
            textToSpeech.setLanguage(k2.j() ? Locale.CHINESE : Locale.ENGLISH);
            cVar.f216879c.speak(this.f216872a, 0, null);
        }
    }
}
