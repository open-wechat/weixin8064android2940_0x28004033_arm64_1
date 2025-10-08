package com.tencent.mm.plugin.lite.jsapi.comms;

import android.util.Base64;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import wq4.af0;

/* loaded from: classes10.dex */
public final class f implements i8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f135038a;

    public f(i iVar) {
        this.f135038a = iVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void a(boolean z16, int i16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void b(IEmojiInfo iEmojiInfo) {
        String strEncodeToString;
        if (iEmojiInfo != null) {
            String md52 = iEmojiInfo.getMd5();
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            if (o6Var != null) {
                kotlin.jvm.internal.o.d(md52);
                iEmojiInfo = ((com.tencent.mm.feature.emoji.r3) o6Var).Ca(md52, null);
            }
            lf0.g gVar = new lf0.g();
            gVar.h("md5", md52);
            i iVar = this.f135038a;
            i.a(iVar, "image", gVar);
            af0 af0Var = new af0();
            af0Var.f394713d = iEmojiInfo.getMd5();
            af0Var.f394714e = iEmojiInfo.k0();
            af0Var.f394715f = iEmojiInfo.M();
            af0Var.f394716g = iEmojiInfo.j1();
            af0Var.f394717h = iEmojiInfo.O1();
            af0Var.f394718i = iEmojiInfo.getAesKey();
            af0Var.f394719m = iEmojiInfo.getGroupId();
            af0Var.f394720n = iEmojiInfo.d0();
            af0Var.f394721o = iEmojiInfo.n1();
            af0Var.f394722p = iEmojiInfo.Q();
            af0Var.f394723q = iEmojiInfo.p0();
            af0Var.f394724r = iEmojiInfo.j0();
            af0Var.f394725s = iEmojiInfo.I1();
            try {
                strEncodeToString = Base64.encodeToString(af0Var.toByteArray(), 2);
                kotlin.jvm.internal.o.f(strEncodeToString, "encodeToString(...)");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LiteAppEmoticonContext", e16, "failed to encode emojiInfo.", new Object[0]);
                strEncodeToString = "";
            }
            gVar.h("emojiInfo", strEncodeToString);
            if (iEmojiInfo.H0()) {
                gVar.h(ConstantsKinda.INTENT_LITEAPP_PATH, iEmojiInfo.b0());
            }
            i.a(iVar, "emoticon", gVar);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.i8
    public void c() {
        i iVar = this.f135038a;
        iVar.getClass();
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Md(iVar.f135071b, "__LiteAppEmoticonContextTag", null);
        iVar.d();
    }
}
