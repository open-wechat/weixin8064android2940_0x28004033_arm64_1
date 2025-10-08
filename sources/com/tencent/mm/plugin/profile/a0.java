package com.tencent.mm.plugin.profile;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a0 implements gr.e {

    /* renamed from: d */
    public final /* synthetic */ z f144577d;

    public a0(z zVar) {
        this.f144577d = zVar;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        if (!z16) {
            m2.e("MicroMsg.NewContactWidgetNormal", "[-] chatbot:  chat bot account should not need verification.", null);
        } else {
            z zVar = this.f144577d;
            l.d(zVar.f145531f, zVar.f145526a, zVar.f145527b, str);
        }
    }
}
