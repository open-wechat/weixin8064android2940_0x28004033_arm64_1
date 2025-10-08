package tw4;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.ui.base.VoiceSearchEditText;

/* loaded from: classes12.dex */
public class q9 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ VoiceSearchEditText f367771d;

    public q9(VoiceSearchEditText voiceSearchEditText) {
        this.f367771d = voiceSearchEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        VoiceSearchEditText voiceSearchEditText = this.f367771d;
        voiceSearchEditText.f186134m = true;
        VoiceSearchEditText.a(voiceSearchEditText);
    }
}
