package com.tencent.mm.view.manager;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.pluginsdk.ui.chat.i8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rd5.t0;

/* loaded from: classes9.dex */
public class e implements oq.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f200305a;

    public e(d dVar) {
        this.f200305a = dVar;
    }

    public void a(String str, final IEmojiInfo iEmojiInfo) {
        if (!x8.K0(this.f200305a.f200294t) && !x8.D0(str, this.f200305a.f200294t)) {
            m2.s("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "user not match toUser:%s, talkName:$s", str, this.f200305a.f200294t);
            return;
        }
        ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.view.manager.e$$a
            @Override // java.lang.Runnable
            public final void run() {
                d dVar = this.f200306d.f200305a;
                i8 i8Var = dVar.B;
                if (i8Var != null) {
                    i8Var.b(iEmojiInfo);
                }
                Runnable runnable = dVar.L;
                if (runnable != null) {
                    runnable.run();
                    dVar.L = null;
                }
            }
        });
    }
}
