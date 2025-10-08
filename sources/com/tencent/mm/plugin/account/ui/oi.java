package com.tencent.mm.plugin.account.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class oi extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VoicePhoneLanguageTipsUI f69750d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi(VoicePhoneLanguageTipsUI voicePhoneLanguageTipsUI) {
        super(0);
        this.f69750d = voicePhoneLanguageTipsUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f69750d.findViewById(R.id.f41899ra2);
    }
}
