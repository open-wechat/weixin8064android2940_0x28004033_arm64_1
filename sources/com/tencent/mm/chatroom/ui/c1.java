package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class c1 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f61160d;

    /* renamed from: e, reason: collision with root package name */
    public final String f61161e;

    public c1(ChatroomInfoUI chatroomInfoUI, ChatroomInfoUI chatroomInfoUI2, String str) {
        this.f61160d = new WeakReference(chatroomInfoUI2);
        this.f61161e = str;
    }

    @Override // nt0.n9
    public boolean a() {
        if (((ChatroomInfoUI) this.f61160d.get()) != null) {
            return ChatroomInfoUI.Y;
        }
        return true;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog;
        ChatroomInfoUI chatroomInfoUI = (ChatroomInfoUI) this.f61160d.get();
        if (chatroomInfoUI != null && (progressDialog = chatroomInfoUI.f60763e) != null) {
            progressDialog.dismiss();
        }
        ((dz0.ua) ((vj.a8) bv4.n0.c(vj.a8.class))).da(this.f61161e);
    }
}
