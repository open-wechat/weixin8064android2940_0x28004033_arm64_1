package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes3.dex */
public final class ir implements com.tencent.mm.pluginsdk.ui.chat.q7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nr f107024a;

    public ir(nr nrVar) {
        this.f107024a = nrVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.q7
    public final void a(String str) {
        nr nrVar = this.f107024a;
        nrVar.f107628w1 = true;
        SmileyPanel smileyPanel = nrVar.R;
        Context context = nrVar.T;
        int i16 = ChatFooterPanel.f179466e;
        smileyPanel.q(context, 6502, new hr(nrVar));
    }
}
