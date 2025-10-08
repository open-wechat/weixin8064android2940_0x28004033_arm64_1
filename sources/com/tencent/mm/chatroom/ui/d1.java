package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class d1 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f61181d;

    /* renamed from: e, reason: collision with root package name */
    public final String f61182e;

    public d1(ChatroomInfoUI chatroomInfoUI, ChatroomInfoUI chatroomInfoUI2, String str) {
        this.f61181d = new WeakReference(chatroomInfoUI2);
        this.f61182e = str;
    }

    @Override // nt0.n9
    public boolean a() {
        ChatroomInfoUI chatroomInfoUI = (ChatroomInfoUI) this.f61181d.get();
        if (chatroomInfoUI != null) {
            return chatroomInfoUI.P;
        }
        return true;
    }

    @Override // nt0.n9
    public void c() {
        ChatroomInfoUI chatroomInfoUI = (ChatroomInfoUI) this.f61181d.get();
        if (chatroomInfoUI != null) {
            ProgressDialog progressDialog = chatroomInfoUI.f60764f;
            if (progressDialog != null) {
                progressDialog.dismiss();
            }
            String str = this.f61182e;
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                return;
            }
            tw4.u7.h(chatroomInfoUI, str);
        }
    }
}
