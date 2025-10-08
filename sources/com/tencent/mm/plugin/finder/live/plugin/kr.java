package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import com.tencent.mm.api.IEmojiInfo;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class kr extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107217d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(nr nrVar) {
        super(1);
        this.f107217d = nrVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        IEmojiInfo iEmojiInfo = (IEmojiInfo) obj;
        StringBuilder sb6 = new StringBuilder("onSendCustomEmoji from suggestEmoticonBubble, emoji = ");
        sb6.append(iEmojiInfo != null ? iEmojiInfo.getMd5() : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", sb6.toString(), null);
        if (iEmojiInfo != null) {
            nr nrVar = this.f107217d;
            oh5.l lVarS1 = nr.s1(nrVar);
            if (((Boolean) lVarS1.f319907d).booleanValue()) {
                nr.z1(nrVar, iEmojiInfo, ep.f106556f);
            } else {
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(nrVar.T);
                b4Var.f198353c = (CharSequence) lVarS1.f319908e;
                b4Var.c();
            }
        }
        return oh5.f0.f319900a;
    }
}
