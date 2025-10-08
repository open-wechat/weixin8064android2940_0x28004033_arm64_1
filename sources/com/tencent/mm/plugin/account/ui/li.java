package com.tencent.mm.plugin.account.ui;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class li extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69685d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public li(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        super(0);
        this.f69685d = voicePhoneLanguageTipsUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (ViewGroup) this.f69685d.findViewById(R.id.rai);
    }
}
