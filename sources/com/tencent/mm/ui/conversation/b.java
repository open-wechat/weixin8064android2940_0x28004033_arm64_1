package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;

/* loaded from: classes7.dex */
public class b implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194548d;

    public b(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194548d = appBrandServiceConversationFmUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f194548d.isDeleteCancel = true;
    }
}
