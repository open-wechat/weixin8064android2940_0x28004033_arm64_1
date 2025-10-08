package com.tencent.mm.pluginsdk.ui.websearch;

import com.tencent.mm.pluginsdk.ui.VoiceInputLayout;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class j implements l5 {

    /* renamed from: a */
    public final /* synthetic */ m f181601a;

    public j(m mVar) {
        this.f181601a = mVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        m mVar = this.f181601a;
        VoiceInputLayout voiceInputLayout = mVar.f181603d;
        if ((voiceInputLayout != null ? voiceInputLayout.getCurrentState() : -1) != 2) {
            return;
        }
        m2.j("MicroMsg.VoiceInputPanel", "pause", null);
        VoiceInputLayout voiceInputLayout2 = mVar.f181603d;
        if (voiceInputLayout2 != null) {
            voiceInputLayout2.a();
        }
        mVar.f181616t = false;
        mVar.F = true;
    }
}
