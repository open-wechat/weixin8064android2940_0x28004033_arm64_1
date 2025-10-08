package com.tencent.mm.ui.conversation;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class t6 implements p55.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MainUI f195223a;

    public t6(MainUI mainUI) {
        this.f195223a = mainUI;
    }

    @Override // p55.b
    public boolean a() {
        MainUI mainUI = this.f195223a;
        ConversationListView conversationListView = mainUI.f194433o;
        View childAt = conversationListView.getChildAt(conversationListView.getChildCount() - 1);
        return childAt != null && childAt.getBottom() <= mainUI.f194433o.getHeight() && (mainUI.f194433o.getLastVisiblePosition() == mainUI.f194433o.getAdapter().getCount() - 1 || childAt.getId() == R.id.bp9);
    }
}
