package com.tencent.mm.feature.emoji;

import android.content.Context;

@cv4.b
/* loaded from: classes10.dex */
public class y0 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        com.tencent.mm.storage.r4 r4VarF = com.tencent.mm.storage.r4.f();
        synchronized (r4VarF.f183736a) {
            r4VarF.c().add(r4VarF.f183755t);
            r4VarF.a().add(r4VarF.f183754s);
        }
        ((b0) bv4.n0.c(b0.class)).da();
        if (com.tencent.mm.vfs.w6.k(lq.s.f299225a.b())) {
            return;
        }
        String strFa = ((qw.a) ((rw.r) bv4.n0.c(rw.r.class))).fa(37, 7);
        if (com.tencent.mm.vfs.w6.k(strFa)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiResAnimPreInitService", "update emoji anim res from cache", null);
            cu1.j jVarE = cu1.j.e();
            iq.g gVarF = jVarE.f(cu1.i.EMOJI_ANIM);
            gVarF.b(jVarE.a(strFa, "emoji_anim"));
            gVarF.f271886a.k();
        }
    }
}
