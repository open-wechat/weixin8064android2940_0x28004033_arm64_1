package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class z2 implements Runnable {

    /* renamed from: d */
    public final int f195349d;

    /* renamed from: e */
    public final /* synthetic */ Runnable f195350e;

    /* renamed from: f */
    public final /* synthetic */ ConversationFolderItemView f195351f;

    public z2(ConversationFolderItemView conversationFolderItemView, Runnable runnable) {
        this.f195351f = conversationFolderItemView;
        this.f195350e = runnable;
        this.f195349d = ((b4) conversationFolderItemView.getTag()).f194568p;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (((b4) this.f195351f.getTag()).f194568p == this.f195349d) {
            this.f195350e.run();
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("ConversationFolderItemV", "Skip error match", null);
        }
    }
}
