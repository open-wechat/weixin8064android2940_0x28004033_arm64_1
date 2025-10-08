package com.tencent.mm.ui.conversation;

import android.view.MenuItem;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;

/* loaded from: classes7.dex */
public class i0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI f194856d;

    public i0(ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI) {
        this.f194856d = convBoxServiceConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194856d.finish();
        return true;
    }
}
