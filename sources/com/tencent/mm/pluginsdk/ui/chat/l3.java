package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.autogen.mmdata.rpt.VoiceToTextChatInterfaceStruct;
import java.util.Iterator;
import nt0.kc;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class l3 implements s53.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatFooter f180087d;

    public l3(ChatFooter chatFooter) {
        this.f180087d = chatFooter;
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) throws JSONException {
        String str;
        boolean z16;
        if (e0Var == null || d0Var == null || (str = d0Var.f351944a) == null) {
            return;
        }
        ChatFooter chatFooter = this.f180087d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(chatFooter.f179786x2) && str.equals(chatFooter.f179786x2)) {
            Iterator it = d0Var.f351946c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z16 = false;
                    break;
                }
                com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it.next();
                z16 = true;
                if (i8Var.J0() == 1 && (i8Var.getType() == 1 || i8Var.getType() == 822083633)) {
                    break;
                }
            }
            if (z16) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(chatFooter.f179793y2);
                nq4.i iVar = nq4.i.f313373a;
                nq4.c cVarG = iVar.g();
                if (cVarG == null || !iVar.a(iVar.g())) {
                    return;
                }
                com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").putLong("mmkv_key_voice_to_text_after_config_insert_last_time", kc.a());
                com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").putLong("mmkv_key_voice_to_text_after_config_insert_time", com.tencent.mm.sdk.platformtools.r4.H("mmkv_wetype").getLong("mmkv_key_voice_to_text_after_config_insert_time", 0L) + 1);
                com.tencent.mm.storage.i8 i8Var2 = new com.tencent.mm.storage.i8();
                i8Var2.p1(0);
                i8Var2.G1(chatFooter.D2.c());
                i8Var2.C1(3);
                StringBuilder sb6 = new StringBuilder("<_wc_custom_link_ href='weixin://wetype/'>");
                String str2 = cVarG.f313355b;
                sb6.append(str2);
                sb6.append("</_wc_custom_link_>");
                i8Var2.g1(cVarG.f313354a.replaceFirst(str2, sb6.toString()));
                i8Var2.h1(nt0.g9.m(chatFooter.D2.c(), kc.a() / 1000));
                i8Var2.setType(10000);
                i8Var2.i1(i8Var2.F0() | 8);
                nt0.g9.x(i8Var2);
                VoiceToTextChatInterfaceStruct voiceToTextChatInterfaceStruct = new VoiceToTextChatInterfaceStruct();
                voiceToTextChatInterfaceStruct.f58775d = 1L;
                voiceToTextChatInterfaceStruct.k();
                VoiceToTextChatInterfaceStruct voiceToTextChatInterfaceStruct2 = new VoiceToTextChatInterfaceStruct();
                voiceToTextChatInterfaceStruct2.f58775d = 2L;
                voiceToTextChatInterfaceStruct2.k();
            }
        }
    }
}
