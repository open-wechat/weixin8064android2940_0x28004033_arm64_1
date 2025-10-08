package com.tencent.mm.ui.conversation;

import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.conversation.ConvBoxServiceConversationUI;

/* loaded from: classes7.dex */
public class m0 implements View.OnCreateContextMenuListener {

    /* renamed from: d */
    public final /* synthetic */ int f194951d;

    /* renamed from: e */
    public final /* synthetic */ r0 f194952e;

    public m0(r0 r0Var, int i16) {
        this.f194952e = r0Var;
        this.f194951d = i16;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        ConvBoxServiceConversationUI.ConvBoxServiceConversationFmUI convBoxServiceConversationFmUI = this.f194952e.f195162d;
        if (convBoxServiceConversationFmUI.isReaded(convBoxServiceConversationFmUI.talker)) {
            contextMenu.add(0, 1, 0, R.string.gqe);
        } else {
            contextMenu.add(0, 2, 0, R.string.gqc);
        }
        int i16 = this.f194951d;
        contextMenu.add(i16, 3, 0, R.string.gq6);
        contextMenu.add(i16, 4, 0, R.string.bl9);
    }
}
