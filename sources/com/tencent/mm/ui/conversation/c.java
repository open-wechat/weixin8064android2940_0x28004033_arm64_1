package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;

/* loaded from: classes7.dex */
public class c implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f194691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194692e;

    public c(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI, ProgressDialog progressDialog) {
        this.f194692e = appBrandServiceConversationFmUI;
        this.f194691d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f194692e.isDeleteCancel;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f194691d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
