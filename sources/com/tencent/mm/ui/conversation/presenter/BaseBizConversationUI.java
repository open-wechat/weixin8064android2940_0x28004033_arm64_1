package com.tencent.mm.ui.conversation.presenter;

import android.content.Intent;
import com.tencent.mm.ui.conversation.BaseConversationUI;
import com.tencent.mm.ui.v9;

/* loaded from: classes7.dex */
public abstract class BaseBizConversationUI extends BaseConversationUI {

    /* renamed from: f, reason: collision with root package name */
    public v9 f195093f = null;

    @Override // com.tencent.mm.ui.conversation.BaseConversationUI, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        v9 v9Var = this.f195093f;
        if (v9Var == null) {
            super.onActivityResult(i16, i17, intent);
        } else {
            v9Var.mmOnActivityResult(i16, i17, intent);
            this.f195093f = null;
        }
    }
}
