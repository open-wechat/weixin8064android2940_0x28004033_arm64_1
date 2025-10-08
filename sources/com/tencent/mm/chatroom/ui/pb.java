package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class pb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qb f61463d;

    public pb(qb qbVar) {
        this.f61463d = qbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f61463d.f61494d.initView();
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SelectedMemberChattingRecordUI", "initView failed, exception : " + th6.getMessage(), null);
        }
    }
}
