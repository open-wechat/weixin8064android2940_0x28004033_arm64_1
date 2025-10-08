package pv;

import com.tencent.pigeon.biz.ConversationListCallbackApi;

/* loaded from: classes7.dex */
public final class c implements ht4.o0 {

    /* renamed from: d */
    public final /* synthetic */ f f330840d;

    public c(f fVar) {
        this.f330840d = fVar;
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        ConversationListCallbackApi conversationListCallbackApi;
        if (u0Var == null || u0Var.f264845d == null || (conversationListCallbackApi = this.f330840d.f330864e) == null) {
            return;
        }
        conversationListCallbackApi.reloadData(b.f330832d);
    }
}
