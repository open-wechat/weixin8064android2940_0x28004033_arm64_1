package dh3;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import com.tencent.mm.plugin.radar.ui.RadarMemberView;

/* loaded from: classes13.dex */
public final class o implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RadarMemberView f211550d;

    public o(RadarMemberView radarMemberView) {
        this.f211550d = radarMemberView;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        s16.length();
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f211550d.f145774y;
        Button buttonG = g0Var != null ? g0Var.g(-1) : null;
        if (buttonG == null) {
            return;
        }
        buttonG.setEnabled(s16.length() > 0);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
