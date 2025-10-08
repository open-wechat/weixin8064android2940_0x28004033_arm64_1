package bh3;

import android.text.Editable;
import android.text.TextWatcher;
import com.tencent.mm.plugin.qqmail.ui.MailAddrsViewControl;
import java.util.regex.Pattern;

/* loaded from: classes6.dex */
public class k2 implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrsViewControl f16039d;

    public k2(MailAddrsViewControl mailAddrsViewControl) {
        this.f16039d = mailAddrsViewControl;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        String string = charSequence.toString();
        boolean zEndsWith = string.endsWith("\n");
        MailAddrsViewControl mailAddrsViewControl = this.f16039d;
        if (zEndsWith || string.endsWith(" ")) {
            Pattern pattern = MailAddrsViewControl.f145667p;
            mailAddrsViewControl.e(string, true);
        }
        mailAddrsViewControl.a();
    }
}
