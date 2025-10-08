package com.tencent.mm.pluginsdk.ui.chat;

import android.widget.RadioGroup;
import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;

/* loaded from: classes13.dex */
public class n9 implements RadioGroup.OnCheckedChangeListener {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r1 f180147a;

    /* renamed from: b */
    public final /* synthetic */ p9 f180148b;

    public n9(p9 p9Var, com.tencent.mm.ui.widget.dialog.r1 r1Var) {
        this.f180148b = p9Var;
        this.f180147a = r1Var;
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i16) {
        p9 p9Var = this.f180148b;
        t9 t9Var = p9Var.f180178d;
        t9Var.R = i16;
        t9Var.f180240h.setText((CharSequence) t9Var.S.get(i16));
        t9 t9Var2 = p9Var.f180178d;
        VoiceInputLayout voiceInputLayout = t9Var2.f180236d;
        if (voiceInputLayout != null) {
            voiceInputLayout.setLangType(((Integer) t9Var2.T.get(t9Var2.R)).intValue());
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f180147a.f198589c;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        p9Var.f180178d.l(2);
    }
}
