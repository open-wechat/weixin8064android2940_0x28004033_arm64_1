package iw0;

import android.os.Vibrator;
import com.tencent.mm.pluginsdk.ui.SpeechInputLayout;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f273146d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar) {
        super(0);
        this.f273146d = iVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f273146d;
        SpeechInputLayout speechInputLayout = iVar.f273156c;
        if (speechInputLayout != null) {
            speechInputLayout.d(3);
        }
        Vibrator vibrator = iVar.f273165l;
        if (vibrator != null) {
            vibrator.vibrate(30L);
        }
        iVar.f273167n = kotlinx.coroutines.l.d(y0.b(), null, null, new g(iVar, null), 3, null);
        return f0.f319900a;
    }
}
