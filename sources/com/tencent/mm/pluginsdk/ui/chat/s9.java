package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;

/* loaded from: classes13.dex */
public class s9 implements com.tencent.mm.sdk.platformtools.l5 {

    /* renamed from: a, reason: collision with root package name */
    public VoiceInputLayout f180223a;

    public s9(VoiceInputLayout voiceInputLayout) {
        this.f180223a = voiceInputLayout;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(final int i16) {
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable(i16) { // from class: com.tencent.mm.pluginsdk.ui.chat.s9$$a
            @Override // java.lang.Runnable
            public final void run() {
                s9 s9Var = this.f180224d;
                VoiceInputLayout voiceInputLayout = s9Var.f180223a;
                if (voiceInputLayout != null) {
                    voiceInputLayout.getCurrentState();
                    s9Var.f180223a.a();
                }
            }
        });
    }
}
