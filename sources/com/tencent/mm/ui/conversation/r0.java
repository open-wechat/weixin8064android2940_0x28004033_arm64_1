package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;

/* loaded from: classes7.dex */
public class r0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI f195162d;

    public r0(ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI) {
        this.f195162d = convBoxServiceConversationFmUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = this.f195162d;
        convBoxServiceConversationFmUI.conversation = (com.tencent.mm.storage.p3) convBoxServiceConversationFmUI.adapter.getItem(i16);
        convBoxServiceConversationFmUI.talker = convBoxServiceConversationFmUI.conversation.l1();
        new o55.r(convBoxServiceConversationFmUI.getContext()).g(view, i16, j16, new m0(this, i16), new q0(this), convBoxServiceConversationFmUI.x_down, convBoxServiceConversationFmUI.y_down);
        return true;
    }
}
