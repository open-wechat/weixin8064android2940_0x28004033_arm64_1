package tw4;

import android.view.View;
import com.tencent.mm.ui.base.VoiceSearchEditText;

/* loaded from: classes12.dex */
public class r9 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ VoiceSearchEditText f367785d;

    public r9(VoiceSearchEditText voiceSearchEditText) {
        this.f367785d = voiceSearchEditText;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        VoiceSearchEditText voiceSearchEditText = this.f367785d;
        boolean z17 = voiceSearchEditText.f186134m;
        if (z16 || !voiceSearchEditText.f186134m) {
            return;
        }
        VoiceSearchEditText.a(voiceSearchEditText);
        voiceSearchEditText.f186134m = false;
    }
}
