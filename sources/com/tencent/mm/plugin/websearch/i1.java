package com.tencent.mm.plugin.websearch;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class i1 extends q3 {

    /* renamed from: a */
    public final /* synthetic */ m1 f171547a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m1 m1Var, Looper looper) {
        super(looper);
        this.f171547a = m1Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        if (!(message != null && message.what == 101)) {
            if (!(message != null && message.what == 102)) {
                return;
            }
        }
        m1 m1Var = this.f171547a;
        Objects.toString(m1Var.f171569g);
        if (m1Var.f171569g != g1.f171530g) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("handleMessage, what: ");
        sb6.append(message != null ? Integer.valueOf(message.what) : null);
        sb6.append(", currVoiceStatus: ");
        sb6.append(m1Var.f171569g);
        m2.j("MicroMsg.WebSearch.VoiceSearchService", sb6.toString(), null);
        m1Var.aa();
    }
}
