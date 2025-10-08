package com.tencent.mm.ui.conversation;

import android.graphics.Point;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.ui.conversation.EnterpriseConversationUI;

/* loaded from: classes7.dex */
public class l4 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ Point f194942d;

    /* renamed from: e */
    public final /* synthetic */ EnterpriseConversationUI.EnterpriseConversationFmUI f194943e;

    public l4(EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI, Point point) {
        this.f194943e = enterpriseConversationFmUI;
        this.f194942d = point;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        EnterpriseConversationUI.EnterpriseConversationFmUI enterpriseConversationFmUI = this.f194943e;
        p7 item = enterpriseConversationFmUI.f194410i.getItem(i16);
        p05.v vVarO = EnterpriseConversationUI.EnterpriseConversationFmUI.O(enterpriseConversationFmUI, item);
        if (vVarO == null) {
            return false;
        }
        return vVarO.a(view, this.f194942d, i16, j16, item);
    }
}
