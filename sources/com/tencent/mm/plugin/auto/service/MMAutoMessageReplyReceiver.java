package com.tencent.mm.plugin.auto.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import b45.u5;
import com.tencent.mm.sdk.platformtools.c2;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.b2;
import p53.s1;
import ql3.f;
import s3.q1;
import vf1.a;

/* loaded from: classes7.dex */
public class MMAutoMessageReplyReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String strL = c2.l(intent, "key_username");
        if (strL == null) {
            return;
        }
        Bundle bundleB = q1.b(intent);
        CharSequence charSequence = bundleB != null ? bundleB.getCharSequence("key_voice_reply_text") : null;
        if (charSequence == null) {
            m2.j("MicroMsg.auto.MMAutoMessageReplyReceiver", "username %s reply null", strL);
            return;
        }
        if (a.l()) {
            if (!a.n()) {
                m2.j("MicroMsg.auto.MMAutoMessageReplyReceiver", "not open car mode", null);
            } else {
                if (!a.f()) {
                    m2.j("MicroMsg.auto.MMAutoMessageReplyReceiver", "not install auto app", null);
                    return;
                }
                f.INSTANCE.idkeyStat(1496L, 1L, 1L, false);
                m2.j("MicroMsg.auto.MMAutoMessageReplyReceiver", "username %s reply %s", strL, charSequence.toString());
                ((u5) s1.a()).Fa(strL, charSequence.toString(), b2.A(strL), 0);
            }
        }
    }
}
