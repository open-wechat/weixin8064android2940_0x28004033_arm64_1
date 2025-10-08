package com.tencent.mm.ui;

import com.tencent.mm.ui.chatting.BaseChattingUIFragment;

/* loaded from: classes9.dex */
public class sf implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ tf f196640d;

    public sf(tf tfVar) {
        this.f196640d = tfVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        tf tfVar = this.f196640d;
        BaseChattingUIFragment baseChattingUIFragment = tfVar.f196686h.f185448m;
        BaseChattingUIFragment baseChattingUIFragment2 = tfVar.f196686h.f185448m;
        if (baseChattingUIFragment2 != null) {
            baseChattingUIFragment2.onActivityResult(tfVar.f196683e & 65535, tfVar.f196684f, tfVar.f196685g);
        }
    }

    public String toString() {
        return super.toString() + "|PostSelectImageJob_onActivityResult";
    }
}
